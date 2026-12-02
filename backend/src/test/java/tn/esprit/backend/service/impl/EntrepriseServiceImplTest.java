package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl service;

    private Entreprise entreprise(Long id) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntreprise_sauvegarde() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertSame(e, service.addEntreprise(e));
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntreprise_sauvegarde() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertSame(e, service.updateEntreprise(e));
    }

    @Test
    void deleteEntreprise_supprime() {
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_trouve() {
        Entreprise e = entreprise(1L);
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseById_absent_renvoieNull() {
        when(entrepriseRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(9L));
    }

    @Test
    void getAllEntreprises_renvoieLaListe() {
        List<Entreprise> liste = List.of(entreprise(1L), entreprise(2L));
        when(entrepriseRepository.findAll()).thenReturn(liste);
        assertEquals(2, service.getAllEntreprises().size());
    }
}
