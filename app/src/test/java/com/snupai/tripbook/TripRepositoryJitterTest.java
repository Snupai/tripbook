package com.snupai.tripbook;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TripRepositoryJitterTest {
    @Test
    public void usesWorstAccuracyOfBothFixes() {
        assertEquals(35.0, TripRepository.jitterThreshold(12.0, 35.0), 0.0001);
        assertEquals(35.0, TripRepository.jitterThreshold(35.0, 12.0), 0.0001);
    }

    @Test
    public void fallsBackToMinimumSegmentWithoutAccuracy() {
        assertEquals(5.0, TripRepository.jitterThreshold(Double.NaN, Double.NaN), 0.0001);
        assertEquals(5.0, TripRepository.jitterThreshold(2.0, 3.0), 0.0001);
    }

    @Test
    public void capsThresholdSoPoorFixesStillRecordMovement() {
        assertEquals(60.0, TripRepository.jitterThreshold(110.0, 90.0), 0.0001);
    }
}
