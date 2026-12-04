package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import lombok.Getter;

@Getter
public enum FailureReason {
    TOO_SHORT("Password must be at least " + PasswordPolicy.MINIMUM_LENGTH + " characters."),
    MISSING_UPPERCASE("Password must have at least 1 uppercase letter."),
    MISSING_LOWERCASE("Password must have at least 1 lowercase letter."),
    MISSING_DIGIT("Password must have at least 1 digit."),
    MISSING_SPECIAL_CHARACTER("Password must have at least 1 special character."),
    COMMON_PASSWORD("This is one of the most commonly used passwords."),
    BREACHED("This password has appeared in known data breaches."),
    BREACH_CHECK_UNAVAILABLE("Could not check breach databases (service unreachable). Treating as unsafe; try again later.");

    private final String message;

    FailureReason(String message){
        this.message = message;
    }
}
