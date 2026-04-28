package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Common base for QubitOn API request DTOs that map to the canonical .NET
 * {@code BaseRequest} model. Fields here mirror those required by ASP.NET model
 * validation — most importantly {@code requestedByClient}, which the server
 * marks {@code [Required]}. The SDK auto-populates {@code requestedByClient}
 * from the User-Agent in {@code QubitOnClient.serializeBody()} when callers do
 * not set it explicitly.
 *
 * <p>Existing request classes can opt in by extending this type. For backwards
 * compatibility, request classes that do not extend it are still serialised as
 * before; the auto-injection only fires when the request type extends
 * {@code BaseRequest} and the field is null/empty.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class BaseRequest {
    @JsonProperty("requestedByClient") private String requestedByClient;
    @JsonProperty("requestedByApplication") private String requestedByApplication;
    @JsonProperty("requestedByApplicationUrl") private String requestedByApplicationUrl;
    @JsonProperty("requestedByIPAddress") private String requestedByIPAddress;

    public String getRequestedByClient() { return requestedByClient; }
    public void setRequestedByClient(String v) { this.requestedByClient = v; }
    public String getRequestedByApplication() { return requestedByApplication; }
    public void setRequestedByApplication(String v) { this.requestedByApplication = v; }
    public String getRequestedByApplicationUrl() { return requestedByApplicationUrl; }
    public void setRequestedByApplicationUrl(String v) { this.requestedByApplicationUrl = v; }
    public String getRequestedByIPAddress() { return requestedByIPAddress; }
    public void setRequestedByIPAddress(String v) { this.requestedByIPAddress = v; }
}
