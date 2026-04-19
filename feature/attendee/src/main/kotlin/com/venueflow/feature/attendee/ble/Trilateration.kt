package com.venueflow.feature.attendee.ble

import android.graphics.PointF
import kotlin.math.pow

data class BeaconReading(
    val x: Float,
    val y: Float,
    val rssi: Int,
    val txPower: Int = -59 // Default for many beacons at 1m
) {
    // distance = 10 ^ ((txPower - rssi) / (10 * n)) where n=2.0 (open space)
    val distance: Double
        get() = 10.0.pow((txPower - rssi) / (20.0))
}

/**
 * Trilateration implementation using Weighted Least Squares approximation.
 * Returns the estimated position (x, y) relative to the floor plan origin.
 */
object Trilateration {
    fun estimatePosition(beacons: List<BeaconReading>): PointF {
        if (beacons.size < 3) return PointF(0f, 0f) // Minimum 3 beacons for 2D trilateration

        var sumX = 0f
        var sumY = 0f
        var totalWeight = 0f

        // Simple weighted centroid for hackathon scope
        // More robust implementation would use non-linear least squares
        beacons.forEach { beacon ->
            val weight = (1.0 / beacon.distance).toFloat()
            sumX += beacon.x * weight
            sumY += beacon.y * weight
            totalWeight += weight
        }

        return PointF(sumX / totalWeight, sumY / totalWeight)
    }
}
