package tn.iteam.authregister.model;
import jakarta.persistence.*;
import lombok.*;
import tn.iteam.authregister.enums.InvoiceStatus;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime invoiceDate;
    private Double totalAmount;
    @Enumerated(EnumType.STRING)
    private InvoiceStatus status = InvoiceStatus.UNPAYED;

    @ManyToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceLine> invoiceLines;


}