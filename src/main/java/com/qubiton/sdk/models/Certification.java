package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

/** Business certification (MBE/WBE/DBE/etc.) DTOs. */
public final class Certification {
    private Certification() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CertificationRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("country") private String country;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zipCode") private String zipCode;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("identityType") private String identityType;
        @JsonProperty("certificationType") private String certificationType;
        @JsonProperty("certificationGroup") private String certificationGroup;
        @JsonProperty("certificationNumber") private String certificationNumber;

        public String getCompanyName() { return companyName; }
        public CertificationRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public CertificationRequest setCountry(String v) { this.country = v; return this; }
        public String getCity() { return city; }
        public CertificationRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public CertificationRequest setState(String v) { this.state = v; return this; }
        public String getZipCode() { return zipCode; }
        public CertificationRequest setZipCode(String v) { this.zipCode = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public CertificationRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public CertificationRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }
        public String getIdentityType() { return identityType; }
        public CertificationRequest setIdentityType(String v) { this.identityType = v; return this; }
        public String getCertificationType() { return certificationType; }
        public CertificationRequest setCertificationType(String v) { this.certificationType = v; return this; }
        public String getCertificationGroup() { return certificationGroup; }
        public CertificationRequest setCertificationGroup(String v) { this.certificationGroup = v; return this; }
        public String getCertificationNumber() { return certificationNumber; }
        public CertificationRequest setCertificationNumber(String v) { this.certificationNumber = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final CertificationRequest r = new CertificationRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder zipCode(String v) { r.zipCode = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder addressLine2(String v) { r.addressLine2 = v; return this; }
            public Builder identityType(String v) { r.identityType = v; return this; }
            public Builder certificationType(String v) { r.certificationType = v; return this; }
            public Builder certificationGroup(String v) { r.certificationGroup = v; return this; }
            public Builder certificationNumber(String v) { r.certificationNumber = v; return this; }
            public CertificationRequest build() { return r; }
        }
    }

    /**
     * Single certification record. Mirrors the canonical {@code CertificationLookupResponse}
     * server DTO. Returned by {@code /api/certification/validate} (single record) and
     * {@code /api/certification/lookup} (list of records).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CertificationResponse {
        @JsonProperty("certificationType") private String certificationType;
        @JsonProperty("certificationTypeGroup") private String certificationTypeGroup;
        @JsonProperty("certificationSubType") private String certificationSubType;
        @JsonProperty("certificationNumber") private String certificationNumber;
        @JsonProperty("certificationGroup") private String certificationGroup;
        @JsonProperty("ethnicGroup") private String ethnicGroup;
        @JsonProperty("certificationAgency") private String certificationAgency;
        @JsonProperty("alternateCertificationAgency") private String alternateCertificationAgency;
        @JsonProperty("certificationSource") private String certificationSource;
        @JsonProperty("startDate") private LocalDate startDate;
        @JsonProperty("issuedDate") private LocalDate issuedDate;
        @JsonProperty("expirationDate") private LocalDate expirationDate;
        @JsonProperty("validationSource") private String validationSource;
        @JsonProperty("standardizedCertificationTypeId") private Integer standardizedCertificationTypeId;
        @JsonProperty("standardizedCertificationGroupId") private Integer standardizedCertificationGroupId;
        @JsonProperty("standardizedCertificationBodyId") private Integer standardizedCertificationBodyId;
        @JsonProperty("certificationGroupName") private String certificationGroupName;
        @JsonProperty("certificationTypeName") private String certificationTypeName;
        @JsonProperty("standardizedCertificationGroupName") private String standardizedCertificationGroupName;
        @JsonProperty("standardizedCertificationTypeName") private String standardizedCertificationTypeName;
        @JsonProperty("standardizedCertificationBodyName") private String standardizedCertificationBodyName;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getCertificationType() { return certificationType; }
        public void setCertificationType(String v) { this.certificationType = v; }
        public String getCertificationTypeGroup() { return certificationTypeGroup; }
        public void setCertificationTypeGroup(String v) { this.certificationTypeGroup = v; }
        public String getCertificationSubType() { return certificationSubType; }
        public void setCertificationSubType(String v) { this.certificationSubType = v; }
        public String getCertificationNumber() { return certificationNumber; }
        public void setCertificationNumber(String v) { this.certificationNumber = v; }
        public String getCertificationGroup() { return certificationGroup; }
        public void setCertificationGroup(String v) { this.certificationGroup = v; }
        public String getEthnicGroup() { return ethnicGroup; }
        public void setEthnicGroup(String v) { this.ethnicGroup = v; }
        public String getCertificationAgency() { return certificationAgency; }
        public void setCertificationAgency(String v) { this.certificationAgency = v; }
        public String getAlternateCertificationAgency() { return alternateCertificationAgency; }
        public void setAlternateCertificationAgency(String v) { this.alternateCertificationAgency = v; }
        public String getCertificationSource() { return certificationSource; }
        public void setCertificationSource(String v) { this.certificationSource = v; }
        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate v) { this.startDate = v; }
        public LocalDate getIssuedDate() { return issuedDate; }
        public void setIssuedDate(LocalDate v) { this.issuedDate = v; }
        public LocalDate getExpirationDate() { return expirationDate; }
        public void setExpirationDate(LocalDate v) { this.expirationDate = v; }
        public String getValidationSource() { return validationSource; }
        public void setValidationSource(String v) { this.validationSource = v; }
        public Integer getStandardizedCertificationTypeId() { return standardizedCertificationTypeId; }
        public void setStandardizedCertificationTypeId(Integer v) { this.standardizedCertificationTypeId = v; }
        public Integer getStandardizedCertificationGroupId() { return standardizedCertificationGroupId; }
        public void setStandardizedCertificationGroupId(Integer v) { this.standardizedCertificationGroupId = v; }
        public Integer getStandardizedCertificationBodyId() { return standardizedCertificationBodyId; }
        public void setStandardizedCertificationBodyId(Integer v) { this.standardizedCertificationBodyId = v; }
        public String getCertificationGroupName() { return certificationGroupName; }
        public void setCertificationGroupName(String v) { this.certificationGroupName = v; }
        public String getCertificationTypeName() { return certificationTypeName; }
        public void setCertificationTypeName(String v) { this.certificationTypeName = v; }
        public String getStandardizedCertificationGroupName() { return standardizedCertificationGroupName; }
        public void setStandardizedCertificationGroupName(String v) { this.standardizedCertificationGroupName = v; }
        public String getStandardizedCertificationTypeName() { return standardizedCertificationTypeName; }
        public void setStandardizedCertificationTypeName(String v) { this.standardizedCertificationTypeName = v; }
        public String getStandardizedCertificationBodyName() { return standardizedCertificationBodyName; }
        public void setStandardizedCertificationBodyName(String v) { this.standardizedCertificationBodyName = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
