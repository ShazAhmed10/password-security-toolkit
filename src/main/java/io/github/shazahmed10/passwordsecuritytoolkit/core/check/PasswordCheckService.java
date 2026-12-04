package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import org.springframework.stereotype.Service;

import java.util.EnumSet;
import java.util.Set;

@Service
public class PasswordCheckService {
    private final PasswordStrengthChecker passwordStrengthChecker;

    public PasswordCheckService(PasswordStrengthChecker passwordStrengthChecker){
        this.passwordStrengthChecker = passwordStrengthChecker;
    }

    public PasswordCheckResult checkPassword(char[] password){
        Set<FailureReason> failureReasons = EnumSet.noneOf(FailureReason.class);

        Set<FailureReason> strengthCheckFailureReasons = passwordStrengthChecker.checkStrength(password);
        failureReasons.addAll(strengthCheckFailureReasons);

        return PasswordCheckResult.builder()
                .failureReasons(failureReasons)
                .build();
    }
}
