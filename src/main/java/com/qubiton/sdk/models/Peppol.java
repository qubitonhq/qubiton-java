package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/** Peppol participant ID validation DTOs. */
public final class Peppol {
    private Peppol() {}

    /** Request body for {@code POST /api/peppol/validate}. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PeppolRequest {
        @JsonProperty("participantId") private String participantId;
        @JsonProperty("directoryLookup") private Boolean directoryLookup;

        public String getParticipantId() { return participantId; }
        public PeppolRequest setParticipantId(String v) { this.participantId = v; return this; }
        public Boolean getDirectoryLookup() { return directoryLookup; }
        public PeppolRequest setDirectoryLookup(Boolean v) { this.directoryLookup = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final PeppolRequest r = new PeppolRequest();
            public Builder participantId(String v) { r.participantId = v; return this; }
            public Builder directoryLookup(Boolean v) { r.directoryLookup = v; return this; }
            public PeppolRequest build() { return r; }
        }
    }

    /** Response body for {@code POST /api/peppol/validate}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PeppolResponse {
        @JsonProperty("isValid") private Boolean isValid;
        @JsonProperty("validationType") private String validationType;
        @JsonProperty("participantId") private String participantId;
        @JsonProperty("icdCode") private String icdCode;
        @JsonProperty("icdScheme") private String icdScheme;
        @JsonProperty("identifier") private String identifier;
        @JsonProperty("countryIso2") private String countryIso2;
        @JsonProperty("registeredInDirectory") private Boolean registeredInDirectory;
        @JsonProperty("participantName") private String participantName;
        @JsonProperty("documentTypes") private List<String> documentTypes;
        @JsonProperty("errors") private List<String> errors;

        public Boolean getIsValid() { return isValid; }
        public void setIsValid(Boolean v) { this.isValid = v; }
        public String getValidationType() { return validationType; }
        public void setValidationType(String v) { this.validationType = v; }
        public String getParticipantId() { return participantId; }
        public void setParticipantId(String v) { this.participantId = v; }
        public String getIcdCode() { return icdCode; }
        public void setIcdCode(String v) { this.icdCode = v; }
        public String getIcdScheme() { return icdScheme; }
        public void setIcdScheme(String v) { this.icdScheme = v; }
        public String getIdentifier() { return identifier; }
        public void setIdentifier(String v) { this.identifier = v; }
        public String getCountryIso2() { return countryIso2; }
        public void setCountryIso2(String v) { this.countryIso2 = v; }
        public Boolean getRegisteredInDirectory() { return registeredInDirectory; }
        public void setRegisteredInDirectory(Boolean v) { this.registeredInDirectory = v; }
        public String getParticipantName() { return participantName; }
        public void setParticipantName(String v) { this.participantName = v; }
        public List<String> getDocumentTypes() { return documentTypes; }
        public void setDocumentTypes(List<String> v) { this.documentTypes = v; }
        public List<String> getErrors() { return errors; }
        public void setErrors(List<String> v) { this.errors = v; }
    }

    /**
     * Element type for {@code GET /api/peppol/schemes}. Mirrors the canonical
     * {@code SupportedPeppolScheme} server DTO. The server returns a bare JSON array of these
     * scheme records, not an object wrapping a {@code schemes} list.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PeppolScheme {
        @JsonProperty("icdCode") private String icdCode;
        @JsonProperty("schemeName") private String schemeName;
        @JsonProperty("countryIso2") private String countryIso2;
        @JsonProperty("description") private String description;
        @JsonProperty("exampleId") private String exampleId;

        public String getIcdCode() { return icdCode; }
        public void setIcdCode(String v) { this.icdCode = v; }
        public String getSchemeName() { return schemeName; }
        public void setSchemeName(String v) { this.schemeName = v; }
        public String getCountryIso2() { return countryIso2; }
        public void setCountryIso2(String v) { this.countryIso2 = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
        public String getExampleId() { return exampleId; }
        public void setExampleId(String v) { this.exampleId = v; }
    }

    /**
     * Legacy wrapper kept for binary compatibility — prefer {@code List<PeppolScheme>} which
     * is what the server actually returns.
     *
     * @deprecated use {@link PeppolScheme} (returned as a list).
     */
    @Deprecated
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PeppolSchemesResponse {
        @JsonProperty("schemes") private List<Map<String, Object>> schemes;
        public List<Map<String, Object>> getSchemes() { return schemes; }
        public void setSchemes(List<Map<String, Object>> v) { this.schemes = v; }
    }
}
