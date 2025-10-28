package de.noahlehmann.layereddemo.api;

import de.noahlehmann.layereddemo.api.exceptions.FooNotFoundException;
import de.noahlehmann.layereddemo.business.IFooService;
import de.noahlehmann.layereddemo.business.data.FooTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/foo")
public class FooController implements IFooControllerApi {

    private final IFooService service;

    @Autowired
    public FooController(IFooService service) {
        this.service = service;
    }


    @Override
    @GetMapping("/{id}")
    public ResponseEntity<FooTO> getFoo(@PathVariable Long id) throws FooNotFoundException {
        FooTO foo = service.getById(id);
        if (foo == null) {
            throw new FooNotFoundException(id);
        }
        return ResponseEntity.ok(foo);
    }

    @Override
    @GetMapping
    public ResponseEntity<List<FooTO>> getAllFoo() {
        return ResponseEntity.ok(
                service.getAll()
        );
    }
}
