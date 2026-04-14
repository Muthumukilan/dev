package com.example.demoEmail.Request;

public class ResetRequest {
    String username;
    String urlForReset;

    public ResetRequest() {
    }

    public ResetRequest(String username,String urlForReset) {
        this.username = username;
        this.urlForReset=urlForReset;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUrlForReset() {
        return urlForReset;
    }

    public void setUrlForReset(String urlForReset) {
        this.urlForReset = urlForReset;
    }
}
