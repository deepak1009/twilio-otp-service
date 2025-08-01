package com.practice.twilio_sms_example.service;

import com.practice.twilio_sms_example.config.TwilioConfig;
import com.practice.twilio_sms_example.dto.OtpStatus;
import com.practice.twilio_sms_example.dto.PasswordResetRequestDto;
import com.practice.twilio_sms_example.dto.PasswordResetResponseDto;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class TwilioOTPService {

    @Autowired
    private TwilioConfig twilioConfig;

    Map<String, String> otpMap = new HashMap<>();

    public Mono<PasswordResetResponseDto> sendOTPForPasswordReset(PasswordResetRequestDto passwordResetRequestDto){

        PasswordResetResponseDto passwordResetResponseDto = null;

        try {
            PhoneNumber to = new PhoneNumber(passwordResetRequestDto.getMobileNo());
            PhoneNumber from = new PhoneNumber(twilioConfig.getTrail_number());
            String otp = generateOTP();
            String otMessage = "Dear Customer, your OTP is ##" + otp + "##. Use this passcode to complete your transaction. Thank You";

            Message message = Message
                    .creator(to, from,
                            otMessage)
                    .create();
            otpMap.put(passwordResetRequestDto.getUserName(),otp);
            passwordResetResponseDto = new PasswordResetResponseDto(OtpStatus.DELIVERED, otMessage);
        }catch (Exception e){
            passwordResetResponseDto = new PasswordResetResponseDto(OtpStatus.FAILED,e.getMessage());
        }

        return Mono.just(passwordResetResponseDto);

    }

    public Mono<String> validateOTP(String userInputOtp, String userName){
        if(userInputOtp.equals(otpMap.get(userName))){
            return Mono.just("Valid OTP, please proceed with your transaction.");
        }
        else{
            return Mono.error(new IllegalArgumentException("Invalid OTP, please retry!"));
        }
    }

    //6 digit otp
    private String generateOTP(){
        return new DecimalFormat("000000")
                .format(new Random().nextInt(999999));
    }
}
