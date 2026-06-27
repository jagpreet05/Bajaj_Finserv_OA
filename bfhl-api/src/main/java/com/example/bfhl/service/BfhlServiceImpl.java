package com.example.bfhl.service;

import com.example.bfhl.dto.BfhlRequestDto;
import com.example.bfhl.dto.BfhlResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${user.fullname}")
    private String fullName;

    @Value("${user.dob}")
    private String dob;

    @Value("${user.email}")
    private String email;

    @Value("${user.rollnumber}")
    private String rollNumber;

    @Override
    public BfhlResponseDto processData(BfhlRequestDto request) {
        List<String> data = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;

        for (String item : data) {
            if (isNumber(item)) {
                long num = Long.parseLong(item);
                sum += num;
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabet(item)) {
                alphabets.add(item.toUpperCase());
            } else {
                specialCharacters.add(item);
            }
        }

        // Build concat_string: collect all individual alphabetical characters
        // from the input in the order they appear, reverse them, then apply
        // alternating caps starting with uppercase.
        String concatString = buildConcatString(data);

        BfhlResponseDto response = new BfhlResponseDto();
        response.setSuccess(true);
        response.setUserId(fullName + "_" + dob);
        response.setEmail(email);
        response.setRollNumber(rollNumber);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcatString(concatString);

        return response;
    }

    /**
     * Collects all individual alphabetical characters from each item in the
     * input data (in order), reverses the collected list, then applies
     * alternating caps (starting with uppercase at index 0).
     *
     * Example: data = ["A", "ABCD", "DOE"]
     *   All chars in order: A, A, B, C, D, D, O, E
     *   Reversed:           E, O, D, D, C, B, A, A
     *   Alternating caps:   E, o, D, d, C, b, A, a
     *   Result:             "EoDdCbAa"
     */
    String buildConcatString(List<String> data) {
        // Collect all alphabetical characters from input items in order
        List<Character> allChars = new ArrayList<>();
        for (String item : data) {
            for (char c : item.toCharArray()) {
                if (Character.isLetter(c)) {
                    allChars.add(c);
                }
            }
        }

        // Reverse the list
        List<Character> reversed = new ArrayList<>();
        for (int i = allChars.size() - 1; i >= 0; i--) {
            reversed.add(allChars.get(i));
        }

        // Apply alternating caps: index 0 = uppercase, index 1 = lowercase, ...
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < reversed.size(); i++) {
            char c = reversed.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }

        return sb.toString();
    }

    private boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    private boolean isAlphabet(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }
}
