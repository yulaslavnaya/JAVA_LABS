package ru.arkhipov.MyThirdTestApp.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.arkhipov.MyThirdTestApp.exception.ValidationFailedException;
import ru.arkhipov.MyThirdTestApp.model.*;
import ru.arkhipov.MyThirdTestApp.service.ValidationService;
import ru.arkhipov.MyThirdTestApp.util.DateTimeUtil;

import java.util.Date;

import static ru.arkhipov.MyThirdTestApp.util.TimeDifferenceUtil.calculateTimeDifference;

@Slf4j
@RestController
public class MyController {
    private final ValidationService validationService;

    @Autowired
    public MyController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request, BindingResult bindingResult) {

        log.info("Incoming request: {}", request);

        Response response = createInitialResponse(request);
        log.info("Initial response created: {}", response);

        try {
            validationService.isValid(bindingResult);
        } catch (ValidationFailedException e) {
            log.error("Validation failed. Error: {}", e.getMessage());
            updateResponseForError(response, ErrorCodes.VALIDATION_EXCEPTION, ErrorMessages.VALIDATION);

            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Unknown error occurred. Error: {}", e.getMessage());
            updateResponseForError(response, ErrorCodes.UNKNOWN_EXCEPTION, ErrorMessages.UNKNOWN);

            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        log.info("Request processed successfully. Final response: {}", response);
        log.info(calculateTimeDifference(response.getSystemTime()));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private Response createInitialResponse(Request request) {
        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
    }

    private void updateResponseForError(Response response, ErrorCodes errorCode, ErrorMessages errorMessage) {
        response.setCode(Codes.FAILED);
        response.setErrorCode(errorCode);
        response.setErrorMessage(errorMessage);
        log.info("Updated response: {}", response);
    }

}
