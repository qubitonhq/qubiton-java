package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Tax validation request and response DTOs. */
public final class Tax {
    private Tax() {}

    /**
     * Address request used inside {@link TaxRequest#getAddressRequest()}. Mirrors the canonical
     * server-side {@code TaxAddressRequest}, which is an {@code AddressRequest} with
     * loosened {@code country} validation. Reuses {@link Address.AddressRequest} since the
     * field shape is identical.
     */
    public static final class TaxAddressRequest extends Address.AddressRequest {}

    /**
     * Request body for {@code POST /api/{countryIso2}tax/validate}.
     * Field names match the canonical {@code TaxRequest} DTO: {@code identityNumber},
     * {@code identityNumberType}, {@code entityName} (not {@code taxNumber}/{@code taxType}/
     * {@code companyName}).
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxRequest {
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("country") private String country;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("identityState") private String identityState;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("apiUserName") private String apiUserName;
        @JsonProperty("apiPassword") private String apiPassword;
        @JsonProperty("apiOrganization") private Integer apiOrganization;
        @JsonProperty("addressRequest") private TaxAddressRequest addressRequest;
        @JsonProperty("callbackUrl") private String callbackUrl;

        public String getIdentityNumber() { return identityNumber; }
        public TaxRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getIdentityNumberType() { return identityNumberType; }
        public TaxRequest setIdentityNumberType(String v) { this.identityNumberType = v; return this; }
        public String getCountry() { return country; }
        public TaxRequest setCountry(String v) { this.country = v; return this; }
        public String getEntityName() { return entityName; }
        public TaxRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getIdentityState() { return identityState; }
        public TaxRequest setIdentityState(String v) { this.identityState = v; return this; }
        public String getBusinessEntityType() { return businessEntityType; }
        public TaxRequest setBusinessEntityType(String v) { this.businessEntityType = v; return this; }
        public String getApiUserName() { return apiUserName; }
        public TaxRequest setApiUserName(String v) { this.apiUserName = v; return this; }
        public String getApiPassword() { return apiPassword; }
        public TaxRequest setApiPassword(String v) { this.apiPassword = v; return this; }
        public Integer getApiOrganization() { return apiOrganization; }
        public TaxRequest setApiOrganization(Integer v) { this.apiOrganization = v; return this; }
        public TaxAddressRequest getAddressRequest() { return addressRequest; }
        public TaxRequest setAddressRequest(TaxAddressRequest v) { this.addressRequest = v; return this; }
        public String getCallbackUrl() { return callbackUrl; }
        public TaxRequest setCallbackUrl(String v) { this.callbackUrl = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final TaxRequest r = new TaxRequest();
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder identityNumberType(String v) { r.identityNumberType = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder entityName(String v) { r.entityName = v; return this; }
            public Builder identityState(String v) { r.identityState = v; return this; }
            public Builder businessEntityType(String v) { r.businessEntityType = v; return this; }
            public Builder apiUserName(String v) { r.apiUserName = v; return this; }
            public Builder apiPassword(String v) { r.apiPassword = v; return this; }
            public Builder apiOrganization(Integer v) { r.apiOrganization = v; return this; }
            public Builder addressRequest(TaxAddressRequest v) { r.addressRequest = v; return this; }
            public Builder callbackUrl(String v) { r.callbackUrl = v; return this; }
            public TaxRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof TaxRequest)) return false;
            TaxRequest t = (TaxRequest) o;
            return Objects.equals(identityNumber, t.identityNumber)
                    && Objects.equals(identityNumberType, t.identityNumberType)
                    && Objects.equals(country, t.country)
                    && Objects.equals(entityName, t.entityName);
        }
        @Override public int hashCode() {
            return Objects.hash(identityNumber, identityNumberType, country, entityName);
        }
        @Override public String toString() {
            return "TaxRequest{country='" + country + "', identityNumberType='" + identityNumberType
                    + "', entityName='" + entityName + "'}";
        }
    }

    /**
     * Tax additional info inside {@link TaxResponse#getTaxAdditionalInfo()}. Mirrors the
     * canonical server-side {@code AdditionalInfo} DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxAdditionalInfo {
        @JsonProperty("confirmingTaxAuthority") private String confirmingTaxAuthority;
        @JsonProperty("entityNameMatchesTaxAuthorityRecord") private Boolean entityNameMatchesTaxAuthorityRecord;
        @JsonProperty("entityTypeMatchesTaxAuthorityRecord") private Boolean entityTypeMatchesTaxAuthorityRecord;
        @JsonProperty("entityNameFromTaxAuthorityRecord") private String entityNameFromTaxAuthorityRecord;

        public String getConfirmingTaxAuthority() { return confirmingTaxAuthority; }
        public void setConfirmingTaxAuthority(String v) { this.confirmingTaxAuthority = v; }
        public Boolean getEntityNameMatchesTaxAuthorityRecord() { return entityNameMatchesTaxAuthorityRecord; }
        public void setEntityNameMatchesTaxAuthorityRecord(Boolean v) { this.entityNameMatchesTaxAuthorityRecord = v; }
        public Boolean getEntityTypeMatchesTaxAuthorityRecord() { return entityTypeMatchesTaxAuthorityRecord; }
        public void setEntityTypeMatchesTaxAuthorityRecord(Boolean v) { this.entityTypeMatchesTaxAuthorityRecord = v; }
        public String getEntityNameFromTaxAuthorityRecord() { return entityNameFromTaxAuthorityRecord; }
        public void setEntityNameFromTaxAuthorityRecord(String v) { this.entityNameFromTaxAuthorityRecord = v; }
    }

    /**
     * Response body for {@code POST /api/{countryIso2}tax/validate}. Mirrors the canonical
     * server-side {@code TaxResponse} (extends {@code BaseTaxResponse}: extends
     * {@code BaseValidationResponse}: extends {@code BaseTrackingResponse}). Replaces a
     * fabricated earlier shape that used {@code taxValid}/{@code isEntityNameMatch} (those
     * fields don't exist on the server).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxResponse {
        // From BaseTaxResponse
        @JsonProperty("identityNumberValidationID") private Long identityNumberValidationID;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("requestedByIPAddress") private String requestedByIPAddress;
        @JsonProperty("taxAddress") private Address.AddressResponse taxAddress;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("smartvmBusinessEntityType") private String smartvmBusinessEntityType;
        @JsonProperty("taxAdditionalInfo") private TaxAdditionalInfo taxAdditionalInfo;
        @JsonProperty("subSection") private Integer subSection;
        @JsonProperty("subSectionCode") private String subSectionCode;
        @JsonProperty("subSectionDescription") private String subSectionDescription;
        // From BaseValidationResponse
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // From BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;
        // TaxResponse-specific fields
        @JsonProperty("fileNumber") private String fileNumber;
        @JsonProperty("dayOfRegistration") private String dayOfRegistration;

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
        public TaxAdditionalInfo getTaxAdditionalInfo() { return taxAdditionalInfo; }
        public void setTaxAdditionalInfo(TaxAdditionalInfo v) { this.taxAdditionalInfo = v; }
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
        public String getFileNumber() { return fileNumber; }
        public void setFileNumber(String v) { this.fileNumber = v; }
        public String getDayOfRegistration() { return dayOfRegistration; }
        public void setDayOfRegistration(String v) { this.dayOfRegistration = v; }

        @Override public String toString() {
            return "TaxResponse{entityName='" + entityName + "', identityNumber='" + identityNumber + "'}";
        }
    }

    /**
     * Request body for {@code POST /api/tax/format-validate}. Mirrors the canonical
     * server-side {@code TaxFormatValidationRequest} which uses {@code CountryIso2}
     * (camelCased to {@code countryIso2}). The legacy {@code country} field is not
     * present on the server DTO and has been removed.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxFormatRequest {
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("countryIso2") private String countryIso2;

        public String getIdentityNumber() { return identityNumber; }
        public TaxFormatRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getIdentityNumberType() { return identityNumberType; }
        public TaxFormatRequest setIdentityNumberType(String v) { this.identityNumberType = v; return this; }
        public String getCountryIso2() { return countryIso2; }
        public TaxFormatRequest setCountryIso2(String v) { this.countryIso2 = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final TaxFormatRequest r = new TaxFormatRequest();
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder identityNumberType(String v) { r.identityNumberType = v; return this; }
            public Builder countryIso2(String v) { r.countryIso2 = v; return this; }
            public TaxFormatRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/tax/format-validate}. Mirrors the canonical
     * {@code TaxFormatValidationResponse} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxFormatResponse {
        @JsonProperty("isValid") private Boolean isValid;
        /** Always {@code "format"} from this endpoint — set when only format-checked. */
        @JsonProperty("validationType") private String validationType;
        @JsonProperty("countryIso2") private String countryIso2;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("normalizedNumber") private String normalizedNumber;
        @JsonProperty("realValidationAvailable") private Boolean realValidationAvailable;
        @JsonProperty("realValidationEndpoint") private String realValidationEndpoint;
        @JsonProperty("errors") private List<String> errors;
        @JsonProperty("formatDescription") private String formatDescription;
        @JsonProperty("checksumVerified") private Boolean checksumVerified;
        @JsonProperty("note") private String note;

