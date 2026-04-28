package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Continuous screening + bulk job DTOs.
 * Bulk endpoints: {@code /api/.../bulk/validate}, {@code /api/.../bulk/pickup},
 * and {@code /api/bulkstatus/check}.
 *
 * <p>Bulk submit endpoints accept a bare JSON array of records (not an envelope) and return
 * a {@link BulkSubmitResponse} ({@code CallbackResponse} on the server: {@code callBackID},
 * {@code recordsReceived}, {@code checkStatusUrl}).
 */
public final class Bulk {
    private Bulk() {}

    /**
     * Continuous screening request — kept as a generic placeholder. The endpoint
     * {@code /api/continuous-screening/screen} contract is not part of the canonical
     * Client.API DTOs; field names below are the SDK's best guess and may change.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ContinuousScreeningRequest {
        @JsonProperty("entityName") private String entityName;
        @JsonProperty("country") private String country;
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("callbackUrl") private String callbackUrl;

        public String getEntityName() { return entityName; }
        public ContinuousScreeningRequest setEntityName(String v) { this.entityName = v; return this; }
        public String getCountry() { return country; }
        public ContinuousScreeningRequest setCountry(String v) { this.country = v; return this; }
        public String getIdentityNumber() { return identityNumber; }
        public ContinuousScreeningRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getIdentityNumberType() { return identityNumberType; }
        public ContinuousScreeningRequest setIdentityNumberType(String v) { this.identityNumberType = v; return this; }
        public String getCallbackUrl() { return callbackUrl; }
        public ContinuousScreeningRequest setCallbackUrl(String v) { this.callbackUrl = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final ContinuousScreeningRequest r = new ContinuousScreeningRequest();
            public Builder entityName(String v) { r.entityName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder identityNumberType(String v) { r.identityNumberType = v; return this; }
            public Builder callbackUrl(String v) { r.callbackUrl = v; return this; }
            public ContinuousScreeningRequest build() { return r; }
        }
    }

    /**
     * Continuous screening response — generic placeholder; the canonical contract is not
     * surfaced as a typed DTO here and may change.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ContinuousScreeningResponse {
        @JsonProperty("monitoringId") private String monitoringId;
        @JsonProperty("status") private String status;
        @JsonProperty("enrolledAt") private String enrolledAt;
        @JsonProperty("nextScreeningAt") private String nextScreeningAt;
        @JsonProperty("matches") private List<Map<String, Object>> matches;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getMonitoringId() { return monitoringId; }
        public void setMonitoringId(String v) { this.monitoringId = v; }
        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
        public String getEnrolledAt() { return enrolledAt; }
        public void setEnrolledAt(String v) { this.enrolledAt = v; }
        public String getNextScreeningAt() { return nextScreeningAt; }
        public void setNextScreeningAt(String v) { this.nextScreeningAt = v; }
        public List<Map<String, Object>> getMatches() { return matches; }
        public void setMatches(List<Map<String, Object>> v) { this.matches = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }

    /**
     * Bulk status request body for {@code POST /api/bulkstatus/check}.
     * Mirrors the canonical {@code CallBackRequest} server DTO.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BulkStatusRequest {
        @JsonProperty("callBackID") private UUID callBackID;

        public UUID getCallBackID() { return callBackID; }
        public BulkStatusRequest setCallBackID(UUID v) { this.callBackID = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BulkStatusRequest r = new BulkStatusRequest();
            public Builder callBackID(UUID v) { r.callBackID = v; return this; }
            public Builder callBackID(String v) { r.callBackID = v == null ? null : UUID.fromString(v); return this; }
            public BulkStatusRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BulkStatusRequest)) return false;
            return Objects.equals(callBackID, ((BulkStatusRequest) o).callBackID);
        }
        @Override public int hashCode() { return Objects.hash(callBackID); }
        @Override public String toString() { return "BulkStatusRequest{callBackID=" + callBackID + "}"; }
    }

    /**
     * Bulk submit response body returned by every {@code POST /api/.../bulk/validate} endpoint.
     * Mirrors the canonical {@code CallbackResponse} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BulkSubmitResponse {
        @JsonProperty("callBackID")      private UUID callBackID;
        @JsonProperty("recordsReceived") private Integer recordsReceived;
        @JsonProperty("checkStatusUrl")  private String checkStatusUrl;

        public UUID getCallBackID() { return callBackID; }
        public void setCallBackID(UUID v) { this.callBackID = v; }
        public Integer getRecordsReceived() { return recordsReceived; }
        public void setRecordsReceived(Integer v) { this.recordsReceived = v; }
        public String getCheckStatusUrl() { return checkStatusUrl; }
        public void setCheckStatusUrl(String v) { this.checkStatusUrl = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BulkSubmitResponse)) return false;
            BulkSubmitResponse b = (BulkSubmitResponse) o;
            return Objects.equals(callBackID, b.callBackID)
                    && Objects.equals(recordsReceived, b.recordsReceived)
                    && Objects.equals(checkStatusUrl, b.checkStatusUrl);
        }
        @Override public int hashCode() { return Objects.hash(callBackID, recordsReceived, checkStatusUrl); }
        @Override public String toString() {
            return "BulkSubmitResponse{callBackID=" + callBackID
                    + ", recordsReceived=" + recordsReceived
                    + ", checkStatusUrl='" + checkStatusUrl + "'}";
        }
    }

    /**
     * Pickup request for {@code POST /api/.../bulk/pickup}.
     * Mirrors the canonical {@code CallBackRequest} server DTO.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BulkPickupRequest {
        @JsonProperty("callBackID") private UUID callBackID;

        public UUID getCallBackID() { return callBackID; }
        public BulkPickupRequest setCallBackID(UUID v) { this.callBackID = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BulkPickupRequest r = new BulkPickupRequest();
            public Builder callBackID(UUID v) { r.callBackID = v; return this; }
            public Builder callBackID(String v) { r.callBackID = v == null ? null : UUID.fromString(v); return this; }
            public BulkPickupRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BulkPickupRequest)) return false;
            return Objects.equals(callBackID, ((BulkPickupRequest) o).callBackID);
        }
        @Override public int hashCode() { return Objects.hash(callBackID); }
        @Override public String toString() { return "BulkPickupRequest{callBackID=" + callBackID + "}"; }
    }

    /**
     * Bulk status response. Mirrors the canonical {@code CheckStatusResponse} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BulkStatusResponse {
        @JsonProperty("callBackID")        private UUID callBackID;
        /**
         * Server returns this as a string (URL). Kept as {@link String} rather than
         * {@link java.net.URI} so callers can pass it back to the pickup endpoint
         * verbatim — the server may emit relative or query-suffixed forms that
         * {@code URI.create()} would reject.
         */
        @JsonProperty("pickUpUrl")         private String pickUpUrl;
        @JsonProperty("status")            private String status;
        @JsonProperty("statusDescription") private String statusDescription;
        @JsonProperty("totalRecords")      private Integer totalRecords;
        @JsonProperty("processedRecords")  private Integer processedRecords;

