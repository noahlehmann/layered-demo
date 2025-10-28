package de.noahlehmann.layereddemo.business;

import de.noahlehmann.layereddemo.business.data.FooTO;

import java.util.List;

public interface IFooService {

    FooTO getById(long id);

    List<FooTO> getAll();

}
