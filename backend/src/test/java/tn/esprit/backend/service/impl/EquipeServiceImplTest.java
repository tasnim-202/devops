package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl service;

    private Equipe equipe(Long id) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom("Equipe A");
        e.setSpecialite("Java");
        e.setProjets(new ArrayList<>());
        return e;
    }

    @Test
    void addEquipe_sauvegarde() {
        Equipe e = equipe(1L);
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, service.addEquipe(e));
    }

    @Test
    void updateEquipe_sauvegarde() {
        Equipe e = equipe(1L);
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, service.updateEquipe(e));
    }

    @Test
    void deleteEquipe_supprime() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_trouve() {
        Equipe e = equipe(1L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEquipeById(1L));
    }

    @Test
    void getEquipeById_absent_renvoieNull() {
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEquipeById(9L));
    }

    @Test
    void getAllEquipes_renvoieLaListe() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe(1L), equipe(2L)));
        assertEquals(2, service.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_filtre() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe(1L)));
        assertEquals(1, service.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntreprise_lieLEntreprise() {
        Equipe e = equipe(1L);
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = service.assignEquipeToEntreprise(1L, 5L);

        assertSame(ent, resultat.getEntreprise());
    }

    @Test
    void assignEquipeToProjet_ajouteLeProjet() {
        Equipe e = equipe(1L);
        Projet p = new Projet();
        p.setId(7L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = service.assignEquipeToProjet(1L, 7L);

        assertTrue(resultat.getProjets().contains(p));
    }
}
