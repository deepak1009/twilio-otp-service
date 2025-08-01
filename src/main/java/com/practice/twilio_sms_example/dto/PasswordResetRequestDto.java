package com.practice.twilio_sms_example.dto;

public class PasswordResetRequestDto {

    private String mobileNo;
    private String userName;
    private String otp;

    public PasswordResetRequestDto() {
    }

    public PasswordResetRequestDto(String mobileNo, String userName, String otp) {
        this.mobileNo = mobileNo;
        this.userName = userName;
        this.otp = otp;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    @Override
    public String toString() {
        return "PasswordResetRequestDto{" +
                "mobileNo='" + mobileNo + '\'' +
                ", userName='" + userName + '\'' +
                ", otp='" + otp + '\'' +
                '}';
    }
}
