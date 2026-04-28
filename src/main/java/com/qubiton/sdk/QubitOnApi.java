package com.qubiton.sdk;

import com.qubiton.sdk.models.Address;
import com.qubiton.sdk.models.Ariba;
import com.qubiton.sdk.models.Bank;
import com.qubiton.sdk.models.Bulk;
import com.qubiton.sdk.models.BusinessClassification;
import com.qubiton.sdk.models.BusinessRegistration;
import com.qubiton.sdk.models.Certification;
import com.qubiton.sdk.models.Directors;
import com.qubiton.sdk.models.Dot;
import com.qubiton.sdk.models.Duns;
import com.qubiton.sdk.models.Email;
import com.qubiton.sdk.models.Epa;
import com.qubiton.sdk.models.Esg;
import com.qubiton.sdk.models.ExchangeRates;
import com.qubiton.sdk.models.Gender;
import com.qubiton.sdk.models.Healthcare;
import com.qubiton.sdk.models.Hierarchy;
import com.qubiton.sdk.models.IndiaIdentity;
import com.qubiton.sdk.models.Medpass;
import com.qubiton.sdk.models.Npi;
import com.qubiton.sdk.models.Ownership;
import com.qubiton.sdk.models.PaymentTerms;
import com.qubiton.sdk.models.Pep;
import com.qubiton.sdk.models.Peppol;
import com.qubiton.sdk.models.Phone;
import com.qubiton.sdk.models.Risk;
import com.qubiton.sdk.models.Sanctions;
import com.qubiton.sdk.models.Security;
import com.qubiton.sdk.models.Tax;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Public surface for the QubitOn API client.
 *
 * <p>Each capability comes in two flavours:
 * <ul>
 *     <li>A blocking method ({@code validateAddress}) that returns the parsed DTO.</li>
 *     <li>An async method ({@code validateAddressAsync}) that returns a {@link CompletableFuture}.</li>
 * </ul>
 *
 * <p>All methods may throw a {@link com.qubiton.sdk.exceptions.QubitonException} (or a typed
 * subclass) on error. Async variants surface the same exceptions via
 * {@link CompletableFuture#exceptionally(java.util.function.Function)}.
 */
public interface QubitOnApi {

    // ── Address ───────────────────────────────────────────────────────────
    Address.AddressResponse validateAddress(Address.AddressRequest request);
    CompletableFuture<Address.AddressResponse> validateAddressAsync(Address.AddressRequest request);

    // ── Tax ───────────────────────────────────────────────────────────────
    /**
     * Validate a tax ID against the country-specific tax authority via
     * {@code POST /api/{countryIso2}tax/validate}. The country must be set on the
     * {@link Tax.TaxRequest}; the SDK lowercases and substitutes it into the path.
     *
     * @throws IllegalArgumentException if {@code request.country} is null/blank.
     */
    Tax.TaxResponse validateTax(Tax.TaxRequest request);
    CompletableFuture<Tax.TaxResponse> validateTaxAsync(Tax.TaxRequest request);

    Tax.TaxFormatResponse validateTaxFormat(Tax.TaxFormatRequest request);
    CompletableFuture<Tax.TaxFormatResponse> validateTaxFormatAsync(Tax.TaxFormatRequest request);

    /**
     * Returns the supported tax formats. Server returns a JSON array, so the response is a
     * {@link List} of {@link Tax.TaxFormatCountry}.
     */
    List<Tax.TaxFormatCountry> getSupportedTaxFormats();
    CompletableFuture<List<Tax.TaxFormatCountry>> getSupportedTaxFormatsAsync();

    // ── Bank ──────────────────────────────────────────────────────────────
    Bank.BankResponse validateBankAccount(Bank.BankRequest request);
    CompletableFuture<Bank.BankResponse> validateBankAccountAsync(Bank.BankRequest request);

    /**
     * Validate a bank account against the canonical {@code BankAccountNumberProResponse}.
     * The pro endpoint takes a {@link Bank.BankAccountProRequest} (mirrors server-side
     * {@code BankAccountNumberRequest}) and returns a {@link Bank.BankAccountProResponse}.
     */
    Bank.BankAccountProResponse validateBankPro(Bank.BankAccountProRequest request);
    CompletableFuture<Bank.BankAccountProResponse> validateBankProAsync(Bank.BankAccountProRequest request);

    // ── Email & Phone ─────────────────────────────────────────────────────
    Email.EmailResponse validateEmail(Email.EmailRequest request);
    CompletableFuture<Email.EmailResponse> validateEmailAsync(Email.EmailRequest request);

    Phone.PhoneResponse validatePhone(Phone.PhoneRequest request);
    CompletableFuture<Phone.PhoneResponse> validatePhoneAsync(Phone.PhoneRequest request);

    // ── Business Registration ─────────────────────────────────────────────
    BusinessRegistration.BusinessRegistrationResponse lookupBusinessRegistration(
            BusinessRegistration.BusinessRegistrationRequest request);
    CompletableFuture<BusinessRegistration.BusinessRegistrationResponse> lookupBusinessRegistrationAsync(
            BusinessRegistration.BusinessRegistrationRequest request);

    // ── Peppol ────────────────────────────────────────────────────────────
    Peppol.PeppolResponse validatePeppol(Peppol.PeppolRequest request);
    CompletableFuture<Peppol.PeppolResponse> validatePeppolAsync(Peppol.PeppolRequest request);

    /** Server returns a bare JSON array; response is a {@link List} of {@link Peppol.PeppolScheme}. */
    List<Peppol.PeppolScheme> getPeppolSchemes();
    CompletableFuture<List<Peppol.PeppolScheme>> getPeppolSchemesAsync();

    // ── Sanctions / PEP / Directors ───────────────────────────────────────
    Sanctions.SanctionsResponse checkSanctions(Sanctions.SanctionsRequest request);
    CompletableFuture<Sanctions.SanctionsResponse> checkSanctionsAsync(Sanctions.SanctionsRequest request);

    Pep.PEPResponse screenPEP(Pep.PEPRequest request);
    CompletableFuture<Pep.PEPResponse> screenPEPAsync(Pep.PEPRequest request);

    Directors.DirectorsResponse checkDirectors(Directors.DirectorsRequest request);
    CompletableFuture<Directors.DirectorsResponse> checkDirectorsAsync(Directors.DirectorsRequest request);

    // ── EPA ───────────────────────────────────────────────────────────────
    /** Server returns an array of prosecution records. */
    List<Epa.EPAResponse> checkEPAProsecution(Epa.EPARequest request);
    CompletableFuture<List<Epa.EPAResponse>> checkEPAProsecutionAsync(Epa.EPARequest request);

    /** Server returns an array of prosecution records. */
    List<Epa.EPAResponse> lookupEPAProsecution(Epa.EPARequest request);
    CompletableFuture<List<Epa.EPAResponse>> lookupEPAProsecutionAsync(Epa.EPARequest request);

    // ── Healthcare exclusion ──────────────────────────────────────────────
    Healthcare.HealthcareExclusionResponse checkHealthcareExclusion(Healthcare.HealthcareExclusionRequest request);
    CompletableFuture<Healthcare.HealthcareExclusionResponse> checkHealthcareExclusionAsync(
            Healthcare.HealthcareExclusionRequest request);

    Healthcare.HealthcareExclusionResponse lookupHealthcareExclusion(Healthcare.HealthcareExclusionRequest request);
    CompletableFuture<Healthcare.HealthcareExclusionResponse> lookupHealthcareExclusionAsync(
            Healthcare.HealthcareExclusionRequest request);

    /** General {@code POST /api/healthcare/lookup} (separate from provider exclusion list). */
    Healthcare.HealthcareLookupResponse lookupHealthcare(Healthcare.HealthcareLookupRequest request);
    CompletableFuture<Healthcare.HealthcareLookupResponse> lookupHealthcareAsync(
            Healthcare.HealthcareLookupRequest request);

    // ── Risk ──────────────────────────────────────────────────────────────
    Risk.BankruptcyResponse checkBankruptcyRisk(Risk.BankruptcyRequest request);
    CompletableFuture<Risk.BankruptcyResponse> checkBankruptcyRiskAsync(Risk.BankruptcyRequest request);

    Risk.CreditScoreResponse lookupCreditScore(Risk.CreditScoreRequest request);
    CompletableFuture<Risk.CreditScoreResponse> lookupCreditScoreAsync(Risk.CreditScoreRequest request);

    Risk.FailRateResponse lookupFailRate(Risk.FailRateRequest request);
    CompletableFuture<Risk.FailRateResponse> lookupFailRateAsync(Risk.FailRateRequest request);

    /**
     * Generic {@code /api/risk/lookup} for callers wanting categories beyond the convenience
     * helpers ({@code Bankruptcy}, {@code Credit Score}, {@code Fail Rate}).
     */
    <T> T riskLookup(Risk.RiskLookupRequest body, Class<T> responseType);
    <T> CompletableFuture<T> riskLookupAsync(Risk.RiskLookupRequest body, Class<T> responseType);

    Risk.EntityRiskResponse assessEntityRisk(Risk.EntityRiskRequest request);
    CompletableFuture<Risk.EntityRiskResponse> assessEntityRiskAsync(Risk.EntityRiskRequest request);

    /** Server returns an array of credit analysis records. */
    List<Risk.CreditAnalysisResponse> lookupCreditAnalysis(Risk.CreditAnalysisRequest request);
    CompletableFuture<List<Risk.CreditAnalysisResponse>> lookupCreditAnalysisAsync(Risk.CreditAnalysisRequest request);

    // ── ESG & Cybersecurity ───────────────────────────────────────────────
    Esg.ESGResponse lookupESGScore(Esg.ESGRequest request);
    CompletableFuture<Esg.ESGResponse> lookupESGScoreAsync(Esg.ESGRequest request);

    Security.DomainSecurityResponse domainSecurityReport(Security.DomainSecurityRequest request);
    CompletableFuture<Security.DomainSecurityResponse> domainSecurityReportAsync(Security.DomainSecurityRequest request);

    Security.IPQualityResponse checkIPQuality(Security.IPQualityRequest request);
    CompletableFuture<Security.IPQualityResponse> checkIPQualityAsync(Security.IPQualityRequest request);

    // ── Corporate structure ───────────────────────────────────────────────
    /** Server returns an array of beneficial owner records. */
    List<Ownership.BeneficialOwnershipResponse> lookupBeneficialOwnership(Ownership.BeneficialOwnershipRequest request);
    CompletableFuture<List<Ownership.BeneficialOwnershipResponse>> lookupBeneficialOwnershipAsync(
            Ownership.BeneficialOwnershipRequest request);

    /** Server returns an array of corporate hierarchy records. */
    List<Hierarchy.CorporateHierarchyResponse> lookupCorporateHierarchy(Hierarchy.CorporateHierarchyRequest request);
    CompletableFuture<List<Hierarchy.CorporateHierarchyResponse>> lookupCorporateHierarchyAsync(
            Hierarchy.CorporateHierarchyRequest request);

    Duns.DUNSResponse lookupDUNS(Duns.DUNSRequest request);
    CompletableFuture<Duns.DUNSResponse> lookupDUNSAsync(Duns.DUNSRequest request);

    Hierarchy.HierarchyResponse lookupHierarchy(Hierarchy.HierarchyRequest request);
    CompletableFuture<Hierarchy.HierarchyResponse> lookupHierarchyAsync(Hierarchy.HierarchyRequest request);

    // ── Industry ──────────────────────────────────────────────────────────
    Npi.NPIResponse validateNPI(Npi.NPIRequest request);
    CompletableFuture<Npi.NPIResponse> validateNPIAsync(Npi.NPIRequest request);

    Medpass.MedpassResponse validateMedpass(Medpass.MedpassRequest request);
    CompletableFuture<Medpass.MedpassResponse> validateMedpassAsync(Medpass.MedpassRequest request);

    /** Server returns an array of carrier records. */
    List<Dot.DOTCarrierResponse> lookupDOTCarrier(Dot.DOTCarrierRequest request);
    CompletableFuture<List<Dot.DOTCarrierResponse>> lookupDOTCarrierAsync(Dot.DOTCarrierRequest request);

    IndiaIdentity.IndiaIdentityResponse validateIndiaIdentity(IndiaIdentity.IndiaIdentityRequest request);
    CompletableFuture<IndiaIdentity.IndiaIdentityResponse> validateIndiaIdentityAsync(
            IndiaIdentity.IndiaIdentityRequest request);

    // ── Certification ─────────────────────────────────────────────────────
    Certification.CertificationResponse validateCertification(Certification.CertificationRequest request);
    CompletableFuture<Certification.CertificationResponse> validateCertificationAsync(
            Certification.CertificationRequest request);

    /** Server returns a list of certification records. */
    List<Certification.CertificationResponse> lookupCertification(Certification.CertificationRequest request);
    CompletableFuture<List<Certification.CertificationResponse>> lookupCertificationAsync(
            Certification.CertificationRequest request);

    // ── Business classification ───────────────────────────────────────────
    BusinessClassification.BusinessClassificationResponse lookupBusinessClassification(
            BusinessClassification.BusinessClassificationRequest request);
    CompletableFuture<BusinessClassification.BusinessClassificationResponse> lookupBusinessClassificationAsync(
            BusinessClassification.BusinessClassificationRequest request);

    /** GET {@code /api/businessclassification/naics/{digits}} — returns a list of industry codes. */
    List<BusinessClassification.IndustryCodeResponse> lookupNaicsByDigits(String digits);
    CompletableFuture<List<BusinessClassification.IndustryCodeResponse>> lookupNaicsByDigitsAsync(String digits);

    /** GET {@code /api/businessclassification/sic/{digits}} — returns a list of industry codes. */
    List<BusinessClassification.IndustryCodeResponse> lookupSicByDigits(String digits);
    CompletableFuture<List<BusinessClassification.IndustryCodeResponse>> lookupSicByDigitsAsync(String digits);

    // ── Financial ops ─────────────────────────────────────────────────────
    PaymentTerms.PaymentTermsResponse analyzePaymentTerms(PaymentTerms.PaymentTermsRequest request);
    CompletableFuture<PaymentTerms.PaymentTermsResponse> analyzePaymentTermsAsync(
            PaymentTerms.PaymentTermsRequest request);

    ExchangeRates.ExchangeRateResponse lookupExchangeRates(ExchangeRates.ExchangeRateRequest request);
    CompletableFuture<ExchangeRates.ExchangeRateResponse> lookupExchangeRatesAsync(
            ExchangeRates.ExchangeRateRequest request);

    // ── Ariba supplier ────────────────────────────────────────────────────
    /** Server returns an array of supplier records. */
    List<Ariba.AribaSupplierResponse> lookupAribaSupplier(Ariba.AribaSupplierRequest request);
    CompletableFuture<List<Ariba.AribaSupplierResponse>> lookupAribaSupplierAsync(Ariba.AribaSupplierRequest request);

    Ariba.AribaSupplierResponse validateAribaSupplier(Ariba.AribaSupplierRequest request);
    CompletableFuture<Ariba.AribaSupplierResponse> validateAribaSupplierAsync(Ariba.AribaSupplierRequest request);

    // ── Gender ────────────────────────────────────────────────────────────
    Gender.GenderResponse identifyGender(Gender.GenderRequest request);
    CompletableFuture<Gender.GenderResponse> identifyGenderAsync(Gender.GenderRequest request);

    // ── Continuous screening & bulk job status ────────────────────────────
    /**
     * Continuous screening enrolment. The {@code /api/continuous-screening/screen} endpoint
     * is not part of the canonical Client.API DTOs — request/response shapes are subject to
     * change, so the SDK exposes them as untyped {@code Map<String,Object>} until the server
     * contract stabilises.
     *
     * <p><strong>Status note:</strong> the endpoint may currently return
     * {@code 501 Not Implemented} on environments where continuous-screening pipelines have
     * not been provisioned. The SDK does <em>not</em> retry 501 — callers should treat it as
     * a permanent indicator that the feature is not enabled for the calling subscription
     * and surface an appropriate user-facing message.
     */
    java.util.Map<String, Object> screenContinuous(java.util.Map<String, Object> request);
    CompletableFuture<java.util.Map<String, Object>> screenContinuousAsync(java.util.Map<String, Object> request);

    Bulk.BulkStatusResponse checkBulkStatus(Bulk.BulkStatusRequest request);
    CompletableFuture<Bulk.BulkStatusResponse> checkBulkStatusAsync(Bulk.BulkStatusRequest request);

    // ── Bulk submit/pickup pairs ──────────────────────────────────────────
    /** Submit body: bare {@link List} of {@link Address.AddressRequest} records. */
    Bulk.BulkSubmitResponse submitBulkAddressValidate(List<Address.AddressRequest> records);
    CompletableFuture<Bulk.BulkSubmitResponse> submitBulkAddressValidateAsync(List<Address.AddressRequest> records);

    /** Pickup result: bare {@link List} of {@link Address.AddressResponse}. */
    List<Address.AddressResponse> pickupBulkAddressValidate(Bulk.BulkPickupRequest request);
    CompletableFuture<List<Address.AddressResponse>> pickupBulkAddressValidateAsync(Bulk.BulkPickupRequest request);

    /** Submit body: bare {@link List} of {@link Bank.BankAccountProRequest} records (canonical {@code BankAccountNumberRequest}). */
    Bulk.BulkSubmitResponse submitBulkBankProValidate(List<Bank.BankAccountProRequest> records);
    CompletableFuture<Bulk.BulkSubmitResponse> submitBulkBankProValidateAsync(List<Bank.BankAccountProRequest> records);

    /** Pickup result: bare {@link List} of {@link Bank.BankAccountProResponse} (canonical {@code BankAccountNumberProResponse}). */
    List<Bank.BankAccountProResponse> pickupBulkBankProValidate(Bulk.BulkPickupRequest request);
    CompletableFuture<List<Bank.BankAccountProResponse>> pickupBulkBankProValidateAsync(Bulk.BulkPickupRequest request);

    /** Submit body: bare {@link List} of {@link Tax.TaxRequest} records. */
    Bulk.BulkSubmitResponse submitBulkTaxValidate(List<Tax.TaxRequest> records);
    CompletableFuture<Bulk.BulkSubmitResponse> submitBulkTaxValidateAsync(List<Tax.TaxRequest> records);

    /** Pickup result: bare {@link List} of {@link Tax.TaxResponse}. */
    List<Tax.TaxResponse> pickupBulkTaxValidate(Bulk.BulkPickupRequest request);
    CompletableFuture<List<Tax.TaxResponse>> pickupBulkTaxValidateAsync(Bulk.BulkPickupRequest request);

    /** Submit body: bare {@link List} of opaque lookup records (typically {@code Map<String,Object>}). */
    Bulk.BulkSubmitResponse submitBulkSmartVmDataLookup(List<java.util.Map<String, Object>> records);
    CompletableFuture<Bulk.BulkSubmitResponse> submitBulkSmartVmDataLookupAsync(List<java.util.Map<String, Object>> records);

    /** Pickup result: bare {@link List} of opaque lookup records. */
    List<java.util.Map<String, Object>> pickupBulkSmartVmDataLookup(Bulk.BulkPickupRequest request);
    CompletableFuture<List<java.util.Map<String, Object>>> pickupBulkSmartVmDataLookupAsync(Bulk.BulkPickupRequest request);
}
