package ru.arkhipov.MySecondTestApp.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.arkhipov.MySecondTestApp.exception.UnsupportedCodeException;
import ru.arkhipov.MySecondTestApp.exception.ValidationFailedException;

import java.util.Objects;

@Service
public class RequestValidationService implements ValidationService {
    @Override
    public void isValid(String uid, BindingResult bindingResult) throws ValidationFailedException, UnsupportedCodeException{
        if(bindingResult.hasErrors()){
            throw new ValidationFailedException(bindingResult.getFieldError().toString());
        }

        if (Objects.equals(uid, "123")){
            throw new UnsupportedCodeException("UID 123 не поддерживается");
        }
    }
}
