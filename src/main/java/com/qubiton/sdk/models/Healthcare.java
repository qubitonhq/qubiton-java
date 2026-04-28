package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

/** Healthcare provider exclusion list and lookup DTOs. */
public final class Healthcare {
    private Healthcare() {}

    /** Request body for {@code POST /api/providerexclusion/validate} and /lookup. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HealthcareExclusionRequest {
        @JsonProperty("healthCareType") private String healthCareType;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("address") private String address;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zipCode") private String zipCode;

        public String getHealthCareType() { return healthCareType; }
        public HealthcareExclusionRequest setHealthCareType(String v) { this.healthCareType = v; return this; }
        public String getEntityName() { return entityName; }
        public HealthcareExclusionRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getLastName() { return lastName; }
        public HealthcareExclusionRequest setLastName(String v) { this.lastName = v; return this; }
        public String getFirstName() { return firstName; }
        public HealthcareExclusionRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getAddress() { return address; }
        public HealthcareExclusionRequest setAddress(String v) { this.address = v; return this; }
        public String getCity() { return city; }
        public HealthcareExclusionRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public HealthcareExclusionRequest setState(String v) { this.state = v; return this; }
        public String getZipCode() { return zipCode; }
        public HealthcareExclusionRequest setZipCode(String v) { this.zipCode = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final HealthcareExclusionRequest r = new HealthcareExclusionRequest();
            public Builder healthCareType(String v) { r.healthCareType = v; return this; }
            public Builder entityName(String v) { r.entityName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder address(String v) { r.address = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder zipCode(String v) { r.zipCode = v; return this; }
            public HealthcareExclusionRequest build() { return r; }
        }
    }

    /** Healthcare provider exclusion result row, used in both validate and lookup responses. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HealthcareEntity {
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("middleName") private String middleName;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("general") private String general;
        @JsonProperty("speciality") private String speciality;
        @JsonProperty("upin") private String upin;
        @JsonProperty("npi") private String npi;
        @JsonProperty("dateOfBirth") private LocalDate dateOfBirth;
        @JsonProperty("healthCareAddress") private Address.AddressResponse healthCareAddress;
        @JsonProperty("address") private String address;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zipCode") private String zipCode;
        @JsonProperty("exclusionType") private String exclusionType;
        @JsonProperty("exclusionDate") private LocalDate exclusionDate;
        @JsonProperty("reinstatedDate") private LocalDate reinstatedDate;
        @JsonProperty("waiverDate") private LocalDate waiverDate;
        @JsonProperty("waiverState") private String waiverState;
        @JsonProperty("isProviderExcluded") private Boolean isProviderExcluded;

        public String getLastName() { return lastName; }
        public void setLastName(String v) { this.lastName = v; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String v) { this.firstName = v; }
        public String getMiddleName() { return middleName; }
        public void setMiddleName(String v) { this.middleName = v; }
        public String getBusinessName() { return businessName; }
        public void setBusinessName(String v) { this.businessName = v; }
        public String getGeneral() { return general; }
        public void setGeneral(String v) { this.general = v; }
        public String getSpeciality() { return speciality; }
        public void setSpeciality(String v) { this.speciality = v; }
        public String getUpin() { return upin; }
        public void setUpin(String v) { this.upin = v; }
        public String getNpi() { return npi; }
        public void setNpi(String v) { this.npi = v; }
        public LocalDate getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(LocalDate v) { this.dateOfBirth = v; }
        public Address.AddressResponse getHealthCareAddress() { return healthCareAddress; }
        public void setHealthCareAddress(Address.AddressResponse v) { this.healthCareAddress = v; }
        public String getAddress() { return address; }
        public void setAddress(String v) { this.address = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getZipCode() { return zipCode; }
        public void setZipCode(String v) { this.zipCode = v; }
        public String getExclusionType() { return exclusionType; }
        public void setExclusionType(String v) { this.exclusionType = v; }
        public LocalDate getExclusionDate() { return exclusionDate; }
        public void setExclusionDate(LocalDate v) { this.exclusionDate = v; }
        public LocalDate getReinstatedDate() { return reinstatedDate; }
        public void setReinstatedDate(LocalDate v) { this.reinstatedDate = v; }
        public LocalDate getWaiverDate() { return waiverDate; }
        public void setWaiverDate(LocalDate v) { this.waiverDate = v; }
        public String getWaiverState() { return waiverState; }
        public void setWaiverState(String v) { this.waiverState = v; }
        public Boolean getIsProviderExcluded() { return isProviderExcluded; }
        public void setIsProviderExcluded(Boolean v) { this.isProviderExcluded = v; }
    }

    /**
     * Response body for {@code POST /api/providerexclusion/validate}. Mirrors the canonical
     * {@code HealthCareResponse} server DTO (a single match record, not a list).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HealthcareExclusionResponse {
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("middleName") private String middleName;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("general") private String general;
        @JsonProperty("speciality") private String speciality;
        @JsonProperty("upin") private String upin;
        @JsonProperty("npi") private String npi;
        @JsonProperty("dateOfBirth") private LocalDate dateOfBirth;
        @JsonProperty("healthCareAddress") private Address.AddressResponse healthCareAddress;
        @JsonProperty("address") private String address;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zipCode") private String zipCode;
        @JsonProperty("exclusionType") private String exclusionType;
        @JsonProperty("exclusionDate") private LocalDate exclusionDate;
        @JsonProperty("statusUpdateTime") private String statusUpdateTime;
        @JsonProperty("reinstatedDate") private LocalDate reinstatedDate;
        @JsonProperty("waiverDate") private LocalDate waiverDate;
        @JsonProperty("waiverState") private String waiverState;
        @JsonProperty("isProviderExcluded") private Boolean isProviderExcluded;
        @JsonProperty("networkEntityId") private Long networkEntityId;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getLastName() { return lastName; }
        public void setLastName(String v) { this.lastName = v; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String v) { this.firstName = v; }
        public String getMiddleName() { return middleName; }
        public void setMiddleName(String v) { this.middleName = v; }
        public String getBusinessName() { return businessName; }
        public void setBusinessName(String v) { this.businessName = v; }
        public String getGeneral() { return general; }
        public void setGeneral(String v) { this.general = v; }
        public String getSpeciality() { return speciality; }
        public void setSpeciality(String v) { this.speciality = v; }
        public String getUpin() { return upin; }
        public void setUpin(String v) { this.upin = v; }
        public String getNpi() { return npi; }
        public void setNpi(String v) { this.npi = v; }
        public LocalDate getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(LocalDate v) { this.dateOfBirth = v; }
        public Address.AddressResponse getHealthCareAddress() { return healthCareAddress; }
        public void setHealthCareAddress(Address.AddressResponse v) { this.healthCareAddress = v; }
        public String getAddress() { return address; }
        public void setAddress(String v) { this.address = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getZipCode() { return zipCode; }
        public void setZipCode(String v) { this.zipCode = v; }
        public String getExclusionType() { return exclusionType; }
        public void setExclusionType(String v) { this.exclusionType = v; }
        public LocalDate getExclusionDate() { return exclusionDate; }
        public void setExclusionDate(LocalDate v) { this.exclusionDate = v; }
        public String getStatusUpdateTime() { return statusUpdateTime; }
        public void setStatusUpdateTime(String v) { this.statusUpdateTime = v; }
        public LocalDate getReinstatedDate() { return reinstatedDate; }
        public void setReinstatedDate(LocalDate v) { this.reinstatedDate = v; }
        public LocalDate getWaiverDate() { return waiverDate; }
        public void setWaiverDate(LocalDate v) { this.waiverDate = v; }
        public String getWaiverState() { return waiverState; }
        public void setWaiverState(String v) { this.waiverState = v; }
        public Boolean getIsProviderExcluded() { return isProviderExcluded; }
        public void setIsProviderExcluded(Boolean v) { this.isProviderExcluded = v; }
        public Long getNetworkEntityId() { return networkEntityId; }
        public void setNetworkEntityId(Long v) { this.networkEntityId = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    /**
     * Request body for {@code POST /api/healthcare/lookup}. Mirrors the canonical
     * {@code HealthCareExtendedRequest} server DTO. The {@code networkEntityId} field is
     * required (length 18 enforced server-side).
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HealthcareLookupRequest {
        /** Required. Server enforces a length of 18 characters. */
        @JsonProperty("networkEntityId") private String networkEntityId;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("address") private String address;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zipCode") private String zipCode;
        @JsonProperty("healthCareType") private String healthCareType;

