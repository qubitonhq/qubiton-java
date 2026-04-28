package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Phone validation request and response DTOs. */
public final class Phone {
    private Phone() {}

    /** Request body for {@code POST /api/phone/validate}. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PhoneRequest {
        @JsonProperty("phoneNumber") private String phoneNumber;
        @JsonProperty("country") private String country;
        @JsonProperty("phoneExtension") private String phoneExtension;

        public String getPhoneNumber() { return phoneNumber; }
        public PhoneRequest setPhoneNumber(String v) { this.phoneNumber = v; return this; }
        public String getCountry() { return country; }
        public PhoneRequest setCountry(String v) { this.country = v; return this; }
        public String getPhoneExtension() { return phoneExtension; }
        public PhoneRequest setPhoneExtension(String v) { this.phoneExtension = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final PhoneRequest r = new PhoneRequest();
            public Builder phoneNumber(String v) { r.phoneNumber = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder phoneExtension(String v) { r.phoneExtension = v; return this; }
            public PhoneRequest build() { return r; }
        }
    }

    /** Single alternate-country phone match. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class AlternatePhoneCountry {
        @JsonProperty("fullPhoneNumber") private String fullPhoneNumber;
        @JsonProperty("country") private Common.Country country;

        public String getFullPhoneNumber() { return fullPhoneNumber; }
        public void setFullPhoneNumber(String v) { this.fullPhoneNumber = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
    }

    /** Response body for {@code POST /api/phone/validate}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PhoneResponse {
        @JsonProperty("phoneNumber") private String phoneNumber;
        @JsonProperty("phoneExtension") private String phoneExtension;
        @JsonProperty("phoneCountryCode") private String phoneCountryCode;
        @JsonProperty("fullPhoneNumber") private String fullPhoneNumber;
        @JsonProperty("fraudScore") private Integer fraudScore;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("alternatePhoneCountries") private List<AlternatePhoneCountry> alternatePhoneCountries;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String v) { this.phoneNumber = v; }
        public String getPhoneExtension() { return phoneExtension; }
        public void setPhoneExtension(String v) { this.phoneExtension = v; }
        public String getPhoneCountryCode() { return phoneCountryCode; }
        public void setPhoneCountryCode(String v) { this.phoneCountryCode = v; }
        public String getFullPhoneNumber() { return fullPhoneNumber; }
        public void setFullPhoneNumber(String v) { this.fullPhoneNumber = v; }
        public Integer getFraudScore() { return fraudScore; }
        public void setFraudScore(Integer v) { this.fraudScore = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public List<AlternatePhoneCountry> getAlternatePhoneCountries() { return alternatePhoneCountries; }
        public void setAlternatePhoneCountries(List<AlternatePhoneCountry> v) { this.alternatePhoneCountries = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
