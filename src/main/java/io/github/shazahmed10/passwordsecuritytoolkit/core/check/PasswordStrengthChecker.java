package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.Set;

@Component
public class PasswordStrengthChecker {
    private final int MINIMUM_LENGTH = 12;

    public void checkStrength(char[] password, EnumSet<FailureReason> failureReasons){
        if(password.length < MINIMUM_LENGTH){
            failureReasons.add(FailureReason.TOO_SHORT);
        }
    }
}
