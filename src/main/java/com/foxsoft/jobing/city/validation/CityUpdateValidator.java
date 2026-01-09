package com.foxsoft.jobing.city.validation;

import com.foxsoft.jobing.city.dto.CityRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class CityUpdateValidator {

    public void validate(CityRequest request) {
        if (!StringUtils.hasText(request.getNameEn())) {
            throw new IllegalArgumentException("English name cannot be blank for update");
        }
        if (!StringUtils.hasText(request.getNameTr())) {
            throw new IllegalArgumentException("Turkish name cannot be blank for update");
        }
        if (!StringUtils.hasText(request.getNameRu())) {
            throw new IllegalArgumentException("Russian name cannot be blank for update");
        }

    }
}
