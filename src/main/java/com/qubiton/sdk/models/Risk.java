package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Risk and credit lookup DTOs (bankruptcy, credit score, fail rate, entity risk, credit analysis). */
public final class Risk {
    private Risk() {}

    /**
     * Request body for {@code POST /api/risk/lookup}. Mirrors the canonical {@code RiskRequest}
     * server DTO. {@code entityName} and {@code category} are required.
     *
     * <p>Supported categories include: {@code Bankruptcy}, {@code Credit Score}, {@code Fail Rate},
     * {@code Social}, {@code Governance}, {@code Environmental}, plus various Risk Control
     * sub-categories ({@code Child Labor Violation}, {@code OSHA}, {@code Wage Violation}, etc.).
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class RiskLookupRequest {
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("category") private String category;
        @JsonProperty("country") private String country;
        @JsonProperty("maximumArticleCount") private Integer maximumArticleCount;
        @JsonProperty("smartVmNumber") private Long smartVmNumber;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;

        public RiskLookupRequest() {}

        public RiskLookupRequest(String entityName, String category, String country) {
            this.entityName = entityName;
            this.category = category;
            this.country = country;
        }

        public String getEntityName() { return entityName; }
        public RiskLookupRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getCategory() { return category; }
        public RiskLookupRequest setCategory(String v) { this.category = v; return this; }
        public String getCountry() { return country; }
        public RiskLookupRequest setCountry(String v) { this.country = v; return this; }
        public Integer getMaximumArticleCount() { return maximumArticleCount; }
        public RiskLookupRequest setMaximumArticleCount(Integer v) { this.maximumArticleCount = v; return this; }
        public Long getSmartVmNumber() { return smartVmNumber; }
        public RiskLookupRequest setSmartVmNumber(Long v) { this.smartVmNumber = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public RiskLookupRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public RiskLookupRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }
        public String getCity() { return city; }
        public RiskLookupRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public RiskLookupRequest setState(String v) { this.state = v; return this; }
        public String getPostalCode() { return postalCode; }
        public RiskLookupRequest setPostalCode(String v) { this.postalCode = v; return this; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankruptcyRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("country") private String country;

        public String getCompanyName() { return companyName; }
        public BankruptcyRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public BankruptcyRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BankruptcyRequest r = new BankruptcyRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public BankruptcyRequest build() { return r; }
        }
    }

    /**
     * Single legal/regulatory case entry from a risk control lookup.
     *
     * <p><strong>Wire-format note:</strong> the server emits keys with embedded spaces
     * ({@code "case number"}, {@code "case name"}, {@code "case type"}) — these are not
     * camelCased. Jackson's {@link JsonProperty} preserves them literally; do not change
     * to camelCase without updating the canonical {@code RiskControlCase} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class RiskCase {
        @JsonProperty("case number") private String caseNumber;
        @JsonProperty("case name") private String caseName;
        @JsonProperty("case type") private String caseType;
        @JsonProperty("date") private String caseDate;
        @JsonProperty("status") private String status;
        @JsonProperty("location") private String location;
        @JsonProperty("source") private String source;
        @JsonProperty("description") private String description;

        public String getCaseNumber() { return caseNumber; }
        public void setCaseNumber(String v) { this.caseNumber = v; }
        public String getCaseName() { return caseName; }
        public void setCaseName(String v) { this.caseName = v; }
        public String getCaseType() { return caseType; }
        public void setCaseType(String v) { this.caseType = v; }
        public String getCaseDate() { return caseDate; }
        public void setCaseDate(String v) { this.caseDate = v; }
        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
        public String getLocation() { return location; }
        public void setLocation(String v) { this.location = v; }
        public String getSource() { return source; }
        public void setSource(String v) { this.source = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof RiskCase)) return false;
            RiskCase r = (RiskCase) o;
            return Objects.equals(caseNumber, r.caseNumber)
                    && Objects.equals(caseName, r.caseName)
                    && Objects.equals(caseType, r.caseType)
                    && Objects.equals(caseDate, r.caseDate);
        }
        @Override public int hashCode() {
            return Objects.hash(caseNumber, caseName, caseType, caseDate);
        }
        @Override public String toString() {
            return "RiskCase{caseNumber='" + caseNumber + "', caseType='" + caseType + "'}";
        }
    }

    /**
     * Response shape for risk-control lookups via {@code /api/risk/lookup}, including
     * the convenience helpers ({@code Bankruptcy}, {@code Credit Score}, {@code Fail Rate}).
     * Mirrors the canonical {@code RiskControlResponse} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankruptcyResponse {
        @JsonProperty("companyname") private String companyName;
        @JsonProperty("country") private String country;
        @JsonProperty("category") private String category;
        @JsonProperty("cases") private List<RiskCase> cases;
        @JsonProperty("recommendation") private String recommendation;
        @JsonProperty("riskScore") private String riskScore;
        @JsonProperty("categoryValue") private String categoryValue;
        @JsonProperty("qubitOnNumber") private Long qubitOnNumber;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // Inherited from BaseLookupResponse
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        // Inherited from BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getCountry() { return country; }
        public void setCountry(String v) { this.country = v; }
        public String getCategory() { return category; }
        public void setCategory(String v) { this.category = v; }
        public List<RiskCase> getCases() { return cases; }
        public void setCases(List<RiskCase> v) { this.cases = v; }
        public String getRecommendation() { return recommendation; }
        public void setRecommendation(String v) { this.recommendation = v; }
        public String getRiskScore() { return riskScore; }
        public void setRiskScore(String v) { this.riskScore = v; }
        public String getCategoryValue() { return categoryValue; }
        public void setCategoryValue(String v) { this.categoryValue = v; }
        public Long getQubitOnNumber() { return qubitOnNumber; }
        public void setQubitOnNumber(Long v) { this.qubitOnNumber = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getSourceResultCode() { return sourceResultCode; }
        public void setSourceResultCode(String v) { this.sourceResultCode = v; }
        public String getValidationResultCode() { return validationResultCode; }
        public void setValidationResultCode(String v) { this.validationResultCode = v; }
        public String getValidationDate() { return validationDate; }
        public void setValidationDate(String v) { this.validationDate = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CreditScoreRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("country") private String country;

        public String getCompanyName() { return companyName; }
        public CreditScoreRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public CreditScoreRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final CreditScoreRequest r = new CreditScoreRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public CreditScoreRequest build() { return r; }
        }
    }

    /** Same shape as {@link BankruptcyResponse} — a {@code RiskControlResponse} with category=Credit Score. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CreditScoreResponse {
        @JsonProperty("companyname") private String companyName;
        @JsonProperty("country") private String country;
        @JsonProperty("category") private String category;
        @JsonProperty("cases") private List<RiskCase> cases;
        @JsonProperty("recommendation") private String recommendation;
        @JsonProperty("riskScore") private String riskScore;
        @JsonProperty("categoryValue") private String categoryValue;
        @JsonProperty("qubitOnNumber") private Long qubitOnNumber;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // Inherited from BaseLookupResponse
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        // Inherited from BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getCountry() { return country; }
        public void setCountry(String v) { this.country = v; }
        public String getCategory() { return category; }
        public void setCategory(String v) { this.category = v; }
        public List<RiskCase> getCases() { return cases; }
        public void setCases(List<RiskCase> v) { this.cases = v; }
        public String getRecommendation() { return recommendation; }
        public void setRecommendation(String v) { this.recommendation = v; }
        public String getRiskScore() { return riskScore; }
        public void setRiskScore(String v) { this.riskScore = v; }
        public String getCategoryValue() { return categoryValue; }
        public void setCategoryValue(String v) { this.categoryValue = v; }
        public Long getQubitOnNumber() { return qubitOnNumber; }
        public void setQubitOnNumber(Long v) { this.qubitOnNumber = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getSourceResultCode() { return sourceResultCode; }
        public void setSourceResultCode(String v) { this.sourceResultCode = v; }
        public String getValidationResultCode() { return validationResultCode; }
        public void setValidationResultCode(String v) { this.validationResultCode = v; }
        public String getValidationDate() { return validationDate; }
        public void setValidationDate(String v) { this.validationDate = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class FailRateRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("country") private String country;

        public String getCompanyName() { return companyName; }
        public FailRateRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public FailRateRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final FailRateRequest r = new FailRateRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public FailRateRequest build() { return r; }
        }
    }

    /** Same shape as {@link BankruptcyResponse} — a {@code RiskControlResponse} with category=Fail Rate. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class FailRateResponse {
        @JsonProperty("companyname") private String companyName;
        @JsonProperty("country") private String country;
        @JsonProperty("category") private String category;
        @JsonProperty("cases") private List<RiskCase> cases;
        @JsonProperty("recommendation") private String recommendation;
        @JsonProperty("riskScore") private String riskScore;
        @JsonProperty("categoryValue") private String categoryValue;
        @JsonProperty("qubitOnNumber") private Long qubitOnNumber;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // Inherited from BaseLookupResponse
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        // Inherited from BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getCountry() { return country; }
        public void setCountry(String v) { this.country = v; }
        public String getCategory() { return category; }
        public void setCategory(String v) { this.category = v; }
        public List<RiskCase> getCases() { return cases; }
        public void setCases(List<RiskCase> v) { this.cases = v; }
        public String getRecommendation() { return recommendation; }
        public void setRecommendation(String v) { this.recommendation = v; }
        public String getRiskScore() { return riskScore; }
        public void setRiskScore(String v) { this.riskScore = v; }
        public String getCategoryValue() { return categoryValue; }
        public void setCategoryValue(String v) { this.categoryValue = v; }
        public Long getQubitOnNumber() { return qubitOnNumber; }
        public void setQubitOnNumber(Long v) { this.qubitOnNumber = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getSourceResultCode() { return sourceResultCode; }
        public void setSourceResultCode(String v) { this.sourceResultCode = v; }
        public String getValidationResultCode() { return validationResultCode; }
        public void setValidationResultCode(String v) { this.validationResultCode = v; }
        public String getValidationDate() { return validationDate; }
        public void setValidationDate(String v) { this.validationDate = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityRiskRequest {
        @JsonProperty("companyName") private String companyName;
        // Wire field is "CountryOfIncorporation" (PascalCase) — pinned by
        // [JsonPropertyName("CountryOfIncorporation")] on the canonical API DTO,
        // which overrides the global camelCase naming policy. The server is
        // case-sensitive here, so the lowercase alias is silently dropped.
        @JsonProperty("CountryOfIncorporation") private String countryOfIncorporation;
        @JsonProperty("category") private String category;
        @JsonProperty("url") private String url;
        @JsonProperty("businessEntityType") private String businessEntityType;

        public String getCompanyName() { return companyName; }
        public EntityRiskRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountryOfIncorporation() { return countryOfIncorporation; }
        public EntityRiskRequest setCountryOfIncorporation(String v) { this.countryOfIncorporation = v; return this; }
        public String getCategory() { return category; }
        public EntityRiskRequest setCategory(String v) { this.category = v; return this; }
        public String getUrl() { return url; }
        public EntityRiskRequest setUrl(String v) { this.url = v; return this; }
        public String getBusinessEntityType() { return businessEntityType; }
        public EntityRiskRequest setBusinessEntityType(String v) { this.businessEntityType = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final EntityRiskRequest r = new EntityRiskRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder countryOfIncorporation(String v) { r.countryOfIncorporation = v; return this; }
            public Builder category(String v) { r.category = v; return this; }
            public Builder url(String v) { r.url = v; return this; }
            public Builder businessEntityType(String v) { r.businessEntityType = v; return this; }
            public EntityRiskRequest build() { return r; }
        }
    }

    /** Inner category record from {@link EntityRiskResponse}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityRiskCategory {
        @JsonProperty("name") private String name;
        @JsonProperty("score") private Double score;
        @JsonProperty("totalArticles") private Double totalArticles;
        @JsonProperty("sentimentCount") private Map<String, Double> sentimentCount;

        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public Double getTotalArticles() { return totalArticles; }
        public void setTotalArticles(Double v) { this.totalArticles = v; }
        public Map<String, Double> getSentimentCount() { return sentimentCount; }
        public void setSentimentCount(Map<String, Double> v) { this.sentimentCount = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EntityRiskCategory)) return false;
            EntityRiskCategory e = (EntityRiskCategory) o;
            return Objects.equals(name, e.name) && Objects.equals(score, e.score);
        }
        @Override public int hashCode() { return Objects.hash(name, score); }
        @Override public String toString() {
            return "EntityRiskCategory{name='" + name + "', score=" + score + "}";
        }
    }

    /** Risk score record from {@link EntityRiskResponse}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityRiskScore {
        @JsonProperty("category") private String category;
        @JsonProperty("score") private Double score;
        @JsonProperty("totalArticles") private Double totalArticles;

        public String getCategory() { return category; }
        public void setCategory(String v) { this.category = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public Double getTotalArticles() { return totalArticles; }
        public void setTotalArticles(Double v) { this.totalArticles = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EntityRiskScore)) return false;
            EntityRiskScore e = (EntityRiskScore) o;
            return Objects.equals(category, e.category) && Objects.equals(score, e.score);
        }
        @Override public int hashCode() { return Objects.hash(category, score); }
        @Override public String toString() {
            return "EntityRiskScore{category='" + category + "', score=" + score + "}";
        }
    }

    /** Address-level entity risk record. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityAddressRiskResponse {
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("riskScore") private Double riskScore;

        public String getAddressLine1() { return addressLine1; }
        public void setAddressLine1(String v) { this.addressLine1 = v; }
        public String getAddressLine2() { return addressLine2; }
        public void setAddressLine2(String v) { this.addressLine2 = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String v) { this.postalCode = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public Double getRiskScore() { return riskScore; }
        public void setRiskScore(Double v) { this.riskScore = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EntityAddressRiskResponse)) return false;
            EntityAddressRiskResponse e = (EntityAddressRiskResponse) o;
            return Objects.equals(addressLine1, e.addressLine1)
                    && Objects.equals(city, e.city)
                    && Objects.equals(postalCode, e.postalCode);
        }
        @Override public int hashCode() { return Objects.hash(addressLine1, city, postalCode); }
        @Override public String toString() {
            return "EntityAddressRiskResponse{addressLine1='" + addressLine1
                    + "', city='" + city + "', riskScore=" + riskScore + "}";
        }
    }

    /** Phone-level entity risk record. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityPhoneRiskResponse {
        @JsonProperty("phoneNumber") private String phoneNumber;
        @JsonProperty("phoneCountryCode") private String phoneCountryCode;
        @JsonProperty("riskScore") private Double riskScore;

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String v) { this.phoneNumber = v; }
        public String getPhoneCountryCode() { return phoneCountryCode; }
        public void setPhoneCountryCode(String v) { this.phoneCountryCode = v; }
        public Double getRiskScore() { return riskScore; }
        public void setRiskScore(Double v) { this.riskScore = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EntityPhoneRiskResponse)) return false;
            EntityPhoneRiskResponse e = (EntityPhoneRiskResponse) o;
            return Objects.equals(phoneNumber, e.phoneNumber)
                    && Objects.equals(phoneCountryCode, e.phoneCountryCode);
        }
        @Override public int hashCode() { return Objects.hash(phoneNumber, phoneCountryCode); }
        @Override public String toString() {
            return "EntityPhoneRiskResponse{phoneNumber='" + phoneNumber + "', riskScore=" + riskScore + "}";
        }
    }

    /** Identity-level entity risk record. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityIdentityRiskResponse {
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("riskScore") private Double riskScore;

        public String getIdentityNumber() { return identityNumber; }
        public void setIdentityNumber(String v) { this.identityNumber = v; }
        public String getIdentityNumberType() { return identityNumberType; }
        public void setIdentityNumberType(String v) { this.identityNumberType = v; }
        public Double getRiskScore() { return riskScore; }
        public void setRiskScore(Double v) { this.riskScore = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EntityIdentityRiskResponse)) return false;
            EntityIdentityRiskResponse e = (EntityIdentityRiskResponse) o;
            return Objects.equals(identityNumber, e.identityNumber)
                    && Objects.equals(identityNumberType, e.identityNumberType);
        }
        @Override public int hashCode() { return Objects.hash(identityNumber, identityNumberType); }
        @Override public String toString() {
            return "EntityIdentityRiskResponse{identityNumber='" + identityNumber + "', riskScore=" + riskScore + "}";
        }
    }

    /** Person-level entity risk record. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityPersonRiskResponse {
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("middleName") private String middleName;
        @JsonProperty("riskScore") private Double riskScore;

        public String getFirstName() { return firstName; }
        public void setFirstName(String v) { this.firstName = v; }
        public String getLastName() { return lastName; }
        public void setLastName(String v) { this.lastName = v; }
        public String getMiddleName() { return middleName; }
        public void setMiddleName(String v) { this.middleName = v; }
        public Double getRiskScore() { return riskScore; }
        public void setRiskScore(Double v) { this.riskScore = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EntityPersonRiskResponse)) return false;
            EntityPersonRiskResponse e = (EntityPersonRiskResponse) o;
            return Objects.equals(firstName, e.firstName)
                    && Objects.equals(lastName, e.lastName)
                    && Objects.equals(middleName, e.middleName);
        }
        @Override public int hashCode() { return Objects.hash(firstName, lastName, middleName); }
        @Override public String toString() {
            return "EntityPersonRiskResponse{firstName='" + firstName + "', lastName='" + lastName
                    + "', riskScore=" + riskScore + "}";
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EntityRiskResponse {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("name") private String name;
        @JsonProperty("qubitOnCompanyName") private String qubitOnCompanyName;
        @JsonProperty("qubitOnEntityId") private String qubitOnEntityId;
        @JsonProperty("companyNameDBA") private List<String> companyNameDBA;
        @JsonProperty("qubitOnCompanyNameDBA") private List<String> qubitOnCompanyNameDBA;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("qubitOnBusinessEntityType") private String qubitOnBusinessEntityType;
        @JsonProperty("businessEntitySubType") private String businessEntitySubType;
        // Server explicitly sets [JsonPropertyName("CountryOfIncorporation")] and
        // [JsonPropertyName("StateOfIncorporation")] (capitalized). URL (all-caps) is
        // serialized lowercase by the .NET CamelCase policy.
        @JsonProperty("CountryOfIncorporation") private String countryOfIncorporation;
        @JsonProperty("StateOfIncorporation") private String stateOfIncorporation;
        @JsonProperty("url") private List<String> url;
        @JsonProperty("yearStarted") private String yearStarted;
        @JsonProperty("salesVolume") private Double salesVolume;
        @JsonProperty("employeesOnSite") private Double employeesOnSite;
        @JsonProperty("employeesTotal") private Double employeesTotal;
        @JsonProperty("locationType") private String locationType;
        @JsonProperty("lineOfBusiness") private String lineOfBusiness;
        @JsonProperty("highRiskScore") private Double highRiskScore;
        @JsonProperty("isHighRisk") private Boolean isHighRisk;
        @JsonProperty("totalArticles") private Double totalArticles;
        @JsonProperty("sentimentCount") private Map<String, Double> sentimentCount;
        @JsonProperty("categories") private List<EntityRiskCategory> categories;
        @JsonProperty("riskScores") private List<EntityRiskScore> riskScores;
        @JsonProperty("entityAddresses") private List<EntityAddressRiskResponse> entityAddresses;
        @JsonProperty("entityPhones") private List<EntityPhoneRiskResponse> entityPhones;
        @JsonProperty("entityIdentities") private List<EntityIdentityRiskResponse> entityIdentities;
        @JsonProperty("entityPersons") private List<EntityPersonRiskResponse> entityPersons;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getQubitOnCompanyName() { return qubitOnCompanyName; }
        public void setQubitOnCompanyName(String v) { this.qubitOnCompanyName = v; }
        public String getQubitOnEntityId() { return qubitOnEntityId; }
        public void setQubitOnEntityId(String v) { this.qubitOnEntityId = v; }
        public List<String> getCompanyNameDBA() { return companyNameDBA; }
        public void setCompanyNameDBA(List<String> v) { this.companyNameDBA = v; }
        public List<String> getQubitOnCompanyNameDBA() { return qubitOnCompanyNameDBA; }
        public void setQubitOnCompanyNameDBA(List<String> v) { this.qubitOnCompanyNameDBA = v; }
        public String getBusinessEntityType() { return businessEntityType; }
        public void setBusinessEntityType(String v) { this.businessEntityType = v; }
        public String getQubitOnBusinessEntityType() { return qubitOnBusinessEntityType; }
        public void setQubitOnBusinessEntityType(String v) { this.qubitOnBusinessEntityType = v; }
        public String getBusinessEntitySubType() { return businessEntitySubType; }
        public void setBusinessEntitySubType(String v) { this.businessEntitySubType = v; }
        public String getCountryOfIncorporation() { return countryOfIncorporation; }
        public void setCountryOfIncorporation(String v) { this.countryOfIncorporation = v; }
        public String getStateOfIncorporation() { return stateOfIncorporation; }
        public void setStateOfIncorporation(String v) { this.stateOfIncorporation = v; }
        public List<String> getUrl() { return url; }
        public void setUrl(List<String> v) { this.url = v; }
        public String getYearStarted() { return yearStarted; }
        public void setYearStarted(String v) { this.yearStarted = v; }
        public Double getSalesVolume() { return salesVolume; }
        public void setSalesVolume(Double v) { this.salesVolume = v; }
        public Double getEmployeesOnSite() { return employeesOnSite; }
        public void setEmployeesOnSite(Double v) { this.employeesOnSite = v; }
        public Double getEmployeesTotal() { return employeesTotal; }
        public void setEmployeesTotal(Double v) { this.employeesTotal = v; }
        public String getLocationType() { return locationType; }
        public void setLocationType(String v) { this.locationType = v; }
        public String getLineOfBusiness() { return lineOfBusiness; }
        public void setLineOfBusiness(String v) { this.lineOfBusiness = v; }
        public Double getHighRiskScore() { return highRiskScore; }
        public void setHighRiskScore(Double v) { this.highRiskScore = v; }
        public Boolean getIsHighRisk() { return isHighRisk; }
        public void setIsHighRisk(Boolean v) { this.isHighRisk = v; }
        public Double getTotalArticles() { return totalArticles; }
        public void setTotalArticles(Double v) { this.totalArticles = v; }
        public Map<String, Double> getSentimentCount() { return sentimentCount; }
        public void setSentimentCount(Map<String, Double> v) { this.sentimentCount = v; }
        public List<EntityRiskCategory> getCategories() { return categories; }
        public void setCategories(List<EntityRiskCategory> v) { this.categories = v; }
        public List<EntityRiskScore> getRiskScores() { return riskScores; }
        public void setRiskScores(List<EntityRiskScore> v) { this.riskScores = v; }
        public List<EntityAddressRiskResponse> getEntityAddresses() { return entityAddresses; }
        public void setEntityAddresses(List<EntityAddressRiskResponse> v) { this.entityAddresses = v; }
        public List<EntityPhoneRiskResponse> getEntityPhones() { return entityPhones; }
        public void setEntityPhones(List<EntityPhoneRiskResponse> v) { this.entityPhones = v; }
        public List<EntityIdentityRiskResponse> getEntityIdentities() { return entityIdentities; }
        public void setEntityIdentities(List<EntityIdentityRiskResponse> v) { this.entityIdentities = v; }
        public List<EntityPersonRiskResponse> getEntityPersons() { return entityPersons; }
        public void setEntityPersons(List<EntityPersonRiskResponse> v) { this.entityPersons = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CreditAnalysisRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("country") private String country;
        @JsonProperty("dunsNumber") private String dunsNumber;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("addressLine2") private String addressLine2;

        public String getCompanyName() { return companyName; }
        public CreditAnalysisRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public CreditAnalysisRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getCity() { return city; }
        public CreditAnalysisRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public CreditAnalysisRequest setState(String v) { this.state = v; return this; }
        public String getCountry() { return country; }
        public CreditAnalysisRequest setCountry(String v) { this.country = v; return this; }
        public String getDunsNumber() { return dunsNumber; }
        public CreditAnalysisRequest setDunsNumber(String v) { this.dunsNumber = v; return this; }
        public String getPostalCode() { return postalCode; }
        public CreditAnalysisRequest setPostalCode(String v) { this.postalCode = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public CreditAnalysisRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final CreditAnalysisRequest r = new CreditAnalysisRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder dunsNumber(String v) { r.dunsNumber = v; return this; }
            public Builder postalCode(String v) { r.postalCode = v; return this; }
            public Builder addressLine2(String v) { r.addressLine2 = v; return this; }
            public CreditAnalysisRequest build() { return r; }
        }
    }

    /** Bureau identifier from a {@link CreditAnalysisResponse} application. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BureauIdEntry {
        @JsonProperty("businessBureauName") private String businessBureauName;
        @JsonProperty("bureauNameSpecified") private Boolean bureauNameSpecified;
        @JsonProperty("businessBureauId") private String businessBureauId;

        public String getBusinessBureauName() { return businessBureauName; }
        public void setBusinessBureauName(String v) { this.businessBureauName = v; }
        public Boolean getBureauNameSpecified() { return bureauNameSpecified; }
        public void setBureauNameSpecified(Boolean v) { this.bureauNameSpecified = v; }
        public String getBusinessBureauId() { return businessBureauId; }
        public void setBusinessBureauId(String v) { this.businessBureauId = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BureauIdEntry)) return false;
            BureauIdEntry b = (BureauIdEntry) o;
            return Objects.equals(businessBureauName, b.businessBureauName)
                    && Objects.equals(businessBureauId, b.businessBureauId);
        }
        @Override public int hashCode() { return Objects.hash(businessBureauName, businessBureauId); }
        @Override public String toString() {
            return "BureauIdEntry{businessBureauName='" + businessBureauName
                    + "', businessBureauId='" + businessBureauId + "'}";
        }
    }

    /** Bureau company match from a {@link CreditAnalysisResponse}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BureauCompany {
        @JsonProperty("bureauCompanyAddress") private Map<String, Object> bureauCompanyAddress;
        @JsonProperty("bureauIdentifierNumber") private String bureauIdentifierNumber;
        @JsonProperty("bureauName") private String bureauName;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("locationIndicator") private String locationIndicator;
        @JsonProperty("locationIndicatorExplanation") private String locationIndicatorExplanation;
        @JsonProperty("matchScore") private Integer matchScore;
        @JsonProperty("telephone") private String telephone;

        public Map<String, Object> getBureauCompanyAddress() { return bureauCompanyAddress; }
        public void setBureauCompanyAddress(Map<String, Object> v) { this.bureauCompanyAddress = v; }
        public String getBureauIdentifierNumber() { return bureauIdentifierNumber; }
        public void setBureauIdentifierNumber(String v) { this.bureauIdentifierNumber = v; }
        public String getBureauName() { return bureauName; }
        public void setBureauName(String v) { this.bureauName = v; }
        public String getBusinessName() { return businessName; }
        public void setBusinessName(String v) { this.businessName = v; }
        public String getLocationIndicator() { return locationIndicator; }
        public void setLocationIndicator(String v) { this.locationIndicator = v; }
        public String getLocationIndicatorExplanation() { return locationIndicatorExplanation; }
        public void setLocationIndicatorExplanation(String v) { this.locationIndicatorExplanation = v; }
        public Integer getMatchScore() { return matchScore; }
        public void setMatchScore(Integer v) { this.matchScore = v; }
        public String getTelephone() { return telephone; }
        public void setTelephone(String v) { this.telephone = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BureauCompany)) return false;
            BureauCompany b = (BureauCompany) o;
            return Objects.equals(bureauIdentifierNumber, b.bureauIdentifierNumber)
                    && Objects.equals(bureauName, b.bureauName)
                    && Objects.equals(businessName, b.businessName);
        }
        @Override public int hashCode() {
            return Objects.hash(bureauIdentifierNumber, bureauName, businessName);
        }
        @Override public String toString() {
            return "BureauCompany{businessName='" + businessName
                    + "', bureauName='" + bureauName + "', matchScore=" + matchScore + "}";
        }
    }

    /**
     * Response body for {@code POST /api/creditanalysis/lookup} (a {@code CreditAnalysisResponse}).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CreditAnalysisResponse {
        @JsonProperty("applicationCreated") private Boolean applicationCreated;
        @JsonProperty("applicationEcf") private Map<String, Object> applicationEcf;
        @JsonProperty("applicationId") private String applicationId;
        @JsonProperty("bureauCompanyList") private List<BureauCompany> bureauCompanyList;
        @JsonProperty("bureauPullErrorFlag") private Boolean bureauPullErrorFlag;
        @JsonProperty("companyInfoDto") private Map<String, Object> companyInfoDto;
        @JsonProperty("corporateLinkageDto") private Map<String, Object> corporateLinkageDto;
        @JsonProperty("dateOfDecisioning") private LocalDate dateOfDecisioning;
        @JsonProperty("exactMatchFound") private Boolean exactMatchFound;
        @JsonProperty("listOfSimilarsFound") private Boolean listOfSimilarsFound;
        @JsonProperty("noMatchFound") private Boolean noMatchFound;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Boolean getApplicationCreated() { return applicationCreated; }
        public void setApplicationCreated(Boolean v) { this.applicationCreated = v; }
        public Map<String, Object> getApplicationEcf() { return applicationEcf; }
        public void setApplicationEcf(Map<String, Object> v) { this.applicationEcf = v; }
        public String getApplicationId() { return applicationId; }
        public void setApplicationId(String v) { this.applicationId = v; }
        public List<BureauCompany> getBureauCompanyList() { return bureauCompanyList; }
        public void setBureauCompanyList(List<BureauCompany> v) { this.bureauCompanyList = v; }
        public Boolean getBureauPullErrorFlag() { return bureauPullErrorFlag; }
        public void setBureauPullErrorFlag(Boolean v) { this.bureauPullErrorFlag = v; }
        public Map<String, Object> getCompanyInfoDto() { return companyInfoDto; }
        public void setCompanyInfoDto(Map<String, Object> v) { this.companyInfoDto = v; }
        public Map<String, Object> getCorporateLinkageDto() { return corporateLinkageDto; }
        public void setCorporateLinkageDto(Map<String, Object> v) { this.corporateLinkageDto = v; }
        public LocalDate getDateOfDecisioning() { return dateOfDecisioning; }
        public void setDateOfDecisioning(LocalDate v) { this.dateOfDecisioning = v; }
        public Boolean getExactMatchFound() { return exactMatchFound; }
        public void setExactMatchFound(Boolean v) { this.exactMatchFound = v; }
        public Boolean getListOfSimilarsFound() { return listOfSimilarsFound; }
        public void setListOfSimilarsFound(Boolean v) { this.listOfSimilarsFound = v; }
        public Boolean getNoMatchFound() { return noMatchFound; }
        public void setNoMatchFound(Boolean v) { this.noMatchFound = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
