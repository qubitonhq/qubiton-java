package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

/** Politically Exposed Person (PEP) screening DTOs. */
public final class Pep {
    private Pep() {}

    /** Request body for {@code POST /api/pep/lookup}. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPRequest {
        @JsonProperty("name") private String name;
        @JsonProperty("country") private String country;

        public String getName() { return name; }
        public PEPRequest setName(String v) { this.name = v; return this; }
        public String getCountry() { return country; }
        public PEPRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final PEPRequest r = new PEPRequest();
            public Builder name(String v) { r.name = v; return this; }
            public Builder country(String v) {
                // Server [MaxLength(510), MinLength(2)] — accepts ISO 3166-1 alpha-2,
                // alpha-3, or full country name.
                if (v != null && !v.isEmpty() && (v.length() < 2 || v.length() > 510)) {
                    throw new IllegalArgumentException(
                            "PEPRequest.country: must be 2-510 chars (ISO alpha-2/alpha-3 or full name), got length "
                                    + v.length());
                }
                r.country = v;
                return this;
            }
            public PEPRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof PEPRequest)) return false;
            PEPRequest p = (PEPRequest) o;
            return Objects.equals(name, p.name) && Objects.equals(country, p.country);
        }
        @Override public int hashCode() { return Objects.hash(name, country); }
        @Override public String toString() {
            return "PEPRequest{name='" + name + "', country='" + country + "'}";
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPIdentifier {
        @JsonProperty("identifier") private String identifier;
        @JsonProperty("scheme") private String scheme;
        public String getIdentifier() { return identifier; }
        public void setIdentifier(String v) { this.identifier = v; }
        public String getScheme() { return scheme; }
        public void setScheme(String v) { this.scheme = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof PEPIdentifier)) return false;
            PEPIdentifier p = (PEPIdentifier) o;
            return Objects.equals(identifier, p.identifier) && Objects.equals(scheme, p.scheme);
        }
        @Override public int hashCode() { return Objects.hash(identifier, scheme); }
        @Override public String toString() {
            return "PEPIdentifier{identifier='" + identifier + "', scheme='" + scheme + "'}";
        }
    }

    /**
     * Server emits the {@code URL} property from {@code PersonLink} / {@code OrganizationLink}.
     * Per .NET CamelCase policy, an all-uppercase {@code URL} is fully lowercased to {@code url}.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPLink {
        @JsonProperty("url") private String url;
        @JsonProperty("note") private String note;
        public String getUrl() { return url; }
        public void setUrl(String v) { this.url = v; }
        public String getNote() { return note; }
        public void setNote(String v) { this.note = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof PEPLink)) return false;
            PEPLink p = (PEPLink) o;
            return Objects.equals(url, p.url) && Objects.equals(note, p.note);
        }
        @Override public int hashCode() { return Objects.hash(url, note); }
        @Override public String toString() {
            return "PEPLink{url='" + url + "', note='" + note + "'}";
        }
    }

    /** Image link for a PEP person — server-side {@code PersonImage} has only a {@code URL}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPImage {
        @JsonProperty("url") private String url;
        public String getUrl() { return url; }
        public void setUrl(String v) { this.url = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPOtherName {
        @JsonProperty("name") private String name;
        @JsonProperty("language") private String language;
        @JsonProperty("note") private String note;
        @JsonProperty("source") private String source;
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getLanguage() { return language; }
        public void setLanguage(String v) { this.language = v; }
        public String getNote() { return note; }
        public void setNote(String v) { this.note = v; }
        public String getSource() { return source; }
        public void setSource(String v) { this.source = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPContactDetail {
        @JsonProperty("contactType") private String contactType;
        @JsonProperty("value") private String value;
        public String getContactType() { return contactType; }
        public void setContactType(String v) { this.contactType = v; }
        public String getValue() { return value; }
        public void setValue(String v) { this.value = v; }
    }

    /** PEP person record (mirrors server-side {@code PersonResponse}). */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPPerson {
        @JsonProperty("id") private String id;
        @JsonProperty("name") private String name;
        @JsonProperty("givenName") private String givenName;
        @JsonProperty("familyName") private String familyName;
        @JsonProperty("sortName") private String sortName;
        @JsonProperty("honorificPrefix") private String honorificPrefix;
        @JsonProperty("gender") private String gender;
        @JsonProperty("birthDate") private String birthDate;
        @JsonProperty("deathDate") private String deathDate;
        @JsonProperty("email") private String email;
        @JsonProperty("image") private String image;
        @JsonProperty("personImages") private List<PEPImage> personImages;
        @JsonProperty("contactDetails") private List<PEPContactDetail> contactDetails;
        @JsonProperty("personIdentifiers") private List<PEPIdentifier> personIdentifiers;
        @JsonProperty("personLinks") private List<PEPLink> personLinks;
        @JsonProperty("personOtherNames") private List<PEPOtherName> personOtherNames;

        public String getId() { return id; }
        public void setId(String v) { this.id = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getGivenName() { return givenName; }
        public void setGivenName(String v) { this.givenName = v; }
        public String getFamilyName() { return familyName; }
        public void setFamilyName(String v) { this.familyName = v; }
        public String getSortName() { return sortName; }
        public void setSortName(String v) { this.sortName = v; }
        public String getHonorificPrefix() { return honorificPrefix; }
        public void setHonorificPrefix(String v) { this.honorificPrefix = v; }
        public String getGender() { return gender; }
        public void setGender(String v) { this.gender = v; }
        public String getBirthDate() { return birthDate; }
        public void setBirthDate(String v) { this.birthDate = v; }
        public String getDeathDate() { return deathDate; }
        public void setDeathDate(String v) { this.deathDate = v; }
        public String getEmail() { return email; }
        public void setEmail(String v) { this.email = v; }
        public String getImage() { return image; }
        public void setImage(String v) { this.image = v; }
        public List<PEPImage> getPersonImages() { return personImages; }
        public void setPersonImages(List<PEPImage> v) { this.personImages = v; }
        public List<PEPContactDetail> getContactDetails() { return contactDetails; }
        public void setContactDetails(List<PEPContactDetail> v) { this.contactDetails = v; }
        public List<PEPIdentifier> getPersonIdentifiers() { return personIdentifiers; }
        public void setPersonIdentifiers(List<PEPIdentifier> v) { this.personIdentifiers = v; }
        public List<PEPLink> getPersonLinks() { return personLinks; }
        public void setPersonLinks(List<PEPLink> v) { this.personLinks = v; }
        public List<PEPOtherName> getPersonOtherNames() { return personOtherNames; }
        public void setPersonOtherNames(List<PEPOtherName> v) { this.personOtherNames = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPOrganization {
        @JsonProperty("id") private String id;
        @JsonProperty("name") private String name;
        @JsonProperty("classification") private String classification;
        @JsonProperty("organizationType") private String organizationType;
        @JsonProperty("seats") private Integer seats;
        @JsonProperty("image") private String image;
        @JsonProperty("organizationIdentifiers") private List<PEPIdentifier> organizationIdentifiers;
        @JsonProperty("organizationLinks") private List<PEPLink> organizationLinks;
        @JsonProperty("organizationOtherNames") private List<PEPOtherName> organizationOtherNames;

        public String getId() { return id; }
        public void setId(String v) { this.id = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getClassification() { return classification; }
        public void setClassification(String v) { this.classification = v; }
        public String getOrganizationType() { return organizationType; }
        public void setOrganizationType(String v) { this.organizationType = v; }
        public Integer getSeats() { return seats; }
        public void setSeats(Integer v) { this.seats = v; }
        public String getImage() { return image; }
        public void setImage(String v) { this.image = v; }
        public List<PEPIdentifier> getOrganizationIdentifiers() { return organizationIdentifiers; }
        public void setOrganizationIdentifiers(List<PEPIdentifier> v) { this.organizationIdentifiers = v; }
        public List<PEPLink> getOrganizationLinks() { return organizationLinks; }
        public void setOrganizationLinks(List<PEPLink> v) { this.organizationLinks = v; }
        public List<PEPOtherName> getOrganizationOtherNames() { return organizationOtherNames; }
        public void setOrganizationOtherNames(List<PEPOtherName> v) { this.organizationOtherNames = v; }
    }

    /** Source link inside a {@link MembersResponse}. Server-side {@code SourceResponse} has only {@code URL}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SourceResponse {
        @JsonProperty("url") private String url;
        public String getUrl() { return url; }
        public void setUrl(String v) { this.url = v; }
    }

    /**
     * PEP membership record. Renamed from {@code PEPMember} to {@code MembersResponse} to match the
     * canonical server-side type. {@code Sources} is {@code List<SourceResponse>} (URL-only),
     * not {@code List<PEPLink>} (which has both url and note).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class MembersResponse {
        @JsonProperty("personId") private String personId;
        @JsonProperty("organizationId") private String organizationId;
        @JsonProperty("areaId") private String areaId;
        @JsonProperty("role") private String role;
        @JsonProperty("startDate") private String startDate;
        @JsonProperty("endDate") private String endDate;
        @JsonProperty("legislativePeriodId") private String legislativePeriodId;
        @JsonProperty("onBehalfOfId") private String onBehalfOfId;
        @JsonProperty("sources") private List<SourceResponse> sources;

        public String getPersonId() { return personId; }
        public void setPersonId(String v) { this.personId = v; }
        public String getOrganizationId() { return organizationId; }
        public void setOrganizationId(String v) { this.organizationId = v; }
        public String getAreaId() { return areaId; }
        public void setAreaId(String v) { this.areaId = v; }
        public String getRole() { return role; }
        public void setRole(String v) { this.role = v; }
        public String getStartDate() { return startDate; }
        public void setStartDate(String v) { this.startDate = v; }
        public String getEndDate() { return endDate; }
        public void setEndDate(String v) { this.endDate = v; }
        public String getLegislativePeriodId() { return legislativePeriodId; }
        public void setLegislativePeriodId(String v) { this.legislativePeriodId = v; }
        public String getOnBehalfOfId() { return onBehalfOfId; }
        public void setOnBehalfOfId(String v) { this.onBehalfOfId = v; }
        public List<SourceResponse> getSources() { return sources; }
        public void setSources(List<SourceResponse> v) { this.sources = v; }
    }

    /** @deprecated renamed to {@link MembersResponse}. Retained as a type alias is not feasible in Java; use {@link MembersResponse}. */
    @Deprecated
    public static final class PEPMember extends MembersResponse {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPArea {
        @JsonProperty("id") private String id;
        @JsonProperty("name") private String name;
        @JsonProperty("areaType") private String areaType;
        @JsonProperty("areaIdentifiers") private List<PEPIdentifier> areaIdentifiers;
        @JsonProperty("areaOtherNames") private List<PEPOtherName> areaOtherNames;

        public String getId() { return id; }
        public void setId(String v) { this.id = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getAreaType() { return areaType; }
        public void setAreaType(String v) { this.areaType = v; }
        public List<PEPIdentifier> getAreaIdentifiers() { return areaIdentifiers; }
        public void setAreaIdentifiers(List<PEPIdentifier> v) { this.areaIdentifiers = v; }
        public List<PEPOtherName> getAreaOtherNames() { return areaOtherNames; }
        public void setAreaOtherNames(List<PEPOtherName> v) { this.areaOtherNames = v; }
    }

    /**
     * Relative or close associate of a PEP, returned in {@link PEPResponse#getRelativesAndAssociates()}.
     * Mirrors the canonical server-side {@code RcaPersonResponse}, which contains only the six
     * fields below.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class RcaPersonResponse {
        @JsonProperty("profileId") private String profileId;
        @JsonProperty("name") private String name;
        @JsonProperty("relationshipType") private String relationshipType;
        @JsonProperty("relationshipStatus") private String relationshipStatus;
        @JsonProperty("isPep") private Boolean isPep;
        @JsonProperty("isProhibited") private Boolean isProhibited;

        public String getProfileId() { return profileId; }
        public void setProfileId(String v) { this.profileId = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getRelationshipType() { return relationshipType; }
        public void setRelationshipType(String v) { this.relationshipType = v; }
        public String getRelationshipStatus() { return relationshipStatus; }
        public void setRelationshipStatus(String v) { this.relationshipStatus = v; }
        public Boolean getIsPep() { return isPep; }
        public void setIsPep(Boolean v) { this.isPep = v; }
        public Boolean getIsProhibited() { return isProhibited; }
        public void setIsProhibited(Boolean v) { this.isProhibited = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof RcaPersonResponse)) return false;
            RcaPersonResponse r = (RcaPersonResponse) o;
            return Objects.equals(profileId, r.profileId)
                    && Objects.equals(name, r.name)
                    && Objects.equals(relationshipType, r.relationshipType)
                    && Objects.equals(relationshipStatus, r.relationshipStatus)
                    && Objects.equals(isPep, r.isPep)
                    && Objects.equals(isProhibited, r.isProhibited);
        }
        @Override public int hashCode() {
            return Objects.hash(profileId, name, relationshipType, relationshipStatus, isPep, isProhibited);
        }
        @Override public String toString() {
            return "RcaPersonResponse{profileId='" + profileId + "', name='" + name + "', isPep=" + isPep + "}";
        }
    }

    /** Response body for {@code POST /api/pep/lookup}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PEPResponse {
        @JsonProperty("persons") private List<PEPPerson> persons;
        @JsonProperty("organizations") private List<PEPOrganization> organizations;
        @JsonProperty("members") private List<MembersResponse> members;
        @JsonProperty("areas") private List<PEPArea> areas;
        /** Relatives and close associates (RCA) embedded in PEP response (Dow Jones integration). */
        @JsonProperty("relativesAndAssociates") private List<RcaPersonResponse> relativesAndAssociates;
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public List<PEPPerson> getPersons() { return persons; }
        public void setPersons(List<PEPPerson> v) { this.persons = v; }
        public List<PEPOrganization> getOrganizations() { return organizations; }
        public void setOrganizations(List<PEPOrganization> v) { this.organizations = v; }
        public List<MembersResponse> getMembers() { return members; }
        public void setMembers(List<MembersResponse> v) { this.members = v; }
        public List<PEPArea> getAreas() { return areas; }
        public void setAreas(List<PEPArea> v) { this.areas = v; }
        public List<RcaPersonResponse> getRelativesAndAssociates() { return relativesAndAssociates; }
        public void setRelativesAndAssociates(List<RcaPersonResponse> v) { this.relativesAndAssociates = v; }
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
