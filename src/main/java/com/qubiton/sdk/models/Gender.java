package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Gender identification DTOs. */
public final class Gender {
    private Gender() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class GenderRequest {
        @JsonProperty("name") private String name;
        @JsonProperty("country") private String country;

        public String getName() { return name; }
        public GenderRequest setName(String v) { this.name = v; return this; }
        public String getCountry() { return country; }
        public GenderRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final GenderRequest r = new GenderRequest();
            public Builder name(String v) { r.name = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public GenderRequest build() { return r; }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class GenderResponse {
        @JsonProperty("gender") private String gender;
        @JsonProperty("probability") private Double probability;

        public String getGender() { return gender; }
        public void setGender(String v) { this.gender = v; }
        public Double getProbability() { return probability; }
        public void setProbability(Double v) { this.probability = v; }
    }
}
