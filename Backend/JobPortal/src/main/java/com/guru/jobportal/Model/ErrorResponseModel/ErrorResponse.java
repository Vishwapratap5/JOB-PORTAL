package com.guru.jobportal.Model.ErrorResponseModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Data
public class ErrorResponse {
    LocalDateTime timestamp;
    String errMessage;
    String errorDetails;
    String errorCode;
}
