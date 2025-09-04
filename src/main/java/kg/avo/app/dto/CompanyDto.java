package kg.avo.app.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CompanyDto {
    private Long id;
    private String name;
    private String phone;
    private String address;
    private String category;
    private String workHours;
}
