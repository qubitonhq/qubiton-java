package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

/** Medpass healthcare supplier validation DTOs. */
public final class Medpass {
    private Medpass() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class MedpassRequest {
        @JsonProperty("id") private String id;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("country") private String country;
        @JsonProperty("state") private String state;
        @JsonProperty("city") private String city;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;

        public String getId() { return id; }
        public MedpassRequest setId(String v) { this.id = v; return this; }
        public String getBusinessEntityType() { return businessEntityType; }
        public MedpassRequest setBusinessEntityType(String v) { this.businessEntityType = v; return this; }
        public String getCompanyName() { return companyName; }
        public MedpassRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getIdentityNumber() { return identityNumber; }
        public MedpassRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getCountry() { return country; }
        public MedpassRequest setCountry(String v) { this.country = v; return this; }
        public String getState() { return state; }
        public MedpassRequest setState(String v) { this.state = v; return this; }
        public String getCity() { return city; }
        public MedpassRequest setCity(String v) { this.city = v; return this; }
        public String getPostalCode() { return postalCode; }
        public MedpassRequest setPostalCode(String v) { this.postalCode = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public MedpassRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public MedpassRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final MedpassRequest r = new MedpassRequest();
            public Builder id(String v) { r.id = v; return this; }
            public Builder businessEntityType(String v) { r.businessEntityType = v; return this; }
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder postalCode(String v) { r.postalCode = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder addressLine2(String v) { r.addressLine2 = v; return this; }
            public MedpassRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/medpass/validate}. Mirrors the canonical
     * {@code MedpassResponse} server DTO ({@code BaseValidationResponse} + {@code status},
     * {@code lastUpdatedDate}).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class MedpassResponse {
        @JsonProperty("status") private String status;
        @JsonProperty("lastUpdatedDate") private LocalDate lastUpdatedDate;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
        public LocalDate getLastUpdatedDate() { return lastUpdatedDate; }
        public void setLastUpdatedDate(LocalDate v) { this.lastUpdatedDate = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
