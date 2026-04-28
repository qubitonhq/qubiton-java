package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.io.IOException;
import java.util.List;

/** EPA criminal prosecution screening DTOs. */
public final class Epa {
    private Epa() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EPARequest {
        @JsonProperty("name") private String name;
        @JsonProperty("state") private String state;
        @JsonProperty("fiscalYear") private String fiscalYear;

        public String getName() { return name; }
        public EPARequest setName(String v) { this.name = v; return this; }
        public String getState() { return state; }
        public EPARequest setState(String v) { this.state = v; return this; }
        public String getFiscalYear() { return fiscalYear; }
        public EPARequest setFiscalYear(String v) { this.fiscalYear = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final EPARequest r = new EPARequest();
            public Builder name(String v) { r.name = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder fiscalYear(String v) { r.fiscalYear = v; return this; }
            public EPARequest build() { return r; }
        }
    }

    /**
     * Deserialiser tolerant of both JSON number and JSON string for Long fields. The server
     * uses {@code CustomLongToStringJsonConverter} on {@code prosecutionSummaryId} which
     * serialises the value as a string ({@code "123"}) — but older clients may still see a
     * raw number. Accept both.
     */
    public static final class LongFromStringOrNumber extends JsonDeserializer<Long> {
        @Override
        public Long deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            JsonToken t = p.currentToken();
            if (t == JsonToken.VALUE_NULL) return null;
            if (t == JsonToken.VALUE_NUMBER_INT) return p.getLongValue();
            if (t == JsonToken.VALUE_STRING) {
                String s = p.getText();
                if (s == null || s.isEmpty()) return null;
                try {
                    return Long.parseLong(s.trim());
                } catch (NumberFormatException nfe) {
                    return (Long) ctxt.handleWeirdStringValue(Long.class, s, "not a valid Long");
                }
            }
            return (Long) ctxt.handleUnexpectedToken(Long.class, p);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EPAResponse {
        @JsonProperty("prosecutionSummaryId")
        @JsonDeserialize(using = LongFromStringOrNumber.class)
        private Long prosecutionSummaryId;
        @JsonProperty("name") private String name;
        @JsonProperty("state") private String state;
        @JsonProperty("year") private String year;
        @JsonProperty("action") private String action;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Long getProsecutionSummaryId() { return prosecutionSummaryId; }
        public void setProsecutionSummaryId(Long v) { this.prosecutionSummaryId = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getYear() { return year; }
        public void setYear(String v) { this.year = v; }
        public String getAction() { return action; }
        public void setAction(String v) { this.action = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