        public Boolean getIsValid() { return isValid; }
        public void setIsValid(Boolean v) { this.isValid = v; }
        public String getValidationType() { return validationType; }
        public void setValidationType(String v) { this.validationType = v; }
        public String getCountryIso2() { return countryIso2; }
        public void setCountryIso2(String v) { this.countryIso2 = v; }
        public String getIdentityNumberType() { return identityNumberType; }
        public void setIdentityNumberType(String v) { this.identityNumberType = v; }
        public String getNormalizedNumber() { return normalizedNumber; }
        public void setNormalizedNumber(String v) { this.normalizedNumber = v; }
        public Boolean getRealValidationAvailable() { return realValidationAvailable; }
        public void setRealValidationAvailable(Boolean v) { this.realValidationAvailable = v; }
        public String getRealValidationEndpoint() { return realValidationEndpoint; }
        public void setRealValidationEndpoint(String v) { this.realValidationEndpoint = v; }
        public List<String> getErrors() { return errors; }
        public void setErrors(List<String> v) { this.errors = v; }
        public String getFormatDescription() { return formatDescription; }
        public void setFormatDescription(String v) { this.formatDescription = v; }
        public Boolean getChecksumVerified() { return checksumVerified; }
        public void setChecksumVerified(Boolean v) { this.checksumVerified = v; }
        public String getNote() { return note; }
        public void setNote(String v) { this.note = v; }
    }

    /**
     * Element type for {@code GET /api/tax/format-validate/countries}. Mirrors the canonical
     * {@code SupportedTaxFormat} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxFormatCountry {
        @JsonProperty("countryIso2") private String countryIso2;
        @JsonProperty("countryName") private String countryName;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("formatDescription") private String formatDescription;
        @JsonProperty("hasChecksum") private Boolean hasChecksum;
        @JsonProperty("realValidationAvailable") private Boolean realValidationAvailable;
        @JsonProperty("exampleFormat") private String exampleFormat;

        public String getCountryIso2() { return countryIso2; }
        public void setCountryIso2(String v) { this.countryIso2 = v; }
        public String getCountryName() { return countryName; }
        public void setCountryName(String v) { this.countryName = v; }
        public String getIdentityNumberType() { return identityNumberType; }
        public void setIdentityNumberType(String v) { this.identityNumberType = v; }
        public String getFormatDescription() { return formatDescription; }
        public void setFormatDescription(String v) { this.formatDescription = v; }
        public Boolean getHasChecksum() { return hasChecksum; }
        public void setHasChecksum(Boolean v) { this.hasChecksum = v; }
        public Boolean getRealValidationAvailable() { return realValidationAvailable; }
        public void setRealValidationAvailable(Boolean v) { this.realValidationAvailable = v; }
        public String getExampleFormat() { return exampleFormat; }
        public void setExampleFormat(String v) { this.exampleFormat = v; }
    }

    /**
     * Legacy wrapper kept for binary compatibility — prefer {@code List&lt;TaxFormatCountry&gt;} which
     * is what the server actually returns.
     *
     * @deprecated use {@link TaxFormatCountry} (returned as a list).
     */
    @Deprecated
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class TaxFormatsResponse {
        @JsonProperty("countries") private List<Map<String, Object>> countries;

        public List<Map<String, Object>> getCountries() { return countries; }
        public void setCountries(List<Map<String, Object>> v) { this.countries = v; }
    }
}
