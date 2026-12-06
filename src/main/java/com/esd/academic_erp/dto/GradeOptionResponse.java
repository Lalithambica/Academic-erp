
package com.esd.academic_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeOptionResponse {

    private Integer gradeId;
    private String letterGrade;
    private Double gradePoints;
    private String comment;
}
