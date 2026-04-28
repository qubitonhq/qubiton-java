package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/** Indian identity document validation DTOs. */
public final class IndiaIdentity {
    private IndiaIdentity() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IndiaIdentityRequest {
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("dob") private String dob;

        public String getIdentityNumber() { return identityNumber; }
        public IndiaIdentityRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getIdentityNumberType() { return identityNumberType; }
        public IndiaIdentityRequest setIdentityNumberType(String v) { this.identityNumberType = v; return this; }
        public String getEntityName() { return entityName; }
        public IndiaIdentityRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getDob() { return dob; }
        public IndiaIdentityRequest setDob(String v) { this.dob = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final IndiaIdentityRequest r = new IndiaIdentityRequest();
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder identityNumberType(String v) { r.identityNumberType = v; return this; }
            public Builder entityName(String v) { r.entityName = v; return this; }
            public Builder dob(String v) { r.dob = v; return this; }
            public IndiaIdentityRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/inidentity/validate}. The canonical
     * {@code INIdentityResponse} extends {@code BaseTaxResponse} — fields below mirror that
     * shape (identityNumber, entityName, taxAddress, etc.).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IndiaIdentityResponse {
        @JsonProperty("identityNumberValidationID") private Long identityNumberValidationID;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("requestedByIPAddress") private String requestedByIPAddress;
        @JsonProperty("taxAddress") private Address.AddressResponse taxAddress;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("smartvmBusinessEntityType") private String smartvmBusinessEntityType;
        @JsonProperty("taxAdditionalInfo") private Map<String, Object> taxAdditionalInfo;
        @JsonProperty("subSection") private Integer subSection;
        @JsonProperty("subSectionCode") private String subSectionCode;
        @JsonProperty("subSectionDescription") private String subSectionDescription;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Long getIdentityNumberValidationID() { return identityNumberValidationID; }
        public void setIdentityNumberValidationID(Long v) { this.identityNumberValidationID = v; }
        public String getIdentityNumberType() { return identityNumberType; }
        public void setIdentityNumberType(String v) { this.identityNumberType = v; }
        public String getIdentityNumber() { return identityNumber; }
        public void setIdentityNumber(String v) { this.identityNumber = v; }
        public String getEntityName() { return entityName; }
        public void setEntityName(String v) { this.entityName = v; }
        public String getRequestedByIPAddress() { return requestedByIPAddress; }
        public void setRequestedByIPAddress(String v) { this.requestedByIPAddress = v; }
        public Address.AddressResponse getTaxAddress() { return taxAddress; }
        public void setTaxAddress(Address.AddressResponse v) { this.taxAddress = v; }
        public String getBusinessEntityType() { return businessEntityType; }
        public void setBusinessEntityType(String v) { this.businessEntityType = v; }
        public String getSmartvmBusinessEntityType() { return smartvmBusinessEntityType; }
        public void setSmartvmBusinessEntityType(String v) { this.smartvmBusinessEntityType = v; }
        public Map<String, Object> getTaxAdditionalInfo() { return taxAdditionalInfo; }
        public void setTaxAdditionalInfo(Map<String, Object> v) { this.taxAdditionalInfo = v; }
        public Integer getSubSection() { return subSection; }
        public void setSubSection(Integer v) { this.subSection = v; }
        public String getSubSectionCode() { return subSectionCode; }
        public void setSubSectionCode(String v) { this.subSectionCode = v; }
        public String getSubSectionDescription() { return subSectionDescription; }
        public void setSubSectionDescription(String v) { this.subSectionDescription = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
