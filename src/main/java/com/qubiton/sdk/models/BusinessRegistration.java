package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Business registration request and response DTOs. */
public final class BusinessRegistration {
    private BusinessRegistration() {}

    /**
     * Request body for {@code POST /api/businessregistration/lookup}.
     * Note: the canonical field is {@code entityName} (not {@code companyName}).
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessRegistrationRequest {
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("country") private String country;
        @JsonProperty("state") private String state;
        @JsonProperty("city") private String city;

        public String getEntityName() { return entityName; }
        public BusinessRegistrationRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getCountry() { return country; }
        public BusinessRegistrationRequest setCountry(String v) { this.country = v; return this; }
        public String getState() { return state; }
        public BusinessRegistrationRequest setState(String v) { this.state = v; return this; }
        public String getCity() { return city; }
        public BusinessRegistrationRequest setCity(String v) { this.city = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BusinessRegistrationRequest r = new BusinessRegistrationRequest();
            public Builder entityName(String v) { r.entityName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public BusinessRegistrationRequest build() { return r; }
        }
    }

    /** A single registered business address. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessRegistrationAddress {
        @JsonProperty("addressType") private String addressType;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zip") private String zip;

        public String getAddressType() { return addressType; }
        public void setAddressType(String v) { this.addressType = v; }
        public String getAddressLine1() { return addressLine1; }
        public void setAddressLine1(String v) { this.addressLine1 = v; }
        public String getAddressLine2() { return addressLine2; }
        public void setAddressLine2(String v) { this.addressLine2 = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getZip() { return zip; }
        public void setZip(String v) { this.zip = v; }
    }

    /** A person (officer/director) associated with a registration. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessRegistrationPerson {
        @JsonProperty("name") private String name;
        @JsonProperty("designation") private String designation;
        @JsonProperty("addresses") private List<BusinessRegistrationAddress> addresses;

        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getDesignation() { return designation; }
        public void setDesignation(String v) { this.designation = v; }
        public List<BusinessRegistrationAddress> getAddresses() { return addresses; }
        public void setAddresses(List<BusinessRegistrationAddress> v) { this.addresses = v; }
    }

    /** A phone number associated with a business registration. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessRegistrationPhone {
        @JsonProperty("phoneType") private String phoneType;
        @JsonProperty("phoneNumber") private String phoneNumber;

        public String getPhoneType() { return phoneType; }
        public void setPhoneType(String v) { this.phoneType = v; }
        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String v) { this.phoneNumber = v; }
    }

    /** A single business entity returned by a registration lookup. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessRegistrationRecord {
        @JsonProperty("registrationId") private String registrationId;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("status") private String status;
        @JsonProperty("statusReason") private String statusReason;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("businessEntityTypeDescription") private String businessEntityTypeDescription;
        @JsonProperty("jurisdiction") private String jurisdiction;
        @JsonProperty("registrationDate") private String registrationDate;
        @JsonProperty("formationDate") private String formationDate;
        @JsonProperty("expirationDate") private String expirationDate;
        @JsonProperty("duration") private String duration;
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("previousEntityNames") private List<String> previousEntityNames;
        @JsonProperty("addresses") private List<BusinessRegistrationAddress> addresses;
        @JsonProperty("persons") private List<BusinessRegistrationPerson> persons;
        @JsonProperty("phones") private List<BusinessRegistrationPhone> phones;

        public String getRegistrationId() { return registrationId; }
        public void setRegistrationId(String v) { this.registrationId = v; }
        public String getEntityName() { return entityName; }
        public void setEntityName(String v) { this.entityName = v; }
        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
        public String getStatusReason() { return statusReason; }
        public void setStatusReason(String v) { this.statusReason = v; }
        public String getBusinessEntityType() { return businessEntityType; }
        public void setBusinessEntityType(String v) { this.businessEntityType = v; }
        public String getBusinessEntityTypeDescription() { return businessEntityTypeDescription; }
        public void setBusinessEntityTypeDescription(String v) { this.businessEntityTypeDescription = v; }
        public String getJurisdiction() { return jurisdiction; }
        public void setJurisdiction(String v) { this.jurisdiction = v; }
        public String getRegistrationDate() { return registrationDate; }
        public void setRegistrationDate(String v) { this.registrationDate = v; }
        public String getFormationDate() { return formationDate; }
        public void setFormationDate(String v) { this.formationDate = v; }
        public String getExpirationDate() { return expirationDate; }
        public void setExpirationDate(String v) { this.expirationDate = v; }
        public String getDuration() { return duration; }
        public void setDuration(String v) { this.duration = v; }
        public String getIdentityNumber() { return identityNumber; }
        public void setIdentityNumber(String v) { this.identityNumber = v; }
        public List<String> getPreviousEntityNames() { return previousEntityNames; }
        public void setPreviousEntityNames(List<String> v) { this.previousEntityNames = v; }
        public List<BusinessRegistrationAddress> getAddresses() { return addresses; }
        public void setAddresses(List<BusinessRegistrationAddress> v) { this.addresses = v; }
        public List<BusinessRegistrationPerson> getPersons() { return persons; }
        public void setPersons(List<BusinessRegistrationPerson> v) { this.persons = v; }
        public List<BusinessRegistrationPhone> getPhones() { return phones; }
        public void setPhones(List<BusinessRegistrationPhone> v) { this.phones = v; }
    }

    /** Response body for {@code POST /api/businessregistration/lookup}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BusinessRegistrationResponse {
        @JsonProperty("businessRegistrations") private List<BusinessRegistrationRecord> businessRegistrations;
        @JsonProperty("validationDescription") private String validationDescription;
        @JsonProperty("validationPass") private Boolean validationPass;
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public List<BusinessRegistrationRecord> getBusinessRegistrations() { return businessRegistrations; }
        public void setBusinessRegistrations(List<BusinessRegistrationRecord> v) { this.businessRegistrations = v; }
        public String getValidationDescription() { return validationDescription; }
        public void setValidationDescription(String v) { this.validationDescription = v; }
        public Boolean getValidationPass() { return validationPass; }
        public void setValidationPass(Boolean v) { this.validationPass = v; }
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
}
