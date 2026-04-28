package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

/** Sanctions / prohibited list screening DTOs. */
public final class Sanctions {
    private Sanctions() {}

    /** Identity type/number pair used in {@link SanctionsRequest#getIdentityId()}. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IdentityList {
        @JsonProperty("identityType") private String identityType;
        @JsonProperty("identityNumber") private String identityNumber;

        public IdentityList() {}
        public IdentityList(String identityType, String identityNumber) {
            this.identityType = identityType;
            this.identityNumber = identityNumber;
        }

        public String getIdentityType() { return identityType; }
        public IdentityList setIdentityType(String v) { this.identityType = v; return this; }
        public String getIdentityNumber() { return identityNumber; }
        public IdentityList setIdentityNumber(String v) { this.identityNumber = v; return this; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof IdentityList)) return false;
            IdentityList i = (IdentityList) o;
            return Objects.equals(identityType, i.identityType) && Objects.equals(identityNumber, i.identityNumber);
        }
        @Override public int hashCode() { return Objects.hash(identityType, identityNumber); }
        @Override public String toString() {
            return "IdentityList{identityType='" + identityType + "', identityNumber='[REDACTED]'}";
        }
    }

    /**
     * Request body for {@code POST /api/prohibited/lookup}.
     *
     * <p><strong>Mutually exclusive fields:</strong> a single request must screen either an
     * <em>entity</em> ({@code companyName}) <strong>or</strong> a <em>person</em>
     * ({@code firstName} / {@code lastName} / optional {@code middleName}) — never both.
     * Use {@link Builder#buildEntity()} / {@link Builder#buildPerson()} for compile-time checks.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("companyNameDBA") private List<String> companyNameDBA;
        @JsonProperty("country") private String country;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("addressLine3") private String addressLine3;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("addresses") private List<SanctionsRequestAddress> addresses;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("middleName") private String middleName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("identityNumber") private String identityNumber;
        /** Type of identity document (e.g. EIN, VAT, SSN, Passport) — request-level. */
        @JsonProperty("identityType") private String identityType;
        /**
         * Server-side type is {@code List<IdentityList>} — multiple {identityType, identityNumber}
         * pairs for a single screening request.
         */
        @JsonProperty("identityId") private List<IdentityList> identityId;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("threshold") private Double threshold;
        @JsonProperty("prohibitedLookupType") private String prohibitedLookupType;
        @JsonProperty("requestType") private String requestType;
        @JsonProperty("prohibitedListSearchList") private List<String> prohibitedListSearchList;
        // Server camelCases BlockedCountryUN_Number -> blockedCountryUN_Number
        // (leading run is just "B", followed by lowercase; so only "B" -> "b").
        @JsonProperty("blockedCountryUN_Number") private String blockedCountryUNNumber;