        public UUID getCallBackID() { return callBackID; }
        public void setCallBackID(UUID v) { this.callBackID = v; }
        public String getPickUpUrl() { return pickUpUrl; }
        public void setPickUpUrl(String v) { this.pickUpUrl = v; }
        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
        public String getStatusDescription() { return statusDescription; }
        public void setStatusDescription(String v) { this.statusDescription = v; }
        public Integer getTotalRecords() { return totalRecords; }
        public void setTotalRecords(Integer v) { this.totalRecords = v; }
        public Integer getProcessedRecords() { return processedRecords; }
        public void setProcessedRecords(Integer v) { this.processedRecords = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BulkStatusResponse)) return false;
            BulkStatusResponse b = (BulkStatusResponse) o;
            return Objects.equals(callBackID, b.callBackID)
                    && Objects.equals(pickUpUrl, b.pickUpUrl)
                    && Objects.equals(status, b.status)
                    && Objects.equals(statusDescription, b.statusDescription)
                    && Objects.equals(totalRecords, b.totalRecords)
                    && Objects.equals(processedRecords, b.processedRecords);
        }
        @Override public int hashCode() {
            return Objects.hash(callBackID, pickUpUrl, status, statusDescription, totalRecords, processedRecords);
        }
        @Override public String toString() {
            return "BulkStatusResponse{callBackID=" + callBackID + ", status='" + status
                    + "', totalRecords=" + totalRecords + ", processedRecords=" + processedRecords + "}";
        }
    }
}
