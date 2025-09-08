package com.example.CodeSharda.dto.request;

import com.example.CodeSharda.enums.TestType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestRequestDto {
    private String title;
    private TestType testType;        // Enum: MCQ, ESSAY, CODING
    private Integer durationMinutes;
    private Integer totalPoints;
    private LocalDate dueDate;
    private String instructions;
    private Set<Long> trainerIds;     // Multiple trainers can be attached
    private Long subjectId;           // Subject mapping

    private List<QuestionRequestDto> questions; // Essay questions
}
