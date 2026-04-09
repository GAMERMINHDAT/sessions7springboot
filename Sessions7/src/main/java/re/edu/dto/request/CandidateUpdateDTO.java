package re.edu.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CandidateUpdateDTO {

    @NotBlank(message = "Address không được để trống")
    private String address;

    @Size(min= 10, max = 200, message = "Bio tối đa từ 10 đến 200 ký tự")
    private String bio;
}
