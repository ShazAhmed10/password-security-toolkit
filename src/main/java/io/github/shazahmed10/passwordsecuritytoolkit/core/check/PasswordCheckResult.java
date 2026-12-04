package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import lombok.*;

import java.util.EnumSet;

@Getter
@Setter
@Builder
public class PasswordCheckResult {
    private EnumSet<FailureReason> failureReasons;
    private int breachedCount;

    public boolean passed(){
        return failureReasons.isEmpty();
    }
}
