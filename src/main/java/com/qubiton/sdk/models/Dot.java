package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/** USDOT/FMCSA carrier lookup DTOs. */
public final class Dot {
    private Dot() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DOTCarrierRequest {
        @JsonProperty("dotNumber") private String dotNumber;
        @JsonProperty("entityName") private String entityName;

        public String getDotNumber() { return dotNumber; }
        public DOTCarrierRequest setDotNumber(String v) { this.dotNumber = v; return this; }
        public String getEntityName() { return entityName; }
        public DOTCarrierRequest setEntityName(String v) { this.entityName = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final DOTCarrierRequest r = new DOTCarrierRequest();
            public Builder dotNumber(String v) { r.dotNumber = v; return this; }
            public Builder entityName(String v) { r.entityName = v; return this; }
            public DOTCarrierRequest build() { return r; }
        }
    }

    /** Inner motor-carrier entity record from the canonical {@code DOTMotorCarrierEntity} server DTO. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DOTMotorCarrierEntity {
        @JsonProperty("dotNumber") private String dotNumber;
        @JsonProperty("legalName") private String legalName;
        @JsonProperty("doingBusinessAsName") private String doingBusinessAsName;
        @JsonProperty("carrierOperation") private String carrierOperation;
        @JsonProperty("safetyRating") private String safetyRating;
        @JsonProperty("dotPhysicalAddress") private Address.AddressResponse dotPhysicalAddress;
        @JsonProperty("dotMailAddress") private Address.AddressResponse dotMailAddress;
        @JsonProperty("dotEmail") private Email.EmailResponse dotEmail;
        @JsonProperty("dotPhone") private Phone.PhoneResponse dotPhone;
        @JsonProperty("fax") private String fax;
        @JsonProperty("dotCensus") private Map<String, Object> dotCensus;
        @JsonProperty("dotCrash") private List<Map<String, Object>> dotCrash;
        @JsonProperty("dotInspection") private List<Map<String, Object>> dotInspection;
        @JsonProperty("dotViolation") private List<Map<String, Object>> dotViolation;
        @JsonProperty("dotSafetyMeasurementSystemResults") private List<Map<String, Object>> dotSafetyMeasurementSystemResults;

        public String getDotNumber() { return dotNumber; }
        public void setDotNumber(String v) { this.dotNumber = v; }
        public String getLegalName() { return legalName; }
        public void setLegalName(String v) { this.legalName = v; }
        public String getDoingBusinessAsName() { return doingBusinessAsName; }
        public void setDoingBusinessAsName(String v) { this.doingBusinessAsName = v; }
        public String getCarrierOperation() { return carrierOperation; }
        public void setCarrierOperation(String v) { this.carrierOperation = v; }
        public String getSafetyRating() { return safetyRating; }
        public void setSafetyRating(String v) { this.safetyRating = v; }
        public Address.AddressResponse getDotPhysicalAddress() { return dotPhysicalAddress; }
        public void setDotPhysicalAddress(Address.AddressResponse v) { this.dotPhysicalAddress = v; }
        public Address.AddressResponse getDotMailAddress() { return dotMailAddress; }
        public void setDotMailAddress(Address.AddressResponse v) { this.dotMailAddress = v; }
        public Email.EmailResponse getDotEmail() { return dotEmail; }
        public void setDotEmail(Email.EmailResponse v) { this.dotEmail = v; }
        public Phone.PhoneResponse getDotPhone() { return dotPhone; }
        public void setDotPhone(Phone.PhoneResponse v) { this.dotPhone = v; }
        public String getFax() { return fax; }
        public void setFax(String v) { this.fax = v; }
        public Map<String, Object> getDotCensus() { return dotCensus; }
        public void setDotCensus(Map<String, Object> v) { this.dotCensus = v; }
        public List<Map<String, Object>> getDotCrash() { return dotCrash; }
        public void setDotCrash(List<Map<String, Object>> v) { this.dotCrash = v; }
        public List<Map<String, Object>> getDotInspection() { return dotInspection; }
        public void setDotInspection(List<Map<String, Object>> v) { this.dotInspection = v; }
        public List<Map<String, Object>> getDotViolation() { return dotViolation; }
        public void setDotViolation(List<Map<String, Object>> v) { this.dotViolation = v; }
        public List<Map<String, Object>> getDotSafetyMeasurementSystemResults() { return dotSafetyMeasurementSystemResults; }
        public void setDotSafetyMeasurementSystemResults(List<Map<String, Object>> v) { this.dotSafetyMeasurementSystemResults = v; }
    }

    /**
     * Response element for {@code POST /api/dot/fmcsa/lookup}. Mirrors the canonical
     * {@code DOTMotorCarrierResponse} server DTO. Server returns a list of these (one per
     * carrier match).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DOTCarrierResponse {
        @JsonProperty("dotMotorCarrierEntity") private List<DOTMotorCarrierEntity> dotMotorCarrierEntity;
        @JsonProperty("validationDescription") private String validationDescription;
        @JsonProperty("validationPass") private Boolean validationPass;
        @JsonProperty("request") private Map<String, Object> request;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public List<DOTMotorCarrierEntity> getDotMotorCarrierEntity() { return dotMotorCarrierEntity; }
        public void setDotMotorCarrierEntity(List<DOTMotorCarrierEntity> v) { this.dotMotorCarrierEntity = v; }
        public String getValidationDescription() { return validationDescription; }
        public void setValidationDescription(String v) { this.validationDescription = v; }
        public Boolean getValidationPass() { return validationPass; }
        public void setValidationPass(Boolean v) { this.validationPass = v; }
        public Map<String, Object> getRequest() { return request; }
        public void setRequest(Map<String, Object> v) { this.request = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
