package de.noahlehmann.layereddemo.business;

import de.noahlehmann.layereddemo.business.data.FooTO;
import de.noahlehmann.layereddemo.business.data.IFooMapper;
import de.noahlehmann.layereddemo.persistence.IFooRepository;
import de.noahlehmann.layereddemo.persistence.data.FooDO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FooService implements IFooService {

    private final IFooRepository fooRepository;
    private final IFooMapper fooMapper;

    @Autowired
    public FooService(IFooRepository fooRepository, IFooMapper fooMapper) {
        this.fooRepository = fooRepository;
        this.fooMapper = fooMapper;
    }


    @Override
    public FooTO getById(long id) {
        Optional<FooDO> optional = fooRepository.findById(id);
        return optional.map(fooMapper::toTO).orElse(null);
    }

    @Override
    public List<FooTO> getAll() {
        return fooRepository.findAll()
                .stream()
                .map(fooMapper::toTO)
                .toList();
    }
}
