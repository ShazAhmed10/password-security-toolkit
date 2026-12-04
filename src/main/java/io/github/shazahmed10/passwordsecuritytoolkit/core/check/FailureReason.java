package io.github.shazahmed10.passwordsecuritytoolkit.core.check;

import lombok.Getter;

@Getter
public enum FailureReason {
    TOO_SHORT("Password must be at least 12 characters."),
    MISSING_UPPERCASE("Password must have at least 1 uppercase alphabet."),
    MISSING_LOWERCASE("Password must have at least 1 lowercase alphabet."),
    MISSING_DIGIT("Password must have at least 1 numerical digit."),
    MISSING_SPECIAL_CHARACTER("Password must have at least 1 special character."),
    COMMON_PASSWORD("Password is a most commonly used password."),
    BREACHED("Password is breached on various platforms"),
    BREACH_CHECK_UNAVAILABLE("Password breach check is not available.");

    private final String message;

    FailureReason(String message){
        this.message = message;
    }
}
