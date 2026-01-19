package com.example.lab_5.Exceptions;

import java.util.regex.Pattern;

public class Validator {

    private static final Pattern PATTERN =
            Pattern.compile("^[a-zA-ZąćęłńóśżźĄĆĘŁŃÓŚŻŹ]+$");

    public static void check(String value, String fieldName, int characters) throws OperationException {

        if (value == null || value.isBlank()) {
            throw new EmptyFieldException(fieldName + " nie może być puste");
        }

        if (value.length() > 255) {
            throw new CharacterLimitExceededException(fieldName + " może zawierać jedynie " + characters + " znaków");
        }

        if (!PATTERN.matcher(value).matches()) {
            throw new InvalidCharactersException(fieldName + " może składać się jedynie ze znaków alfabetycznych");
        }
    }
}
