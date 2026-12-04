package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import lombok.*;

import java.util.EnumSet;
import java.util.Set;

@Getter
@Builder
public class PasswordCheckResult {
    @Builder.Default
    private final Set<FailureReason> failureReasons = EnumSet.noneOf(FailureReason.class);
    private final int breachedCount;

    public boolean passed(){
        return failureReasons.isEmpty();
    }
}
