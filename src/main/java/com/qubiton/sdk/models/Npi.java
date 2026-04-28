package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

/** US National Provider Identifier (NPI) validation DTOs. */
public final class Npi {
    private Npi() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class NPIRequest {
        @JsonProperty("npi") private String npi;
        @JsonProperty("organizationName") private String organizationName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("middleName") private String middleName;

        public String getNpi() { return npi; }
        public NPIRequest setNpi(String v) { this.npi = v; return this; }
        public String getOrganizationName() { return organizationName; }
        public NPIRequest setOrganizationName(String v) { this.organizationName = v; return this; }
        public String getLastName() { return lastName; }
        public NPIRequest setLastName(String v) { this.lastName = v; return this; }
        public String getFirstName() { return firstName; }
        public NPIRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getMiddleName() { return middleName; }
        public NPIRequest setMiddleName(String v) { this.middleName = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final NPIRequest r = new NPIRequest();
            public Builder npi(String v) { r.npi = v; return this; }
            public Builder organizationName(String v) { r.organizationName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder middleName(String v) { r.middleName = v; return this; }
            public NPIRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/nationalprovideridentifier/validate}. Mirrors the
     * canonical {@code NPIResponse} server DTO. Most provider-taxonomy and license fields are
     * indexed (1..15); only the most commonly used fields are exposed as typed accessors.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class NPIResponse {
        @JsonProperty("npi") private Long npi;
        @JsonProperty("providerOrganizationName") private String providerOrganizationName;
        @JsonProperty("providerLastName") private String providerLastName;
        @JsonProperty("providerFirstName") private String providerFirstName;
        @JsonProperty("providerMiddleName") private String providerMiddleName;
        @JsonProperty("providerNameSuffixText") private String providerNameSuffixText;
        @JsonProperty("providerFirstLineBusinessMailingAddress") private String providerFirstLineBusinessMailingAddress;
        @JsonProperty("providerSecondLineBusinessMailingAddress") private String providerSecondLineBusinessMailingAddress;
        @JsonProperty("providerBusinessMailingAddressCityName") private String providerBusinessMailingAddressCityName;
        @JsonProperty("providerBusinessMailingAddressStateName") private String providerBusinessMailingAddressStateName;
        @JsonProperty("providerBusinessMailingAddressPostalCode") private String providerBusinessMailingAddressPostalCode;
        @JsonProperty("providerBusinessMailingAddressCountryCode") private String providerBusinessMailingAddressCountryCode;
        @JsonProperty("providerBusinessMailingAddressTelephoneNumber") private String providerBusinessMailingAddressTelephoneNumber;
        @JsonProperty("lastUpdateDate") private LocalDate lastUpdateDate;
        @JsonProperty("npiDeactivationReasonCode") private String npiDeactivationReasonCode;
        @JsonProperty("npiDeactivationDate") private LocalDate npiDeactivationDate;
        @JsonProperty("npiReactivationDate") private LocalDate npiReactivationDate;
        @JsonProperty("authorizedOfficialLastName") private String authorizedOfficialLastName;
        @JsonProperty("authorizedOfficialFirstName") private String authorizedOfficialFirstName;
        @JsonProperty("authorizedOfficialMiddleName") private String authorizedOfficialMiddleName;
        @JsonProperty("authorizedOfficialTitleorPosition") private String authorizedOfficialTitleorPosition;
        @JsonProperty("authorizedOfficialTelephoneNumber") private String authorizedOfficialTelephoneNumber;
        @JsonProperty("isSoleProprietor") private String isSoleProprietor;
        @JsonProperty("isOrganizationSubpart") private String isOrganizationSubpart;
        @JsonProperty("parentOrganizationLBN") private String parentOrganizationLBN;
        @JsonProperty("parentOrganizationTIN") private String parentOrganizationTIN;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Long getNpi() { return npi; }
        public void setNpi(Long v) { this.npi = v; }
        public String getProviderOrganizationName() { return providerOrganizationName; }
        public void setProviderOrganizationName(String v) { this.providerOrganizationName = v; }
        public String getProviderLastName() { return providerLastName; }
        public void setProviderLastName(String v) { this.providerLastName = v; }
        public String getProviderFirstName() { return providerFirstName; }
        public void setProviderFirstName(String v) { this.providerFirstName = v; }
        public String getProviderMiddleName() { return providerMiddleName; }
        public void setProviderMiddleName(String v) { this.providerMiddleName = v; }
        public String getProviderNameSuffixText() { return providerNameSuffixText; }
        public void setProviderNameSuffixText(String v) { this.providerNameSuffixText = v; }
        public String getProviderFirstLineBusinessMailingAddress() { return providerFirstLineBusinessMailingAddress; }
        public void setProviderFirstLineBusinessMailingAddress(String v) { this.providerFirstLineBusinessMailingAddress = v; }
        public String getProviderSecondLineBusinessMailingAddress() { return providerSecondLineBusinessMailingAddress; }
        public void setProviderSecondLineBusinessMailingAddress(String v) { this.providerSecondLineBusinessMailingAddress = v; }
        public String getProviderBusinessMailingAddressCityName() { return providerBusinessMailingAddressCityName; }
        public void setProviderBusinessMailingAddressCityName(String v) { this.providerBusinessMailingAddressCityName = v; }
        public String getProviderBusinessMailingAddressStateName() { return providerBusinessMailingAddressStateName; }
        public void setProviderBusinessMailingAddressStateName(String v) { this.providerBusinessMailingAddressStateName = v; }
        public String getProviderBusinessMailingAddressPostalCode() { return providerBusinessMailingAddressPostalCode; }
        public void setProviderBusinessMailingAddressPostalCode(String v) { this.providerBusinessMailingAddressPostalCode = v; }
        public String getProviderBusinessMailingAddressCountryCode() { return providerBusinessMailingAddressCountryCode; }
        public void setProviderBusinessMailingAddressCountryCode(String v) { this.providerBusinessMailingAddressCountryCode = v; }
        public String getProviderBusinessMailingAddressTelephoneNumber() { return providerBusinessMailingAddressTelephoneNumber; }
        public void setProviderBusinessMailingAddressTelephoneNumber(String v) { this.providerBusinessMailingAddressTelephoneNumber = v; }
        public LocalDate getLastUpdateDate() { return lastUpdateDate; }
        public void setLastUpdateDate(LocalDate v) { this.lastUpdateDate = v; }
        public String getNpiDeactivationReasonCode() { return npiDeactivationReasonCode; }
        public void setNpiDeactivationReasonCode(String v) { this.npiDeactivationReasonCode = v; }
        public LocalDate getNpiDeactivationDate() { return npiDeactivationDate; }
        public void setNpiDeactivationDate(LocalDate v) { this.npiDeactivationDate = v; }
        public LocalDate getNpiReactivationDate() { return npiReactivationDate; }
        public void setNpiReactivationDate(LocalDate v) { this.npiReactivationDate = v; }
        public String getAuthorizedOfficialLastName() { return authorizedOfficialLastName; }
        public void setAuthorizedOfficialLastName(String v) { this.authorizedOfficialLastName = v; }
        public String getAuthorizedOfficialFirstName() { return authorizedOfficialFirstName; }
        public void setAuthorizedOfficialFirstName(String v) { this.authorizedOfficialFirstName = v; }
        public String getAuthorizedOfficialMiddleName() { return authorizedOfficialMiddleName; }
        public void setAuthorizedOfficialMiddleName(String v) { this.authorizedOfficialMiddleName = v; }
        public String getAuthorizedOfficialTitleorPosition() { return authorizedOfficialTitleorPosition; }
        public void setAuthorizedOfficialTitleorPosition(String v) { this.authorizedOfficialTitleorPosition = v; }
        public String getAuthorizedOfficialTelephoneNumber() { return authorizedOfficialTelephoneNumber; }
        public void setAuthorizedOfficialTelephoneNumber(String v) { this.authorizedOfficialTelephoneNumber = v; }
        public String getIsSoleProprietor() { return isSoleProprietor; }
        public void setIsSoleProprietor(String v) { this.isSoleProprietor = v; }
        public String getIsOrganizationSubpart() { return isOrganizationSubpart; }
        public void setIsOrganizationSubpart(String v) { this.isOrganizationSubpart = v; }
        public String getParentOrganizationLBN() { return parentOrganizationLBN; }
        public void setParentOrganizationLBN(String v) { this.parentOrganizationLBN = v; }
        public String getParentOrganizationTIN() { return parentOrganizationTIN; }
        public void setParentOrganizationTIN(String v) { this.parentOrganizationTIN = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
