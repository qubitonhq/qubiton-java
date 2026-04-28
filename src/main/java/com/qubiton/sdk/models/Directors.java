package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Disqualified-directors check DTOs. */
public final class Directors {
    private Directors() {}

    /**
     * Request body for {@code POST /api/disqualifieddirectors/validate}.
     * Person fields (firstName/lastName) — not company fields.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DirectorsRequest {
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("country") private String country;
        @JsonProperty("middleName") private String middleName;

        public String getFirstName() { return firstName; }
        public DirectorsRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getLastName() { return lastName; }
        public DirectorsRequest setLastName(String v) { this.lastName = v; return this; }
        public String getCountry() { return country; }
        public DirectorsRequest setCountry(String v) { this.country = v; return this; }
        public String getMiddleName() { return middleName; }
        public DirectorsRequest setMiddleName(String v) { this.middleName = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final DirectorsRequest r = new DirectorsRequest();
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder middleName(String v) { r.middleName = v; return this; }
            public DirectorsRequest build() { return r; }
        }
    }

    /** Single disqualified-director association entry. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DisqualifiedAssociation {
        @JsonProperty("associatedCompanyNumber") private Integer associatedCompanyNumber;
        @JsonProperty("associatedCompanyName") private String associatedCompanyName;
        @JsonProperty("associatedCompanyNzbn") private Long associatedCompanyNzbn;
        @JsonProperty("associatedCompanyStatusCode") private String associatedCompanyStatusCode;

        public Integer getAssociatedCompanyNumber() { return associatedCompanyNumber; }
        public void setAssociatedCompanyNumber(Integer v) { this.associatedCompanyNumber = v; }
        public String getAssociatedCompanyName() { return associatedCompanyName; }
        public void setAssociatedCompanyName(String v) { this.associatedCompanyName = v; }
        public Long getAssociatedCompanyNzbn() { return associatedCompanyNzbn; }
        public void setAssociatedCompanyNzbn(Long v) { this.associatedCompanyNzbn = v; }
        public String getAssociatedCompanyStatusCode() { return associatedCompanyStatusCode; }
        public void setAssociatedCompanyStatusCode(String v) { this.associatedCompanyStatusCode = v; }
    }

    /** Wrapper for a list of {@link DisqualifiedAssociation}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DisqualifiedAssociations {
        @JsonProperty("associations") private List<DisqualifiedAssociation> associations;

        public List<DisqualifiedAssociation> getAssociations() { return associations; }
        public void setAssociations(List<DisqualifiedAssociation> v) { this.associations = v; }
    }

    /** A single disqualification criterion entry. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class Criterion {
        @JsonProperty("startDate") private String startDate;
        @JsonProperty("criteria") private String criteria;
        @JsonProperty("endDate") private String endDate;
        @JsonProperty("comments") private String comments;

        public String getStartDate() { return startDate; }
        public void setStartDate(String v) { this.startDate = v; }
        public String getCriteria() { return criteria; }
        public void setCriteria(String v) { this.criteria = v; }
        public String getEndDate() { return endDate; }
        public void setEndDate(String v) { this.endDate = v; }
        public String getComments() { return comments; }
        public void setComments(String v) { this.comments = v; }
    }

    /** Wrapper for the list of disqualification criteria. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DisqualificationCriteria {
        @JsonProperty("criteria") private List<Criterion> criteria;

        public List<Criterion> getCriteria() { return criteria; }
        public void setCriteria(List<Criterion> v) { this.criteria = v; }
    }

    /** Wrapper for the list of aliases. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DisqualifiedAliases {
        @JsonProperty("aliases") private List<String> aliases;

        public List<String> getAliases() { return aliases; }
        public void setAliases(List<String> v) { this.aliases = v; }
    }

    /**
     * A single disqualified-roles record entry. Mirrors the canonical server-side
     * {@code DisqualifiedRoles} type.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DisqualifiedRoles {
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("middleName") private String middleName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("disqualifiedDirectorId") private Integer disqualifiedDirectorId;
        @JsonProperty("addresses") private List<Address.AddressResponse> addresses;
        @JsonProperty("associations") private DisqualifiedAssociations associations;
        @JsonProperty("disqualificationCriteria") private DisqualificationCriteria disqualificationCriteria;
        @JsonProperty("aliases") private DisqualifiedAliases aliases;

        public String getFirstName() { return firstName; }
        public void setFirstName(String v) { this.firstName = v; }
        public String getMiddleName() { return middleName; }
        public void setMiddleName(String v) { this.middleName = v; }
        public String getLastName() { return lastName; }
        public void setLastName(String v) { this.lastName = v; }
        public Integer getDisqualifiedDirectorId() { return disqualifiedDirectorId; }
        public void setDisqualifiedDirectorId(Integer v) { this.disqualifiedDirectorId = v; }
        public List<Address.AddressResponse> getAddresses() { return addresses; }
        public void setAddresses(List<Address.AddressResponse> v) { this.addresses = v; }
        public DisqualifiedAssociations getAssociations() { return associations; }
        public void setAssociations(DisqualifiedAssociations v) { this.associations = v; }
        public DisqualificationCriteria getDisqualificationCriteria() { return disqualificationCriteria; }
        public void setDisqualificationCriteria(DisqualificationCriteria v) { this.disqualificationCriteria = v; }
        public DisqualifiedAliases getAliases() { return aliases; }
        public void setAliases(DisqualifiedAliases v) { this.aliases = v; }
    }

    /**
     * Response body for {@code POST /api/disqualifieddirectors/validate}. Mirrors the canonical
     * server-side {@code DisqualifiedDirectorResponse} (extends {@code BaseValidationResponse}).
     * Replaces a fabricated earlier shape with {@code hasDisqualified}/{@code directors}.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DirectorsResponse {
        @JsonProperty("totalResults") private Integer totalResults;
        @JsonProperty("roles") private List<DisqualifiedRoles> roles;
        // Inherited from BaseValidationResponse
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // Inherited from BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Integer getTotalResults() { return totalResults; }
        public void setTotalResults(Integer v) { this.totalResults = v; }
        public List<DisqualifiedRoles> getRoles() { return roles; }
        public void setRoles(List<DisqualifiedRoles> v) { this.roles = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
