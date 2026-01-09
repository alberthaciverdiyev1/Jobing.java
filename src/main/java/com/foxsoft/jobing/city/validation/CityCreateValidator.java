package com.foxsoft.jobing.city.validation;

import com.foxsoft.jobing.city.dto.CityRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class CityCreateValidator {

    public void validate(CityRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("City request cannot be null");
        }

        if (!StringUtils.hasText(request.getNameAz())) {
            throw new IllegalArgumentException("Az name cannot be blank for create");
        }
        if (!StringUtils.hasText(request.getNameEn())) {
            throw new IllegalArgumentException("English name cannot be blank for create");
        }
        if (!StringUtils.hasText(request.getNameTr())) {
            throw new IllegalArgumentException("Turkish name cannot be blank for create");
        }
        if (!StringUtils.hasText(request.getNameRu())) {
            throw new IllegalArgumentException("Russian name cannot be blank for create");
        }
    }
}