        public String getCompanyName() { return companyName; }
        public SanctionsRequest setCompanyName(String v) { this.companyName = v; return this; }
        public List<String> getCompanyNameDBA() { return companyNameDBA; }
        public SanctionsRequest setCompanyNameDBA(List<String> v) { this.companyNameDBA = v; return this; }
        public String getCountry() { return country; }
        public SanctionsRequest setCountry(String v) { this.country = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public SanctionsRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public SanctionsRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }
        public String getAddressLine3() { return addressLine3; }
        public SanctionsRequest setAddressLine3(String v) { this.addressLine3 = v; return this; }
        public String getCity() { return city; }
        public SanctionsRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public SanctionsRequest setState(String v) { this.state = v; return this; }
        public String getPostalCode() { return postalCode; }
        public SanctionsRequest setPostalCode(String v) { this.postalCode = v; return this; }
        public List<SanctionsRequestAddress> getAddresses() { return addresses; }
        public SanctionsRequest setAddresses(List<SanctionsRequestAddress> v) { this.addresses = v; return this; }
        public String getFirstName() { return firstName; }
        public SanctionsRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getMiddleName() { return middleName; }
        public SanctionsRequest setMiddleName(String v) { this.middleName = v; return this; }
        public String getLastName() { return lastName; }
        public SanctionsRequest setLastName(String v) { this.lastName = v; return this; }
        public String getIdentityNumber() { return identityNumber; }
        public SanctionsRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getIdentityType() { return identityType; }
        public SanctionsRequest setIdentityType(String v) { this.identityType = v; return this; }
        public List<IdentityList> getIdentityId() { return identityId; }
        public SanctionsRequest setIdentityId(List<IdentityList> v) { this.identityId = v; return this; }
        public String getBusinessEntityType() { return businessEntityType; }
        public SanctionsRequest setBusinessEntityType(String v) { this.businessEntityType = v; return this; }
        public Double getThreshold() { return threshold; }
        public SanctionsRequest setThreshold(Double v) { this.threshold = v; return this; }
        public String getProhibitedLookupType() { return prohibitedLookupType; }
        public SanctionsRequest setProhibitedLookupType(String v) { this.prohibitedLookupType = v; return this; }
        public String getRequestType() { return requestType; }
        public SanctionsRequest setRequestType(String v) { this.requestType = v; return this; }
        public List<String> getProhibitedListSearchList() { return prohibitedListSearchList; }
        public SanctionsRequest setProhibitedListSearchList(List<String> v) { this.prohibitedListSearchList = v; return this; }
        public String getBlockedCountryUNNumber() { return blockedCountryUNNumber; }
        public SanctionsRequest setBlockedCountryUNNumber(String v) { this.blockedCountryUNNumber = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final SanctionsRequest r = new SanctionsRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder companyNameDBA(List<String> v) { r.companyNameDBA = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder addressLine2(String v) { r.addressLine2 = v; return this; }
            public Builder addressLine3(String v) { r.addressLine3 = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder postalCode(String v) { r.postalCode = v; return this; }
            public Builder addresses(List<SanctionsRequestAddress> v) { r.addresses = v; return this; }
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder middleName(String v) { r.middleName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder identityType(String v) { r.identityType = v; return this; }
            public Builder identityId(List<IdentityList> v) { r.identityId = v; return this; }
            public Builder businessEntityType(String v) { r.businessEntityType = v; return this; }
            public Builder threshold(Double v) { r.threshold = v; return this; }
            public Builder prohibitedLookupType(String v) { r.prohibitedLookupType = v; return this; }
            public Builder requestType(String v) { r.requestType = v; return this; }
            public Builder prohibitedListSearchList(List<String> v) { r.prohibitedListSearchList = v; return this; }
            public Builder blockedCountryUNNumber(String v) { r.blockedCountryUNNumber = v; return this; }
            public SanctionsRequest build() { return r; }

            /** Builds an entity-screening request, throwing if any person field is set. */
            public SanctionsRequest buildEntity() {
                if (r.firstName != null || r.lastName != null || r.middleName != null) {
                    throw new IllegalStateException(
                            "SanctionsRequest.buildEntity(): firstName/lastName/middleName must be null");
                }
                return r;
            }

            /**
             * Builds a person-screening request, throwing if {@code companyName} is set, OR if
             * neither {@code firstName} nor {@code lastName} are set (server requires at least one).
             */
            public SanctionsRequest buildPerson() {
                if (r.companyName != null) {
                    throw new IllegalStateException(
                            "SanctionsRequest.buildPerson(): companyName must be null");
                }
                if ((r.firstName == null || r.firstName.isEmpty())
                        && (r.lastName == null || r.lastName.isEmpty())) {
                    throw new IllegalStateException(
                            "SanctionsRequest.buildPerson(): at least one of firstName / lastName is required");
                }
                return r;
            }
        }
    }

    /** A single address entry in a {@link SanctionsRequest#getAddresses()} list. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsRequestAddress {
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("addressLine3") private String addressLine3;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private String country;

        public String getAddressLine1() { return addressLine1; }
        public SanctionsRequestAddress setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public SanctionsRequestAddress setAddressLine2(String v) { this.addressLine2 = v; return this; }
        public String getAddressLine3() { return addressLine3; }
        public SanctionsRequestAddress setAddressLine3(String v) { this.addressLine3 = v; return this; }
        public String getCity() { return city; }
        public SanctionsRequestAddress setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public SanctionsRequestAddress setState(String v) { this.state = v; return this; }
        public String getPostalCode() { return postalCode; }
        public SanctionsRequestAddress setPostalCode(String v) { this.postalCode = v; return this; }
        public String getCountry() { return country; }
        public SanctionsRequestAddress setCountry(String v) { this.country = v; return this; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsEntityAlias {
        @JsonProperty("name") private String name;
        @JsonProperty("type") private String type;
        /** Server type is {@code decimal?} — exposed as Double here. */
        @JsonProperty("score") private Double score;

        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getType() { return type; }
        public void setType(String v) { this.type = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsEntityAddress {
        @JsonProperty("address1") private String address1;
        @JsonProperty("address2") private String address2;
        @JsonProperty("address3") private String address3;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("stateName") private String stateName;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private Common.Country country;
        /** Server type is {@code decimal?} — exposed as Double here. */
        @JsonProperty("score") private Double score;
        @JsonProperty("remark") private String remark;

        public String getAddress1() { return address1; }
        public void setAddress1(String v) { this.address1 = v; }
        public String getAddress2() { return address2; }
        public void setAddress2(String v) { this.address2 = v; }
        public String getAddress3() { return address3; }
        public void setAddress3(String v) { this.address3 = v; }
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
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getRemark() { return remark; }
        public void setRemark(String v) { this.remark = v; }
    }

    /** Identifier (ISIN, SWIFT BIC, CUSIP, LEI, Passport, Tax ID, etc.) on a {@link SanctionsEntity}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsIdentifier {
        @JsonProperty("identifier") private String identifier;
        @JsonProperty("scheme") private String scheme;
        @JsonProperty("notes") private String notes;

        public String getIdentifier() { return identifier; }
        public void setIdentifier(String v) { this.identifier = v; }
        public String getScheme() { return scheme; }
        public void setScheme(String v) { this.scheme = v; }
        public String getNotes() { return notes; }
        public void setNotes(String v) { this.notes = v; }
    }

    /** Relationship link on a {@link SanctionsEntity} (parent, subsidiary, shareholder, etc.). */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsRelationship {
        @JsonProperty("relatedEntityId") private String relatedEntityId;
        @JsonProperty("relatedEntityName") private String relatedEntityName;
        @JsonProperty("relationshipType") private String relationshipType;
        @JsonProperty("ownershipPercent") private String ownershipPercent;
        @JsonProperty("notes") private String notes;

        public String getRelatedEntityId() { return relatedEntityId; }
        public void setRelatedEntityId(String v) { this.relatedEntityId = v; }
        public String getRelatedEntityName() { return relatedEntityName; }
        public void setRelatedEntityName(String v) { this.relatedEntityName = v; }
        public String getRelationshipType() { return relationshipType; }
        public void setRelationshipType(String v) { this.relationshipType = v; }
        public String getOwnershipPercent() { return ownershipPercent; }
        public void setOwnershipPercent(String v) { this.ownershipPercent = v; }
        public String getNotes() { return notes; }
        public void setNotes(String v) { this.notes = v; }
    }

    /** Country association on a {@link SanctionsEntity} (citizenship, jurisdiction, etc.). */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsCountryInfo {
        @JsonProperty("countryType") private String countryType;
        @JsonProperty("countryISO2") private String countryISO2;
        @JsonProperty("countryName") private String countryName;
        @JsonProperty("isPrimary") private Boolean isPrimary;

        public String getCountryType() { return countryType; }
        public void setCountryType(String v) { this.countryType = v; }
        public String getCountryISO2() { return countryISO2; }
        public void setCountryISO2(String v) { this.countryISO2 = v; }
        public String getCountryName() { return countryName; }
        public void setCountryName(String v) { this.countryName = v; }
        public Boolean getIsPrimary() { return isPrimary; }
        public void setIsPrimary(Boolean v) { this.isPrimary = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsEntity {
        @JsonProperty("id") private String id;
        @JsonProperty("number") private String number;
        /** Server type is {@code decimal?} — exposed as Double here. */
        @JsonProperty("maxScore") private Double maxScore;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("middleName") private String middleName;
        @JsonProperty("otherName") private String otherName;
        @JsonProperty("wholeName") private String wholeName;
        @JsonProperty("hasAliasMatch") private Boolean hasAliasMatch;
        @JsonProperty("hasAddressMatch") private Boolean hasAddressMatch;
        /** Server type is {@code decimal?} — exposed as Double here. */
        @JsonProperty("score") private Double score;
        @JsonProperty("type") private String type;
        @JsonProperty("programs") private String programs;
        @JsonProperty("remarks") private String remarks;
        @JsonProperty("aliases") private List<SanctionsEntityAlias> aliases;
        @JsonProperty("addresses") private List<SanctionsEntityAddress> addresses;
        @JsonProperty("identifiers") private List<SanctionsIdentifier> identifiers;
        @JsonProperty("relationships") private List<SanctionsRelationship> relationships;
        @JsonProperty("countries") private List<SanctionsCountryInfo> countries;

        public String getId() { return id; }
        public void setId(String v) { this.id = v; }
        public String getNumber() { return number; }
        public void setNumber(String v) { this.number = v; }
        public Double getMaxScore() { return maxScore; }
        public void setMaxScore(Double v) { this.maxScore = v; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String v) { this.firstName = v; }
        public String getLastName() { return lastName; }
        public void setLastName(String v) { this.lastName = v; }
        public String getMiddleName() { return middleName; }
        public void setMiddleName(String v) { this.middleName = v; }
        public String getOtherName() { return otherName; }
        public void setOtherName(String v) { this.otherName = v; }
        public String getWholeName() { return wholeName; }
        public void setWholeName(String v) { this.wholeName = v; }
        public Boolean getHasAliasMatch() { return hasAliasMatch; }
        public void setHasAliasMatch(Boolean v) { this.hasAliasMatch = v; }
        public Boolean getHasAddressMatch() { return hasAddressMatch; }
        public void setHasAddressMatch(Boolean v) { this.hasAddressMatch = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getType() { return type; }
        public void setType(String v) { this.type = v; }
        public String getPrograms() { return programs; }
        public void setPrograms(String v) { this.programs = v; }
        public String getRemarks() { return remarks; }
        public void setRemarks(String v) { this.remarks = v; }
        public List<SanctionsEntityAlias> getAliases() { return aliases; }
        public void setAliases(List<SanctionsEntityAlias> v) { this.aliases = v; }
        public List<SanctionsEntityAddress> getAddresses() { return addresses; }
        public void setAddresses(List<SanctionsEntityAddress> v) { this.addresses = v; }
        public List<SanctionsIdentifier> getIdentifiers() { return identifiers; }
        public void setIdentifiers(List<SanctionsIdentifier> v) { this.identifiers = v; }
        public List<SanctionsRelationship> getRelationships() { return relationships; }
        public void setRelationships(List<SanctionsRelationship> v) { this.relationships = v; }
        public List<SanctionsCountryInfo> getCountries() { return countries; }
        public void setCountries(List<SanctionsCountryInfo> v) { this.countries = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsListDetail {
        @JsonProperty("code") private String code;
        @JsonProperty("name") private String name;
        @JsonProperty("description") private String description;
        @JsonProperty("totalMatches") private Integer totalMatches;
        @JsonProperty("entityMatches") private Integer entityMatches;
        @JsonProperty("blockedCountryMatches") private Integer blockedCountryMatches;
        @JsonProperty("dateAdded") private String dateAdded;
        @JsonProperty("entities") private List<SanctionsEntity> entities;

        public String getCode() { return code; }
        public void setCode(String v) { this.code = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
        public Integer getTotalMatches() { return totalMatches; }
        public void setTotalMatches(Integer v) { this.totalMatches = v; }
        public Integer getEntityMatches() { return entityMatches; }
        public void setEntityMatches(Integer v) { this.entityMatches = v; }
        public Integer getBlockedCountryMatches() { return blockedCountryMatches; }
        public void setBlockedCountryMatches(Integer v) { this.blockedCountryMatches = v; }
        public String getDateAdded() { return dateAdded; }
        public void setDateAdded(String v) { this.dateAdded = v; }
        public List<SanctionsEntity> getEntities() { return entities; }
        public void setEntities(List<SanctionsEntity> v) { this.entities = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsAdditionalInfo {
        @JsonProperty("resultCode") private String resultCode;
        @JsonProperty("lists") private List<SanctionsListDetail> lists;

        public String getResultCode() { return resultCode; }
        public void setResultCode(String v) { this.resultCode = v; }
        public List<SanctionsListDetail> getLists() { return lists; }
        public void setLists(List<SanctionsListDetail> v) { this.lists = v; }
    }

    /** Response body for {@code POST /api/prohibited/lookup}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SanctionsResponse {
        @JsonProperty("isMatch") private Boolean isMatch;
        @JsonProperty("description") private String description;
        @JsonProperty("additionalInfo") private SanctionsAdditionalInfo additionalInfo;
        @JsonProperty("sourceId") private Integer sourceId;
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Boolean getIsMatch() { return isMatch; }
        public void setIsMatch(Boolean v) { this.isMatch = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
        public SanctionsAdditionalInfo getAdditionalInfo() { return additionalInfo; }
        public void setAdditionalInfo(SanctionsAdditionalInfo v) { this.additionalInfo = v; }
        public Integer getSourceId() { return sourceId; }
        public void setSourceId(Integer v) { this.sourceId = v; }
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
