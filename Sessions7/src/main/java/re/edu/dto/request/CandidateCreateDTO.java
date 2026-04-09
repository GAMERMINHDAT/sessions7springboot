package re.edu.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateCreateDTO {
    @NotBlank(message = "Full name không được để trống")
    @Size(min = 5, max = 50, message = "Full name phải từ 5 đến 50 ký tự")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotNull(message = "Age không được null")
    @Min(value = 18, message = "Ứng viên phải từ 18 tuổi trở lên")
    private int age;

    @NotNull(message = "Years of experience không được null")
    @Min(value = 0, message = "Kinh nghiệm phải >= 0")
    private int yearsOfExperience;

    @Pattern(
            regexp = "^(03|05|07|08|09)\\d{8}$",
            message = "Số điện thoại không hợp lệ!"
    )
    private String phone;
}
