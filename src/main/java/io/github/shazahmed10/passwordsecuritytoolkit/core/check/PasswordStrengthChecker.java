package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.Set;

@Component
public class PasswordStrengthChecker {

    public Set<FailureReason> checkStrength(char[] password){
        Set<FailureReason> failureReasons = EnumSet.noneOf(FailureReason.class);

        if(password.length < PasswordPolicy.MINIMUM_LENGTH){
            failureReasons.add(FailureReason.TOO_SHORT);
        }

        return failureReasons;
    }
}
