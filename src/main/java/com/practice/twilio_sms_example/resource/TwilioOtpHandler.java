package com.practice.twilio_sms_example.resource;

import com.practice.twilio_sms_example.dto.PasswordResetRequestDto;
import com.practice.twilio_sms_example.service.TwilioOTPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class TwilioOtpHandler {

    @Autowired
    private TwilioOTPService twilioOTPService;

    public Mono<ServerResponse> sendOTP(ServerRequest serverRequest){
        return serverRequest.bodyToMono(PasswordResetRequestDto.class)
                            .flatMap(dto->twilioOTPService.sendOTPForPasswordReset(dto))
                            .flatMap(dto->ServerResponse.status(HttpStatus.OK)
                                    .body(BodyInserters.fromValue(dto)));

    }

    public Mono<ServerResponse> validateOTP(ServerRequest serverRequest){
        return serverRequest.bodyToMono(PasswordResetRequestDto.class)
                .flatMap(dto->twilioOTPService.validateOTP(dto.getOtp(),dto.getUserName()))
                .flatMap(dto->ServerResponse.status(HttpStatus.OK)
                        .bodyValue(dto));
    }
}
