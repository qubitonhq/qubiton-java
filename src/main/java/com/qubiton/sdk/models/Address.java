package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Address validation request and response DTOs. */
public final class Address {
    private Address() {}

    /**
     * Request body for {@code POST /api/address/validate}. Mirrors the canonical
     * server-side {@code AddressRequest}. Non-final so that {@link Tax.TaxAddressRequest}
     * (server-side {@code TaxAddressRequest}) can extend it.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class AddressRequest {
        @JsonProperty("country") private String country;
        @JsonProperty("nameFull") private String nameFull;
        @JsonProperty("nameLast") private String nameLast;
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("addressLine3") private String addressLine3;
        @JsonProperty("addressLine4") private String addressLine4;
        @JsonProperty("addressLine5") private String addressLine5;
        @JsonProperty("addressLine6") private String addressLine6;
        @JsonProperty("addressLine7") private String addressLine7;
        @JsonProperty("addressLine8") private String addressLine8;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("emailAddress") private String emailAddress;
        @JsonProperty("phoneNumber") private String phoneNumber;
        @JsonProperty("referenceNumber") private String referenceNumber;
        @JsonProperty("addressType") private String addressType;
        @JsonProperty("outputInLatin") private Boolean outputInLatin;
        @JsonProperty("callbackUrl") private String callbackUrl;

        public AddressRequest() {}

        public String getCountry() { return country; }
        public AddressRequest setCountry(String v) { this.country = v; return this; }
        public String getNameFull() { return nameFull; }
        public AddressRequest setNameFull(String v) { this.nameFull = v; return this; }
        public String getNameLast() { return nameLast; }
        public AddressRequest setNameLast(String v) { this.nameLast = v; return this; }
        public String getCompanyName() { return companyName; }
        public AddressRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public AddressRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public AddressRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }
        public String getAddressLine3() { return addressLine3; }
        public AddressRequest setAddressLine3(String v) { this.addressLine3 = v; return this; }
        public String getAddressLine4() { return addressLine4; }
        public AddressRequest setAddressLine4(String v) { this.addressLine4 = v; return this; }
        public String getAddressLine5() { return addressLine5; }
        public AddressRequest setAddressLine5(String v) { this.addressLine5 = v; return this; }
        public String getAddressLine6() { return addressLine6; }
        public AddressRequest setAddressLine6(String v) { this.addressLine6 = v; return this; }
        public String getAddressLine7() { return addressLine7; }
        public AddressRequest setAddressLine7(String v) { this.addressLine7 = v; return this; }
        public String getAddressLine8() { return addressLine8; }
        public AddressRequest setAddressLine8(String v) { this.addressLine8 = v; return this; }
        public String getCity() { return city; }
        public AddressRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public AddressRequest setState(String v) { this.state = v; return this; }
        public String getPostalCode() { return postalCode; }
        public AddressRequest setPostalCode(String v) { this.postalCode = v; return this; }
        public String getEmailAddress() { return emailAddress; }
        public AddressRequest setEmailAddress(String v) { this.emailAddress = v; return this; }
        public String getPhoneNumber() { return phoneNumber; }
        public AddressRequest setPhoneNumber(String v) { this.phoneNumber = v; return this; }
        public String getReferenceNumber() { return referenceNumber; }
        public AddressRequest setReferenceNumber(String v) { this.referenceNumber = v; return this; }
        public String getAddressType() { return addressType; }
        public AddressRequest setAddressType(String v) { this.addressType = v; return this; }
        public Boolean getOutputInLatin() { return outputInLatin; }
        public AddressRequest setOutputInLatin(Boolean v) { this.outputInLatin = v; return this; }
        public String getCallbackUrl() { return callbackUrl; }
        public AddressRequest setCallbackUrl(String v) { this.callbackUrl = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final AddressRequest r = new AddressRequest();
            public Builder country(String v) { r.country = v; return this; }
            public Builder nameFull(String v) { r.nameFull = v; return this; }
            public Builder nameLast(String v) { r.nameLast = v; return this; }
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder addressLine2(String v) { r.addressLine2 = v; return this; }
            public Builder addressLine3(String v) { r.addressLine3 = v; return this; }
            public Builder addressLine4(String v) { r.addressLine4 = v; return this; }
            public Builder addressLine5(String v) { r.addressLine5 = v; return this; }
            public Builder addressLine6(String v) { r.addressLine6 = v; return this; }
            public Builder addressLine7(String v) { r.addressLine7 = v; return this; }
            public Builder addressLine8(String v) { r.addressLine8 = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder postalCode(String v) { r.postalCode = v; return this; }
            public Builder emailAddress(String v) { r.emailAddress = v; return this; }
            public Builder phoneNumber(String v) { r.phoneNumber = v; return this; }
            public Builder referenceNumber(String v) { r.referenceNumber = v; return this; }
            public Builder addressType(String v) { r.addressType = v; return this; }
            public Builder outputInLatin(Boolean v) { r.outputInLatin = v; return this; }
            public Builder callbackUrl(String v) { r.callbackUrl = v; return this; }
            public AddressRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AddressRequest)) return false;
            AddressRequest a = (AddressRequest) o;
            return Objects.equals(country, a.country)
                    && Objects.equals(addressLine1, a.addressLine1)
                    && Objects.equals(city, a.city)
                    && Objects.equals(state, a.state)
                    && Objects.equals(postalCode, a.postalCode)
                    && Objects.equals(companyName, a.companyName);
        }
        @Override public int hashCode() {
            return Objects.hash(country, addressLine1, city, state, postalCode, companyName);
        }
        @Override public String toString() {
            return "AddressRequest{country='" + country + "', addressLine1='" + addressLine1
                    + "', city='" + city + "', state='" + state + "', postalCode='" + postalCode + "'}";
        }
    }

    /** Response body for {@code POST /api/address/validate}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class AddressResponse {
        @JsonProperty("addressType") private String addressType;
        @JsonProperty("address1") private String address1;
        @JsonProperty("address2") private String address2;
        @JsonProperty("address3") private String address3;
        @JsonProperty("address4") private String address4;
        @JsonProperty("suiteNumber") private String suiteNumber;
        @JsonProperty("streetNumber") private String streetNumber;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("stateName") private String stateName;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("premiseType") private String premiseType;
        @JsonProperty("province") private String province;
        @JsonProperty("careOf") private String careOf;

        @JsonProperty("localAddress1") private String localAddress1;
        @JsonProperty("localAddress2") private String localAddress2;
        @JsonProperty("localAddress3") private String localAddress3;
        @JsonProperty("localAddress4") private String localAddress4;
        @JsonProperty("localCity") private String localCity;
        @JsonProperty("localState") private String localState;
        @JsonProperty("localPostalCode") private String localPostalCode;

        // Server camelCases POBoxNumber -> poBoxNumber (leading run is "POB", followed by
        // lowercase "o", so all-but-last lowercased: "poB" + "oxNumber" = "poBoxNumber").
        @JsonProperty("poBoxNumber") private String poBoxNumber;
        @JsonProperty("poBoxCity") private String poBoxCity;
        @JsonProperty("poBoxState") private String poBoxState;
        @JsonProperty("poBoxPostalCode") private String poBoxPostalCode;
        @JsonProperty("poBoxCountry") private String poBoxCountry;

        @JsonProperty("geoCode") private String geoCode;
        @JsonProperty("inCityLimit") private String inCityLimit;
        @JsonProperty("isResidential") private Boolean isResidential;

        @JsonProperty("requestCompanyName") private String requestCompanyName;
        @JsonProperty("requestAddressLine1") private String requestAddressLine1;
        @JsonProperty("requestCity") private String requestCity;
        @JsonProperty("requestState") private String requestState;
        @JsonProperty("requestPostalCode") private String requestPostalCode;

        @JsonProperty("preferredLanguage") private String preferredLanguage;
        @JsonProperty("additionalInfo") private Map<String, Object> additionalInfo;
        @JsonProperty("addressCodesInfo") private List<Map<String, Object>> addressCodesInfo;

        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getAddressType() { return addressType; }
        public void setAddressType(String v) { this.addressType = v; }
        public String getAddress1() { return address1; }
        public void setAddress1(String v) { this.address1 = v; }
        public String getAddress2() { return address2; }
        public void setAddress2(String v) { this.address2 = v; }
        public String getAddress3() { return address3; }
        public void setAddress3(String v) { this.address3 = v; }
        public String getAddress4() { return address4; }
        public void setAddress4(String v) { this.address4 = v; }
        public String getSuiteNumber() { return suiteNumber; }
        public void setSuiteNumber(String v) { this.suiteNumber = v; }
        public String getStreetNumber() { return streetNumber; }
        public void setStreetNumber(String v) { this.streetNumber = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getStateName() { return stateName; }
        public void setStateName(String v) { this.stateName = v; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String v) { this.postalCode = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public String getPremiseType() { return premiseType; }
        public void setPremiseType(String v) { this.premiseType = v; }
        public String getProvince() { return province; }
        public void setProvince(String v) { this.province = v; }
        public String getCareOf() { return careOf; }
        public void setCareOf(String v) { this.careOf = v; }
        public String getLocalAddress1() { return localAddress1; }
        public void setLocalAddress1(String v) { this.localAddress1 = v; }
        public String getLocalAddress2() { return localAddress2; }
        public void setLocalAddress2(String v) { this.localAddress2 = v; }
        public String getLocalAddress3() { return localAddress3; }
        public void setLocalAddress3(String v) { this.localAddress3 = v; }
        public String getLocalAddress4() { return localAddress4; }
        public void setLocalAddress4(String v) { this.localAddress4 = v; }
        public String getLocalCity() { return localCity; }
        public void setLocalCity(String v) { this.localCity = v; }
        public String getLocalState() { return localState; }
        public void setLocalState(String v) { this.localState = v; }
        public String getLocalPostalCode() { return localPostalCode; }
        public void setLocalPostalCode(String v) { this.localPostalCode = v; }
        public String getPoBoxNumber() { return poBoxNumber; }
        public void setPoBoxNumber(String v) { this.poBoxNumber = v; }
        public String getPoBoxCity() { return poBoxCity; }
        public void setPoBoxCity(String v) { this.poBoxCity = v; }
        public String getPoBoxState() { return poBoxState; }
        public void setPoBoxState(String v) { this.poBoxState = v; }
        public String getPoBoxPostalCode() { return poBoxPostalCode; }
        public void setPoBoxPostalCode(String v) { this.poBoxPostalCode = v; }
        public String getPoBoxCountry() { return poBoxCountry; }
        public void setPoBoxCountry(String v) { this.poBoxCountry = v; }
        public String getGeoCode() { return geoCode; }
        public void setGeoCode(String v) { this.geoCode = v; }
        public String getInCityLimit() { return inCityLimit; }
        public void setInCityLimit(String v) { this.inCityLimit = v; }
        public Boolean getIsResidential() { return isResidential; }
        public void setIsResidential(Boolean v) { this.isResidential = v; }
        public String getRequestCompanyName() { return requestCompanyName; }
        public void setRequestCompanyName(String v) { this.requestCompanyName = v; }
        public String getRequestAddressLine1() { return requestAddressLine1; }
        public void setRequestAddressLine1(String v) { this.requestAddressLine1 = v; }
        public String getRequestCity() { return requestCity; }
        public void setRequestCity(String v) { this.requestCity = v; }
        public String getRequestState() { return requestState; }
        public void setRequestState(String v) { this.requestState = v; }
        public String getRequestPostalCode() { return requestPostalCode; }
        public void setRequestPostalCode(String v) { this.requestPostalCode = v; }
        public String getPreferredLanguage() { return preferredLanguage; }
        public void setPreferredLanguage(String v) { this.preferredLanguage = v; }
        public Map<String, Object> getAdditionalInfo() { return additionalInfo; }
        public void setAdditionalInfo(Map<String, Object> v) { this.additionalInfo = v; }
        public List<Map<String, Object>> getAddressCodesInfo() { return addressCodesInfo; }
        public void setAddressCodesInfo(List<Map<String, Object>> v) { this.addressCodesInfo = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }

        @Override public String toString() {
            return "AddressResponse{address1='" + address1 + "', city='" + city
                    + "', state='" + state + "', postalCode='" + postalCode + "'}";
        }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AddressResponse)) return false;
            AddressResponse a = (AddressResponse) o;
            return Objects.equals(address1, a.address1)
                    && Objects.equals(city, a.city)
                    && Objects.equals(state, a.state)
                    && Objects.equals(postalCode, a.postalCode)
                    && Objects.equals(qubitOnUniqueId, a.qubitOnUniqueId);
        }
        @Override public int hashCode() {
            return Objects.hash(address1, city, state, postalCode, qubitOnUniqueId);
        }
    }
}
