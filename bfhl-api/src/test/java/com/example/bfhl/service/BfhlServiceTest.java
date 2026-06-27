package com.example.bfhl.service;

import com.example.bfhl.dto.BfhlRequestDto;
import com.example.bfhl.dto.BfhlResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BfhlServiceTest {

    @Autowired
    private BfhlService bfhlService;

    @Test
    void testExampleA() {
        // data: ["a", "1", "334", "4", "R", "$"]
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void testExampleB() {
        // data: ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
        BfhlRequestDto request = new BfhlRequestDto(
                Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("5"), response.getOddNumbers());
        assertEquals(Arrays.asList("2", "4", "92"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "Y", "B"), response.getAlphabets());
        assertEquals(Arrays.asList("&", "-", "*"), response.getSpecialCharacters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcatString());
    }

    @Test
    void testExampleC() {
        // data: ["A", "ABCD", "DOE"]
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("A", "ABCD", "DOE"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Collections.emptyList(), response.getOddNumbers());
        assertEquals(Collections.emptyList(), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertEquals(Collections.emptyList(), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    @Test
    void testEmptyData() {
        BfhlRequestDto request = new BfhlRequestDto(Collections.emptyList());
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Collections.emptyList(), response.getOddNumbers());
        assertEquals(Collections.emptyList(), response.getEvenNumbers());
        assertEquals(Collections.emptyList(), response.getAlphabets());
        assertEquals(Collections.emptyList(), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    void testOnlyNumbers() {
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("1", "2", "3", "10"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("1", "3"), response.getOddNumbers());
        assertEquals(Arrays.asList("2", "10"), response.getEvenNumbers());
        assertEquals(Collections.emptyList(), response.getAlphabets());
        assertEquals(Collections.emptyList(), response.getSpecialCharacters());
        assertEquals("16", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    void testOnlySpecialCharacters() {
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("@", "#", "!"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Collections.emptyList(), response.getOddNumbers());
        assertEquals(Collections.emptyList(), response.getEvenNumbers());
        assertEquals(Collections.emptyList(), response.getAlphabets());
        assertEquals(Arrays.asList("@", "#", "!"), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }
}
