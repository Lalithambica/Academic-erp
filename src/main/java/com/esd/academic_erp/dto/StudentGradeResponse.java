
package com.esd.academic_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentGradeResponse {

    private Integer studentId;
    private String rollNumber;
    private String firstName;
    private String lastName;
    private String email;

    private Integer gradeId;
    private String letterGrade;
    private Double gradePoints;

    private String comments;
}
