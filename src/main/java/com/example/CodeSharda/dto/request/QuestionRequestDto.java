package com.example.CodeSharda.dto.request;

import com.example.CodeSharda.enums.QuestionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionRequestDto {
    private String questionText;
    private QuestionType questionType;
}
