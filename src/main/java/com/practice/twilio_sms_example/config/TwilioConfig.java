package com.practice.twilio_sms_example.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "twilio")
public class TwilioConfig {

    private String accountSid;
    private String authToken;
    private String trail_number;

    public TwilioConfig() {
    }

    public TwilioConfig(String accountSid, String authToken, String trail_number) {
        this.accountSid = accountSid;
        this.authToken = authToken;
        this.trail_number = trail_number;
    }

    public String getAccountSid() {
        return accountSid;
    }

    public void setAccountSid(String accountSid) {
        this.accountSid = accountSid;
    }

    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }

    public String getTrail_number() {
        return trail_number;
    }

    public void setTrail_number(String trail_number) {
        this.trail_number = trail_number;
    }

    @Override
    public String toString() {
        return "TwilioConfig{" +
                "accountSid='" + accountSid + '\'' +
                ", authToken='" + authToken + '\'' +
                ", trail_number='" + trail_number + '\'' +
                '}';
    }
}
