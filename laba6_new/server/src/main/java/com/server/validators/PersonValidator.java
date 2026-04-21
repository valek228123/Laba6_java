package com.server.validators;

import com.server.interfaces.Validatable;

public class PersonValidator implements Validatable {

    @Override
    public boolean validate() {
        return true;
    }
}
