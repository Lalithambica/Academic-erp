
package com.esd.academic_erp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignGradeRequest {

    @NotNull(message = "Grade ID is required")
    private Integer gradeId;

    private String comments;
}
