package rw.auca.salonbookingsystem.service;

import rw.auca.salonbookingsystem.model.Booking;
import rw.auca.salonbookingsystem.model.BookingStatus;
import rw.auca.salonbookingsystem.model.ServiceRecord;
import rw.auca.salonbookingsystem.repository.BookingRepository;
import rw.auca.salonbookingsystem.repository.ServiceRecordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;
    private final BookingRepository bookingRepository;

    public ServiceRecordService(
            ServiceRecordRepository serviceRecordRepository,
            BookingRepository bookingRepository) {
        this.serviceRecordRepository = serviceRecordRepository;
        this.bookingRepository = bookingRepository;
    }

    public String save(ServiceRecord serviceRecord, UUID bookingId) {

        Optional<Booking> optionalBooking = bookingRepository.findById(bookingId);

        if (optionalBooking.isEmpty()) {
            return "The booking with that id does not exist";
        }

        Booking booking = optionalBooking.get();

        if (booking.getStatus() != BookingStatus.SERVED) {
            return "Service records are only for SERVED bookings";
        }

        serviceRecord.setBooking(booking);
        serviceRecord.setRecordedDate(LocalDate.now());

        serviceRecordRepository.save(serviceRecord);

        return "Service record saved successfully";
    }

    public List<ServiceRecord> getByCustomerPhone(String phone) {
        return serviceRecordRepository.findByCustomerPhone(phone);
    }

    public String delete(UUID id) {

        if (!serviceRecordRepository.existsById(id)) {
            return "The service record with that id does not exist";
        }

        serviceRecordRepository.deleteById(id);

        return "Service record deleted successfully";
    }
}