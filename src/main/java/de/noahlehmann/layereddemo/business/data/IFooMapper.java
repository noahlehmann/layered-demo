package de.noahlehmann.layereddemo.business.data;

import de.noahlehmann.layereddemo.persistence.data.FooDO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IFooMapper {

    FooTO toTO(FooDO fooDO);

    FooDO toDO(FooTO fooTO);

}
