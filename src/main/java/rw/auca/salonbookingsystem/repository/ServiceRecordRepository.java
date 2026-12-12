package rw.auca.salonbookingsystem.repository;

import rw.auca.salonbookingsystem.model.Booking;
import rw.auca.salonbookingsystem.model.ServiceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, UUID> {

    @Query("SELECT sr FROM ServiceRecord sr WHERE sr.booking.customer.phone = :phone ORDER BY sr.recordedDate DESC")
    List<ServiceRecord> findByCustomerPhone(@Param("phone") String phone);

    boolean existsByBooking(Booking booking);
}