package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    private Projet projet(Long id) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet("DevOps");
        return p;
    }

    @Test
    void addProjet_sauvegarde() {
        Projet p = projet(1L);
        when(projetRepository.save(p)).thenReturn(p);
        assertSame(p, service.addProjet(p));
    }

    @Test
    void updateProjet_sauvegarde() {
        Projet p = projet(1L);
        when(projetRepository.save(p)).thenReturn(p);
        assertSame(p, service.updateProjet(p));
    }

    @Test
    void deleteProjet_supprime() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_trouve() {
        Projet p = projet(1L);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        assertSame(p, service.getProjetById(1L));
    }

    @Test
    void getProjetById_absent_renvoieNull() {
        when(projetRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetById(9L));
    }

    @Test
    void getAllProjets_renvoieLaListe() {
        when(projetRepository.findAll()).thenReturn(List.of(projet(1L)));
        assertEquals(1, service.getAllProjets().size());
    }
}
