package tn.iteam.authregister.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InterventionDto {
    private Long id;
    private String description;
    private LocalDate startday;
    private LocalTime startTime;
    private String address;
    private Long salarieId;        // Only the ID of the Salarie
    private String salarieName;
}
