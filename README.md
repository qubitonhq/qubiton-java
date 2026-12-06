# QubitOn API — Java SDK

> **apex Data brand name.** `com.apexanalytix:apexanalytix-sdk` is the apex Data Maven coordinate of this same SDK: the same code, built at the same version. Only the Maven coordinates differ; the Java packages stay the same.

Java client for the [QubitOn API](https://www.qubiton.com) by QubitOn. Validates addresses, tax IDs, and bank accounts; looks up business registrations; screens for sanctions, PEPs, and disqualified directors; and exposes 40+ enrichment endpoints across 250+ countries.

## Installation

> **Note**: `0.1.0-SNAPSHOT` is the development coordinate. For published releases, replace
> `0.1.0-SNAPSHOT` with the latest released version (e.g. `0.1.0`) once it's on Maven Central.

```xml
<dependency>
  <groupId>com.qubiton</groupId>
  <artifactId>qubiton-sdk</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

Gradle:

```kotlin
implementation("com.qubiton:qubiton-sdk:0.1.0-SNAPSHOT")
```

## Quick start

```java
import com.qubiton.sdk.QubitOnClient;
import com.qubiton.sdk.QubitOnEnvironment;
import com.qubiton.sdk.models.Address;

QubitOnClient client = QubitOnClient.builder()
    .apiKey("qbtn_...")
    .environment(QubitOnEnvironment.PROD)
    .build();

Address.AddressRequest req = Address.AddressRequest.builder()
    .country("US")
    .addressLine1("123 Main St")
    .city("New York")
    .state("NY")
    .postalCode("10001")
    .build();

Address.AddressResponse resp = client.validateAddress(req);
System.out.println("Standardised: " + resp.getAddress1() + ", " + resp.getCity());
```

## Authentication

The SDK supports two auth modes — pick exactly one. The builder validates this at `build()`.

### API key (lowercase `apikey` header)

```java
QubitOnClient client = QubitOnClient.builder()
    .apiKey("qbtn_...")
    .build();
```

The header name is the lowercase string `apikey` — not `X-Api-Key`. The .NET backend rejects the latter.

### API token exchange (key + secret → JWE bearer)

```java
QubitOnClient client = QubitOnClient.builder()
    .clientCredentials("subscription-key", "consumer-secret")
    .build();
```

The SDK calls `POST /api/oauth/token` with `{"key": "...", "secret": "..."}` and caches the returned JWE token until 30s before expiry. On any 401 with a previously valid token the SDK invalidates the cache and retries the request once.

> Note: this is **not** standard OAuth 2.0 client_credentials. The endpoint contract is QubitOn-specific.

## Async usage

Every call has a `*Async` variant returning `CompletableFuture`:

```java
client.validateAddressAsync(req)
    .thenAccept(resp -> System.out.println(resp.getAddress1()))
    .exceptionally(err -> { err.printStackTrace(); return null; });
```

## Configuration

```java
QubitOnClient client = QubitOnClient.builder()
    .apiKey("qbtn_...")
    .environment(QubitOnEnvironment.PROD)        // or .baseUrl("...")
    .connectTimeout(Duration.ofSeconds(10))      // default: 10s
    .requestTimeout(Duration.ofSeconds(30))      // default: 30s (per HTTP request)
    .maxAttempts(3)                              // default: 3 (1 initial + 2 retries)
    .maxBackoff(Duration.ofSeconds(30))          // default: 30s hard cap on retry delay
    .httpClient(myHttpClient)                    // optional injection
    .objectMapper(myObjectMapper)                // optional injection
    .proxy(ProxySelector.of(InetSocketAddress.createUnresolved("proxy", 8080)))
    .proxyAuth(myProxyAuthenticator)             // optional — only effective when proxy(...) is set
    .build();
```

### Defaults

| Setting | Default |
|---------|---------|
| `connectTimeout` | 10s |
| `requestTimeout` | 30s |
| `maxAttempts` | 3 (1 initial + 2 retries) |
| `maxBackoff` | 30s |
| `environment` | `QubitOnEnvironment.PROD` |
| Available environments | `PROD`, `STAGING`, `QA`, `DEV`, `LOCAL` |

## Method surface

The client exposes 50+ endpoints across these domains (40+ enrichment endpoints plus bulk submit/pickup pairs):

| Domain | Methods |
|--------|---------|
| Address | `validateAddress` |
| Tax | `validateTax`, `validateTaxFormat`, `getSupportedTaxFormats` |
| Bank | `validateBankAccount`, `validateBankPro` |
| Email & phone | `validateEmail`, `validatePhone` |
| Business registration | `lookupBusinessRegistration` |
| Peppol | `validatePeppol`, `getPeppolSchemes` |
| Sanctions / PEP / directors | `checkSanctions`, `screenPEP`, `checkDirectors` |
| EPA prosecution | `checkEPAProsecution`, `lookupEPAProsecution` |
| Healthcare exclusion | `checkHealthcareExclusion`, `lookupHealthcareExclusion` |
| Risk | `checkBankruptcyRisk`, `lookupCreditScore`, `lookupFailRate`, `assessEntityRisk`, `lookupCreditAnalysis` |
| ESG & cybersecurity | `lookupESGScore`, `domainSecurityReport`, `checkIPQuality` |
| Corporate structure | `lookupBeneficialOwnership`, `lookupCorporateHierarchy`, `lookupDUNS`, `lookupHierarchy` |
| Industry | `validateNPI`, `validateMedpass`, `lookupDOTCarrier`, `validateIndiaIdentity` |
| Certification | `validateCertification`, `lookupCertification` |
| Business classification | `lookupBusinessClassification` |
| Financial ops | `analyzePaymentTerms`, `lookupExchangeRates` |
| Ariba supplier | `lookupAribaSupplier`, `validateAribaSupplier` |
| Gender | `identifyGender` |
| Bulk / continuous | `screenContinuous`, `checkBulkStatus`, `submitBulkAddressValidate`/`pickupBulkAddressValidate`, `submitBulkBankProValidate`/`pickupBulkBankProValidate`, `submitBulkTaxValidate`/`pickupBulkTaxValidate`, `submitBulkSmartVmDataLookup`/`pickupBulkSmartVmDataLookup` |

### Field naming

DTO field names follow the canonical .NET request models. A few load-bearing examples:

- `Tax.TaxRequest` uses `identityNumber` and `identityNumberType` (NOT `taxNumber`/`taxType`).
- `BusinessRegistration.BusinessRegistrationRequest` uses `entityName` (NOT `companyName`).
- `Sanctions.SanctionsRequest` uses `companyName` for entity screening; person fields are separate (`firstName`/`lastName`).
- `Directors.DirectorsRequest` takes person fields, not company fields.
- `Bank.BankRequest` is the single-shape standard request. The pro endpoint uses a separate `Bank.BankAccountProRequest` (sent to `/api/bankaccount/pro/validate`) and returns `Bank.BankAccountProResponse`, which carries the bank address (`bankAddress`), score/matchCode/threshold, IBAN, SWIFT, holder info, and the raw `bankProValidations` analytics map.

## Error handling

```java
import com.qubiton.sdk.exceptions.*;

try {
    Address.AddressResponse resp = client.validateAddress(req);
} catch (QubitonRateLimitException e) {
    System.out.println("Rate-limited; retry after " + e.getRetryAfterSeconds() + "s");
} catch (QubitonAuthException e) {
    System.out.println("Auth failed: " + e.getMessage());
} catch (QubitonNotFoundException e) {
    System.out.println("Not found");
} catch (QubitonValidationException e) {
    System.out.println("Bad request [" + e.getStatusCode() + "]: " + e.getMessage());
} catch (QubitonServerException e) {
    System.out.println("Server error after retries");
} catch (QubitonException e) {
    System.out.println("Other API error [" + e.getStatusCode() + "]: " + e.getMessage());
}
```

The server's `{"error": "...", "statusCode": N}` envelope is parsed; `getRaw()` exposes the full parsed body for fields the SDK does not surface.

## Retry behaviour

- Status codes retried: `408`, `429`, `500–599` **except `501 Not Implemented`** (terminal — retrying won't help).
- Up to 3 attempts with exponential backoff (base × 2^attempt) and ±25% jitter, capped at 30s.
- `Retry-After` (delta-seconds **or** RFC 1123 HTTP-date) is honoured as a floor.
- `429` and 5xx final failures throw a typed exception; the parsed envelope is preserved.
- `501` is surfaced immediately as a `QubitonServerException` and is **not** retried.
- `408` failures (after retries are exhausted) are surfaced as a generic `QubitonException` (the underlying `HttpTimeoutException` cause is also wrapped with status `0`).
- On any 401 with a configured token manager, the cached token is invalidated and the request is retried once with a fresh token. The retry is "free" — it does not consume one of the configured `maxAttempts` retry slots.

## Requirements

- Java 11+
- Jackson Databind 2.18 (transitive)

## Build

```bash
mvn package -DskipTests
```

Produces `target/qubiton-sdk-<version>.jar`, sources jar, and javadoc jar.

## MCP protocol support

This API also ships as a [Model Context Protocol](https://modelcontextprotocol.io) server.

- Manifest: <https://mcp.qubiton.com/.well-known/mcp.json>
- 39 tools, 20 prompts, 7 resources.

## Getting an API key

1. Sign up at [www.qubiton.com](https://www.qubiton.com/auth/register).
2. Dashboard → API Keys.
3. Copy your key (begins with `qbtn_`).

## License

MIT
