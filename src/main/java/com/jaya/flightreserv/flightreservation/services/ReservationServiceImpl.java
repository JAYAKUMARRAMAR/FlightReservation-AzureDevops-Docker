package com.jaya.flightreserv.flightreservation.services;

import org.springframework.stereotype.Service;

import com.jaya.flightreserv.flightreservation.dtos.ReservationRequest;
import com.jaya.flightreserv.flightreservation.entities.Flight;
import com.jaya.flightreserv.flightreservation.entities.Passenger;
import com.jaya.flightreserv.flightreservation.entities.Reservation;
import com.jaya.flightreserv.flightreservation.repos.FlightRepository;
import com.jaya.flightreserv.flightreservation.repos.PassengerRepository;
import com.jaya.flightreserv.flightreservation.repos.ReservationRepository;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final FlightRepository flightRepository;
    private final PassengerRepository passengerRepository;
    private final ReservationRepository reservationRepository;

    public ReservationServiceImpl(FlightRepository flightRepository, 
        PassengerRepository passengerRepository,
        ReservationRepository reservationRepository)
    {
        this.flightRepository = flightRepository;
        this.passengerRepository = passengerRepository;
        this.reservationRepository = reservationRepository;
    }


        @Override
        public Reservation bookFlight(ReservationRequest request) {
            
            Flight flight = flightRepository.findById(request.getFlightId()).get();
            
            Passenger passenger = new Passenger();
            passenger.setFirstName(request.getFirstName());
            passenger.setLastName(request.getLastName());
            passenger.setEmail(request.getEmail());
            passenger.setPhone(request.getPhone());
            Passenger savedPassenger = passengerRepository.save(passenger);

            Reservation reservation = new Reservation();
            reservation.setFlight(flight);
            reservation.setPassenger(savedPassenger);
            Reservation savedReservation = reservationRepository.save(reservation);
            
            return savedReservation;
        }
    
}
