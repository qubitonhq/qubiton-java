package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Corporate hierarchy and parent-child structure DTOs. */
public final class Hierarchy {
    private Hierarchy() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CorporateHierarchyRequest {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("zipCode") private String zipCode;

        public String getCompanyName() { return companyName; }
        public CorporateHierarchyRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public CorporateHierarchyRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getCity() { return city; }
        public CorporateHierarchyRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public CorporateHierarchyRequest setState(String v) { this.state = v; return this; }
        public String getZipCode() { return zipCode; }
        public CorporateHierarchyRequest setZipCode(String v) { this.zipCode = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final CorporateHierarchyRequest r = new CorporateHierarchyRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder zipCode(String v) { r.zipCode = v; return this; }
            public CorporateHierarchyRequest build() { return r; }
        }
    }

    /**
     * Corporate hierarchy match record returned by {@code POST /api/corporatehierarchy/lookup}.
     * Server returns a JSON array of these records.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CorporateHierarchyResponse {
        @JsonProperty("dunsNumber") private String dunsNumber;
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("companyType") private String companyType;
        @JsonProperty("parentDunsNumber") private String parentDunsNumber;
        @JsonProperty("parentCompanyName") private String parentCompanyName;
        @JsonProperty("globalUltimateDunsNumber") private String globalUltimateDunsNumber;
        @JsonProperty("globalUltimateCompanyName") private String globalUltimateCompanyName;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getDunsNumber() { return dunsNumber; }
        public void setDunsNumber(String v) { this.dunsNumber = v; }
        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getCompanyType() { return companyType; }
        public void setCompanyType(String v) { this.companyType = v; }
        public String getParentDunsNumber() { return parentDunsNumber; }
        public void setParentDunsNumber(String v) { this.parentDunsNumber = v; }
        public String getParentCompanyName() { return parentCompanyName; }
        public void setParentCompanyName(String v) { this.parentCompanyName = v; }
        public String getGlobalUltimateDunsNumber() { return globalUltimateDunsNumber; }
        public void setGlobalUltimateDunsNumber(String v) { this.globalUltimateDunsNumber = v; }
        public String getGlobalUltimateCompanyName() { return globalUltimateCompanyName; }
        public void setGlobalUltimateCompanyName(String v) { this.globalUltimateCompanyName = v; }
        public String getAddressLine1() { return addressLine1; }
        public void setAddressLine1(String v) { this.addressLine1 = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String v) { this.postalCode = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HierarchyRequest {
        @JsonProperty("identifier") private String identifier;
        @JsonProperty("identifierType") private String identifierType;
        @JsonProperty("country") private String country;
        @JsonProperty("options") private String options;

        public String getIdentifier() { return identifier; }
        public HierarchyRequest setIdentifier(String v) { this.identifier = v; return this; }
        public String getIdentifierType() { return identifierType; }
        public HierarchyRequest setIdentifierType(String v) { this.identifierType = v; return this; }
        public String getCountry() { return country; }
        public HierarchyRequest setCountry(String v) { this.country = v; return this; }
        public String getOptions() { return options; }
        public HierarchyRequest setOptions(String v) { this.options = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final HierarchyRequest r = new HierarchyRequest();
            public Builder identifier(String v) { r.identifier = v; return this; }
            public Builder identifierType(String v) { r.identifierType = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder options(String v) { r.options = v; return this; }
            public HierarchyRequest build() { return r; }
        }
    }

    /**
     * A {@code Company} node in a hierarchy tree. Mirrors server-side {@code Company}
     * (in the {@code HierarchyLookup} namespace) — addresses/phones/emails/persons are
     * exposed as untyped maps to keep the SDK surface stable as the canonical company-list
     * sub-DTOs evolve.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HierarchyCompany {
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("companyNameDBA") private String companyNameDBA;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("identifiers") private Map<String, List<String>> identifiers;
        @JsonProperty("address") private List<Map<String, Object>> address;
        @JsonProperty("phones") private List<Map<String, Object>> phones;
        @JsonProperty("emails") private List<Map<String, Object>> emails;
        @JsonProperty("persons") private List<Map<String, Object>> persons;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("children") private List<HierarchyCompany> children;

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String v) { this.companyName = v; }
        public String getCompanyNameDBA() { return companyNameDBA; }
        public void setCompanyNameDBA(String v) { this.companyNameDBA = v; }
        public String getBusinessEntityType() { return businessEntityType; }
        public void setBusinessEntityType(String v) { this.businessEntityType = v; }
        public Map<String, List<String>> getIdentifiers() { return identifiers; }
        public void setIdentifiers(Map<String, List<String>> v) { this.identifiers = v; }
        public List<Map<String, Object>> getAddress() { return address; }
        public void setAddress(List<Map<String, Object>> v) { this.address = v; }
        public List<Map<String, Object>> getPhones() { return phones; }
        public void setPhones(List<Map<String, Object>> v) { this.phones = v; }
        public List<Map<String, Object>> getEmails() { return emails; }
        public void setEmails(List<Map<String, Object>> v) { this.emails = v; }
        public List<Map<String, Object>> getPersons() { return persons; }
        public void setPersons(List<Map<String, Object>> v) { this.persons = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public List<HierarchyCompany> getChildren() { return children; }
        public void setChildren(List<HierarchyCompany> v) { this.children = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof HierarchyCompany)) return false;
            HierarchyCompany h = (HierarchyCompany) o;
            return Objects.equals(companyName, h.companyName)
                    && Objects.equals(companyNameDBA, h.companyNameDBA)
                    && Objects.equals(businessEntityType, h.businessEntityType)
                    && Objects.equals(identifiers, h.identifiers)
                    && Objects.equals(country, h.country);
        }
        @Override public int hashCode() {
            return Objects.hash(companyName, companyNameDBA, businessEntityType, identifiers, country);
        }
        @Override public String toString() {
            return "HierarchyCompany{companyName='" + companyName
                    + "', businessEntityType='" + businessEntityType
                    + "', children=" + (children == null ? 0 : children.size()) + "}";
        }
    }

    /**
     * Response body for {@code POST /api/company/hierarchy/lookup}. Mirrors the canonical
     * {@code HierarchyLookupResponse} server DTO ({@code BaseValidationResponse} +
     * {@code Parent: Company}). Earlier versions of this SDK wrapped a fabricated
     * {@code parent / children / ancestors / descendants / metadata} envelope; replaced
     * with the real shape.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class HierarchyResponse {
        @JsonProperty("parent") private HierarchyCompany parent;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // Inherited from BaseLookupResponse
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        // Inherited from BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public HierarchyCompany getParent() { return parent; }
        public void setParent(HierarchyCompany v) { this.parent = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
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
