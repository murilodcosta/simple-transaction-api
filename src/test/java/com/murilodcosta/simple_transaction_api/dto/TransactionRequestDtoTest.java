package com.murilodcosta.simple_transaction_api.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.OffsetDateTime;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class TransactionRequestDtoTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void tearDownValidator() {
        validatorFactory.close();
    }

    @Test
    void shouldExposeValuesFromGetters() {
        TransactionRequestDto dto = new TransactionRequestDto();
        OffsetDateTime now = OffsetDateTime.parse("2026-04-28T12:00:00Z");

        ReflectionTestUtils.setField(dto, "valor", 123.45d);
        ReflectionTestUtils.setField(dto, "dataHora", now);

        assertEquals(123.45d, dto.getValor(), 0.000_001);
        assertEquals(now, dto.getDataHora());
    }

    @Test
    void shouldFailWhenDataHoraIsNull() {
        TransactionRequestDto dto = new TransactionRequestDto();
        ReflectionTestUtils.setField(dto, "valor", 10.0d);
        ReflectionTestUtils.setField(dto, "dataHora", null);

        var violations = validator.validate(dto);

        assertEquals(1, violations.size());
        assertTrue(violations.stream().anyMatch(v -> "dataHora".equals(v.getPropertyPath().toString())));
    }

    @Test
    void shouldFailWhenValorIsNegative() {
        TransactionRequestDto dto = new TransactionRequestDto();
        ReflectionTestUtils.setField(dto, "valor", -1.0d);
        ReflectionTestUtils.setField(dto, "dataHora", OffsetDateTime.parse("2026-04-28T12:00:00Z"));

        var violations = validator.validate(dto);

        assertEquals(1, violations.size());
        assertTrue(violations.stream().anyMatch(v -> "valor".equals(v.getPropertyPath().toString())));
    }

    @Test
    void shouldPassWhenValuesAreValid() {
        TransactionRequestDto dto = new TransactionRequestDto();
        ReflectionTestUtils.setField(dto, "valor", 0.0d);
        ReflectionTestUtils.setField(dto, "dataHora", OffsetDateTime.parse("2026-04-28T12:00:00Z"));

        var violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
    }
}

