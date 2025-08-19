package com.project.ParadiseHotel.service.interfac;


import com.project.ParadiseHotel.dto.Response;
import com.project.ParadiseHotel.entity.Booking;

public interface IBookingService {

    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);

}
