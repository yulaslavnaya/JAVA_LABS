package ru.arkhipov.MyThirdTestApp.service;

import org.springframework.stereotype.Service;
import ru.arkhipov.MyThirdTestApp.model.Response;

@Service
public interface ModifyResponseService {
    Response modify(Response response);
}