        public String getNetworkEntityId() { return networkEntityId; }
        public HealthcareLookupRequest setNetworkEntityId(String v) { this.networkEntityId = v; return this; }
        public String getEntityName() { return entityName; }
        public HealthcareLookupRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getFirstName() { return firstName; }
        public HealthcareLookupRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getLastName() { return lastName; }
        public HealthcareLookupRequest setLastName(String v) { this.lastName = v; return this; }
        public String getAddress() { return address; }
        public HealthcareLookupRequest setAddress(String v) { this.address = v; return this; }
        public String getCity() { return city; }
        public HealthcareLookupRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public HealthcareLookupRequest setState(String v) { this.state = v; return this; }
        public String getZipCode() { return zipCode; }
        public HealthcareLookupRequest setZipCode(String v) { this.zipCode = v; return this; }
        public String getHealthCareType() { return healthCareType; }
        public HealthcareLookupRequest setHealthCareType(String v) { this.healthCareType = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final HealthcareLookupRequest r = new HealthcareLookupRequest();
            public Builder networkEntityId(String v) {
                if (v != null && v.length() != 18) {
                    throw new IllegalArgumentException(
                            "HealthcareLookupRequest.networkEntityId: must be exactly 18 characters, got "
                                    + v.length());
                }
                r.networkEntityId = v;
                return this;
            }
            public Builder entityName(String v) { r.entityName = v; return this; }
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder address(String v) { r.address = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder zipCode(String v) { r.zipCode = v; return this; }
            public Builder healthCareType(String v) { r.healthCareType = v; return this; }
            public HealthcareLookupRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/healthcare/lookup}. Mirrors the canonical
     * {@code HealthCareLookupResponse} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HealthcareLookupResponse {
        @JsonProperty("healthCareLookupEntity") private List<HealthcareEntity> healthCareLookupEntity;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public List<HealthcareEntity> getHealthCareLookupEntity() { return healthCareLookupEntity; }
        public void setHealthCareLookupEntity(List<HealthcareEntity> v) { this.healthCareLookupEntity = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
