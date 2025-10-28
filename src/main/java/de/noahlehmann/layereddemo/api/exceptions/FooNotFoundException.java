package de.noahlehmann.layereddemo.api.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class FooNotFoundException extends RuntimeException {

    private final Long fooId;

    public FooNotFoundException(Long fooId) {
        super("Foo with id " + fooId + " not found");
        this.fooId = fooId;
    }

}
