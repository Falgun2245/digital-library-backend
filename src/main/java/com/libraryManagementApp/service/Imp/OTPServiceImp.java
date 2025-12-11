package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.KeyDeleteException;
import com.libraryManagementApp.customException.RecoveryException;
import com.libraryManagementApp.service.OTPService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Service
public class OTPServiceImp implements OTPService {

    private JavaMailSender javaMailSender;
    private RedisTemplate<String,String> tempDB;

    private Long OTP_EXPIRE_TIME;
    private final String OTP_KEY = "otp:";
    private final String OTP_RATE_KEY = "otp:rate:";

    public OTPServiceImp(JavaMailSender javaMailSender, RedisTemplate<String,String> tempDB,
                         @Value("${EXPIRY_SECONDS_OF_OTP}") Long OTP_EXPIRE_TIME) {

        this.javaMailSender=javaMailSender;
        this.OTP_EXPIRE_TIME=OTP_EXPIRE_TIME;
        this.tempDB=tempDB;
    }

    public String GenerateEmailOtp() {

        SecureRandom secureRandom = new SecureRandom();
        String generateOtp= String.valueOf(10000 + secureRandom.nextInt(9999));
        return generateOtp;
    }

    @Retryable(value = MailSendException.class,include = MessagingException.class,
    maxAttempts = 2,backoff = @Backoff(delay = 2000))
    @Override
    public void sendOtp(String email) {

        String EMAIL_OTP = this.GenerateEmailOtp();
        String key = OTP_KEY+email;
        String rateKey = OTP_RATE_KEY+email;

        ValueOperations<String,String> redisOperations = tempDB.opsForValue();

        if(tempDB.hasKey(rateKey)) {

            throw new KeyDeleteException("wait for 1 minute");
        }
        else {

            redisOperations.set(rateKey,"1", Duration.ofSeconds(60));
        }
        redisOperations.set(key,EMAIL_OTP,OTP_EXPIRE_TIME, TimeUnit.SECONDS);

        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();

        simpleMailMessage.setSubject("Login for Library management Application");
        simpleMailMessage.setTo(email);
        simpleMailMessage.setReplyTo("kadiyafalgun6@gmail.com");
        simpleMailMessage.setText("your OTP is : " + EMAIL_OTP);
        simpleMailMessage.setSentDate(Date.from(Instant.now()));
        javaMailSender.send(new SimpleMailMessage());
    }

    @Recover
    public void recoverSendOtpService(){

        throw new RecoveryException("server is down so can't generate the OTP");
    }

    @Override
    public String otpVerification(String email, String enteredOtp) {

        String key = OTP_KEY+email;
        ValueOperations<String,String> redisOperations = tempDB.opsForValue();
        String generatedOtp = redisOperations.get(key);

        if(generatedOtp == null) {

            throw new KeyDeleteException("OTP is already verified");
        }
        else if((generatedOtp.equalsIgnoreCase(enteredOtp))) {

                tempDB.delete(key);
                return "OTP is verified";
        }
        else {
            return "invalid OTP";
        }
    }
}