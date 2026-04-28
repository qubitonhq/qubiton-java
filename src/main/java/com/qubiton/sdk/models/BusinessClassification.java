package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** NAICS/SIC business classification DTOs. */
public final class BusinessClassification {
    private BusinessClassification() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessClassificationRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("country") private String country;
        @JsonProperty("address1") private String address1;
        @JsonProperty("address2") private String address2;
        @JsonProperty("phone") private String phone;
        @JsonProperty("postalCode") private String postalCode;

        public String getCompanyName() { return companyName; }
        public BusinessClassificationRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCity() { return city; }
        public BusinessClassificationRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public BusinessClassificationRequest setState(String v) { this.state = v; return this; }
        public String getCountry() { return country; }
        public BusinessClassificationRequest setCountry(String v) { this.country = v; return this; }
        public String getAddress1() { return address1; }
        public BusinessClassificationRequest setAddress1(String v) { this.address1 = v; return this; }
        public String getAddress2() { return address2; }
        public BusinessClassificationRequest setAddress2(String v) { this.address2 = v; return this; }
        public String getPhone() { return phone; }
        public BusinessClassificationRequest setPhone(String v) { this.phone = v; return this; }
        public String getPostalCode() { return postalCode; }
        public BusinessClassificationRequest setPostalCode(String v) { this.postalCode = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BusinessClassificationRequest r = new BusinessClassificationRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder address1(String v) { r.address1 = v; return this; }
            public Builder address2(String v) { r.address2 = v; return this; }
            public Builder phone(String v) { r.phone = v; return this; }
            public Builder postalCode(String v) { r.postalCode = v; return this; }
            public BusinessClassificationRequest build() { return r; }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessClassificationResponse {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("industryCodes") private List<IndustryCodeResponse> industryCodes;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public List<IndustryCodeResponse> getIndustryCodes() { return industryCodes; }
        public void setIndustryCodes(List<IndustryCodeResponse> v) { this.industryCodes = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    /**
     * Single industry-code record. Mirrors the canonical {@code IndustryCodeResponse} server DTO.
     * Used inside {@link BusinessClassificationResponse#getIndustryCodes()} and as the element
     * of the {@code List} returned from {@code GET /api/businessclassification/naics/{digits}}
     * and {@code /sic/{digits}}.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IndustryCodeResponse {
        /** {@code SIC1}, {@code SIC2}, {@code NAICS1}, {@code 4DigitSIC1}, etc. */
        @JsonProperty("industryCodeType") private String industryCodeType;
        @JsonProperty("industryCodeValue") private String industryCodeValue;
        @JsonProperty("industryCodeDescription") private String industryCodeDescription;

        public String getIndustryCodeType() { return industryCodeType; }
        public void setIndustryCodeType(String v) { this.industryCodeType = v; }
        public String getIndustryCodeValue() { return industryCodeValue; }
        public void setIndustryCodeValue(String v) { this.industryCodeValue = v; }
        public String getIndustryCodeDescription() { return industryCodeDescription; }
        public void setIndustryCodeDescription(String v) { this.industryCodeDescription = v; }
    }
}
