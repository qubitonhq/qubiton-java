package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Beneficial ownership lookup DTOs. */
public final class Ownership {
    private Ownership() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BeneficialOwnershipRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("countryIso2") private String countryIso2;
        @JsonProperty("uboThreshold") private String uboThreshold;
        @JsonProperty("maxLayers") private String maxLayers;

        public String getCompanyName() { return companyName; }
        public BeneficialOwnershipRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountryIso2() { return countryIso2; }
        public BeneficialOwnershipRequest setCountryIso2(String v) { this.countryIso2 = v; return this; }
        public String getUboThreshold() { return uboThreshold; }
        public BeneficialOwnershipRequest setUboThreshold(String v) { this.uboThreshold = v; return this; }
        public String getMaxLayers() { return maxLayers; }
        public BeneficialOwnershipRequest setMaxLayers(String v) { this.maxLayers = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BeneficialOwnershipRequest r = new BeneficialOwnershipRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder countryIso2(String v) { r.countryIso2 = v; return this; }
            public Builder uboThreshold(String v) { r.uboThreshold = v; return this; }
            public Builder maxLayers(String v) { r.maxLayers = v; return this; }
            public BeneficialOwnershipRequest build() { return r; }
        }
    }

    /**
     * Beneficial owner record returned by {@code POST /api/beneficialownership/lookup}.
     * Server returns a JSON array of these records.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BeneficialOwnershipResponse {
        @JsonProperty("ownerName") private String ownerName;
        @JsonProperty("ownerType") private String ownerType;
        @JsonProperty("ownershipPercentage") private Double ownershipPercentage;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("registrationNumber") private String registrationNumber;
        @JsonProperty("controlType") private String controlType;
        @JsonProperty("layer") private Integer layer;
        @JsonProperty("isUltimateBeneficialOwner") private Boolean isUltimateBeneficialOwner;
        @JsonProperty("nationality") private String nationality;
        @JsonProperty("dateOfBirth") private String dateOfBirth;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getOwnerName() { return ownerName; }
        public void setOwnerName(String v) { this.ownerName = v; }
        public String getOwnerType() { return ownerType; }
        public void setOwnerType(String v) { this.ownerType = v; }
        public Double getOwnershipPercentage() { return ownershipPercentage; }
        public void setOwnershipPercentage(Double v) { this.ownershipPercentage = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getRegistrationNumber() { return registrationNumber; }
        public void setRegistrationNumber(String v) { this.registrationNumber = v; }
        public String getControlType() { return controlType; }
        public void setControlType(String v) { this.controlType = v; }
        public Integer getLayer() { return layer; }
        public void setLayer(Integer v) { this.layer = v; }
        public Boolean getIsUltimateBeneficialOwner() { return isUltimateBeneficialOwner; }
        public void setIsUltimateBeneficialOwner(Boolean v) { this.isUltimateBeneficialOwner = v; }
        public String getNationality() { return nationality; }
        public void setNationality(String v) { this.nationality = v; }
        public String getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(String v) { this.dateOfBirth = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
