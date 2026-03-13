package com.example.demo.service;




import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dto.BookingInfoRequest;
import com.example.demo.dto.ConfirmTicketDetailsDto;
import com.example.demo.dto.ConfirmTicketDetailsDtoProjection;
import com.example.demo.dto.PassengerInfoRequest;
import com.example.demo.entity.Passenger;
import com.example.demo.entity.PassengerTicket;
import com.example.demo.entity.TicketInfo;
import com.example.demo.repo.ITicketBookingRepo;
import com.example.demo.utility.PNRNumberGeneration;
import jakarta.transaction.Transactional;

@Service
public class TicketService implements ITicketService {
	
	@Autowired
	private ITicketBookingRepo ticketRepo;
	
	@Autowired
	private PNRNumberGeneration pnrNumberGeneration;

	@Override
	@Transactional
	public Integer bookTicket( BookingInfoRequest bookingInfo) {
		
		TicketInfo ticket=new TicketInfo();
		ticket.setDateOfJourney(bookingInfo.getDateOfJourney());
		ticket.setBoardingStation(bookingInfo.getBoardingStation());
		ticket.setDestinationStation(bookingInfo.getDestinationStation());
		ticket.setPnrNumber(pnrNumberGeneration.generatingPnrNumber());
		
		List<PassengerInfoRequest> passengerList= bookingInfo.getPassengerDetails();
		for(PassengerInfoRequest ele:passengerList) {
			Passenger passenger=new Passenger();
			passenger.setAdhaarId(ele.getAdhaarId());
			passenger.setAge(ele.getAge());
			passenger.setBerthPreference(ele.getBerthPreference());
			passenger.setGender(ele.getGender());
			passenger.setName(ele.getName());
			PassengerTicket passengerTicket=new PassengerTicket();
			passengerTicket.setTicket(ticket);
			passengerTicket.setPassenger(passenger);
			passengerTicket.setBookingDateTime(LocalDateTime.now());
			passengerTicket.setDepartureDateTime(LocalDateTime.parse("2026-02-15T09:45:34"));
			passengerTicket.setBookingStatus("CNF");
			
			passenger.getPassengerTicket2().add(passengerTicket);
			ticket.getPassengerTicket1().add(passengerTicket);
			
		}
		
		TicketInfo tik = ticketRepo.save(ticket);	
		return tik.getPnrNumber();

	}
	

	@Override
	public ConfirmTicketDetailsDto viewTicketDetailsByPnrNumber(Integer pnrNumber) {
		
		List<ConfirmTicketDetailsDtoProjection> projections = ticketRepo.searchPnrDetails(pnrNumber);
		List<PassengerInfoRequest> passengerList = projections.stream().map(p->new PassengerInfoRequest(p.getAdhaarId(),p.getName(),
				p.getAge(),p.getGender(),p.getBerthPreference()))
		.collect(Collectors.toList());
		
		ConfirmTicketDetailsDtoProjection confirmTicketDtoProjections = projections.get(0);
		ConfirmTicketDetailsDto confirmTicket = new ConfirmTicketDetailsDto();
		confirmTicket.setBoardingStation(confirmTicketDtoProjections.getBoardingStation());
		confirmTicket.setBookingDateTime(confirmTicketDtoProjections.getBookingDateTime());
		confirmTicket.setBookingStatus(confirmTicketDtoProjections.getBookingStatus());
		confirmTicket.setPnrNumber(pnrNumber);
		confirmTicket.setPassengerList(passengerList);
		confirmTicket.setDestinationStation(confirmTicketDtoProjections.getDestinationStation());
		confirmTicket.setDateOfJourney(confirmTicketDtoProjections.getDateOfJourney());
		confirmTicket.setDepartureDateTime(confirmTicketDtoProjections.getDepartureDateTime());
		System.out.println(confirmTicket); 
		return confirmTicket;
		
	}

	
	
}
