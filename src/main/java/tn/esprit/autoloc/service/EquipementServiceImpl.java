package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImpl implements IEquipementService {
    private static final String EQUIPEMENT = "Equipement";

    private final IEquipementRepository repository;

    @Override
    public Equipement create(Equipement entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Equipement est obligatoire");
        }
        if (entity.getIdEquipement() != null) {
            throw new IllegalArgumentException("Un nouvel objet Equipement ne doit pas avoir d'identifiant");
        }
        validate(entity);
        return repository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Equipement findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(EQUIPEMENT, id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> findAll() {
        return repository.findAll();
    }

    @Override
    public Equipement update(Long id, Equipement entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Equipement est obligatoire");
        }
        Equipement existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(EQUIPEMENT, id));
        validate(entity);
        existing.setLibelle(entity.getLibelle());
        return repository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        Equipement equipement = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(EQUIPEMENT, id));
        for (Vehicule vehicule : equipement.getVehicules()) {
            vehicule.getEquipements().remove(equipement);
        }
        repository.delete(equipement);
    }

    private void validate(Equipement entity) {
        notBlank(entity.getLibelle(), "libelle");
    }

    private static void notBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " est obligatoire");
        }
    }
}
