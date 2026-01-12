package jbell.user.dto;

import lombok.Data;

@Data // Lombok 사용 시
public class UserDTO {
    private String userId;
    private String name;
    private String birthDate;
    private String email;
    private String userGrade;
    private String residenceArea;
    private Integer status;
    private String codeItemId;
    private String codeGroupId;
}
