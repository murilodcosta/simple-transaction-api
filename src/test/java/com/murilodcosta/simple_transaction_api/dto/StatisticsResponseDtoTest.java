package com.murilodcosta.simple_transaction_api.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.DoubleSummaryStatistics;

import org.junit.jupiter.api.Test;

class StatisticsResponseDtoTest {

    @Test
    void shouldMapSummaryStatisticsValues() {
        DoubleSummaryStatistics stats = new DoubleSummaryStatistics();
        stats.accept(10.0);
        stats.accept(20.0);

        StatisticsResponseDto dto = new StatisticsResponseDto(stats);

        assertEquals(30.0, dto.getSum(), 0.000_001);
        assertEquals(15.0, dto.getAvg(), 0.000_001);
        assertEquals(20.0, dto.getMax(), 0.000_001);
        assertEquals(10.0, dto.getMin(), 0.000_001);
        assertEquals(2L, dto.getCount());
    }
}

