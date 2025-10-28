package de.noahlehmann.layereddemo.api;

import de.noahlehmann.layereddemo.business.data.FooTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IFooControllerApi {

    ResponseEntity<FooTO> getFoo(Long id);

    ResponseEntity<List<FooTO>> getAllFoo();

}
