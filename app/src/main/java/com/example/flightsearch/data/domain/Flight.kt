package com.example.flightsearch.data.domain

import com.example.flightsearch.data.local.entity.Airport

/**
 * Logical flight route. The bundled DB contains [airport] and [favorite] tables only;
 * flights are derived as departure → destination pairs (see Flight Search codelab).
 */
data class Flight(
    val departureAirport: Airport,
    val arrivalAirport: Airport,
) {
    val departureAirportId: Int get() = departureAirport.id
    val arrivalAirportId: Int get() = arrivalAirport.id
}