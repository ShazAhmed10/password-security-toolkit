package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import org.springframework.stereotype.Service;

import java.util.EnumSet;

@Service
public class PasswordCheckService {
    private final PasswordStrengthChecker passwordStrengthChecker;

    public PasswordCheckService(PasswordStrengthChecker passwordStrengthChecker){
        this.passwordStrengthChecker = passwordStrengthChecker;
    }

    public PasswordCheckResult checkPassword(char[] password){
        EnumSet<FailureReason> failureReasons = EnumSet.noneOf(FailureReason.class);

        passwordStrengthChecker.checkStrength(password, failureReasons);

        return PasswordCheckResult.builder()
                .failureReasons(failureReasons)
                .build();
    }
}
