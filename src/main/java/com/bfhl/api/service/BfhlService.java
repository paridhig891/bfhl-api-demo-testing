package com.bfhl.api.service;

import com.bfhl.api.model.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlService {

    // ── User constants ──────────────────────────────────────────────────────
    private static final String USER_ID     = "XYZ_XYZ_14122006";
    private static final String EMAIL       = "XYZ@gmail.com";
    private static final String ROLL_NUMBER = "0827CS2311873";

    /**
     * Processes the incoming data array:
     *  - Separates numeric strings from alphabetic strings
     *  - Ignores tokens that are neither (e.g. mixed strings like "12AB")
     */
    public BfhlResponse process(List<String> data) {
        List<String> numbers   = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();

        if (data != null) {
            for (String token : data) {
                if (token == null || token.isEmpty()) continue;

                if (isNumeric(token)) {
                    numbers.add(token);
                } else if (isAlphabetic(token)) {
                    alphabets.add(token);
                }
                // Tokens that are neither (e.g. "12AB") are ignored per spec
            }
        }

        return new BfhlResponse(true, USER_ID, EMAIL, ROLL_NUMBER, numbers, alphabets);
    }

    // ── Helpers ─────────────────────────────────────────────────────────────

    /**
     * Returns true if every character in s is a digit (handles integers only).
     * Strings like "3.14" or "-5" are treated as non-numeric to keep
     * classification simple and consistent with the problem examples.
     */
    private boolean isNumeric(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /**
     * Returns true if every character in s is an ASCII letter (a-z / A-Z).
     * Multi-character strings like "ABCD" or "DOE" are treated as alphabetic,
     * matching the behaviour shown in Example C.
     */
    private boolean isAlphabetic(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }
}
