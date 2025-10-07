package tn.iteam.authregister.dto;


import lombok.Data;
import tn.iteam.authregister.enums.ReservationStatus;

import java.time.LocalDate;
import java.util.List;


@Data
public class ReservationDTO {
    private Long id;
    private Long clientId;
    private List<Long> taskIds;
    private List<TaskDto> tasks;
    private String address;
    private String note;
    private LocalDate startday;
    private String startTime;
    private SalarieDTO salarie;
    private double totalPrice;
    private ReservationStatus status = ReservationStatus.PENDING;
    private Long serviceId;
    private String serviceName; // for display
    private String consultantFullName;
}
