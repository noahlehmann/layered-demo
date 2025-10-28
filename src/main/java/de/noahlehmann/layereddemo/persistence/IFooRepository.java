package de.noahlehmann.layereddemo.persistence;

import de.noahlehmann.layereddemo.persistence.data.FooDO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IFooRepository extends JpaRepository<FooDO, Long> {

}
