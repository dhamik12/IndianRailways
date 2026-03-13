package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.ConfirmTicketDetailsDtoProjection;
import com.example.demo.entity.TicketInfo;

@Repository
public interface ITicketBookingRepo extends JpaRepository<TicketInfo,Integer>
{
	
	boolean existsByPnrNumber(Integer pnrNumber);
	
	
	@Query(value="SELECT t.pnr_number AS pnrNumber, p.name AS name, p.adhaar_id AS adhaarId, p.age AS age, p.gender AS gender, p.berth_preference AS berthPreference ,t.date_of_journey AS dateOfJourney, t.boarding_station AS boardingStation, t.destination_station AS destinationStation,  pt.booking_date_time AS bookingDateTime, pt.booking_status AS bookingStatus,  pt.departure_date_time AS departureDateTime FROM ticket_info t INNER JOIN passenger_ticket pt ON t.id = pt.ticket_info_id INNER JOIN passenger p ON p.id = pt.passenger_id WHERE t.pnr_number = ?1", nativeQuery = true)
List<ConfirmTicketDetailsDtoProjection> searchPnrDetails(Integer pnrNumber);

//	@Query(value="select t.pnr_number,p.name,p.adhaar_id,p.age,p.gender,t.date_of_journey,t.boarding_station,\r\n"
//			+ "t.destination_station,pt.booking_date_time,pt.booking_status,pt.departure_date_time \r\n"
//			+ "FROM ticket_info t INNER JOIN passenger_ticket pt ON t.id=pt.ticket_info_id\r\n"
//			+ "Inner Join passenger p ON p.id=pt.passenger_id WHERE t.pnr_number=?1", nativeQuery=true)
//	List<ConfirmTicketDetailsDtoProjection> searchPnrDetails(Integer pnrNumber);


}
	