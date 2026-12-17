package com.universite.gestion.repository;

import com.universite.gestion.repository.EtudiantRepository;
import static org.junit.jupiter.api.Assertions.*;
import com.universite.gestion.model.Etudiant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;
@DataJpaTest
@ActiveProfiles("test")
class EtudiantRepositoryTest {
@Autowired
private EtudiantRepository repository;
@Test
void enregistrerUnEtudiantLuiAttribueUnIdentifiant() {
Etudiant etudiant = repository.save(new Etudiant("Sara Alaoui", "sara@univ.ma"));
assertNotNull(etudiant.getId());
assertEquals(1, repository.count());
}
@Test
void deuxEtudiantsNePeuventPasAvoirLeMemeEmail() {
repository.saveAndFlush(new Etudiant("Sara Alaoui", "sara@univ.ma"));
assertThrows(DataIntegrityViolationException.class,
() -> repository.saveAndFlush(new Etudiant("Autre Nom", "sara@univ.ma")));
}

@Test
void etudiantSupprimeNapparaitPlusDansFindAll() {
Etudiant etudiant = repository.saveAndFlush(
new Etudiant("Karim Amrani", "karim.delete@univ.ma"));

repository.deleteById(etudiant.getId());

assertEquals(0, repository.findAll().size());
}
}
