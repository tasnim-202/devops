package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires des controleurs : chaque endpoint doit deleguer au service.
 */
class ControllersTest {

    @Test
    void entrepriseController_delegueAuService() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        EntrepriseController controller = new EntrepriseController(service);
        Entreprise e = new Entreprise();
        when(service.addEntreprise(e)).thenReturn(e);
        when(service.updateEntreprise(e)).thenReturn(e);
        when(service.getEntrepriseById(1L)).thenReturn(e);
        when(service.getAllEntreprises()).thenReturn(List.of(e));

        assertSame(e, controller.addEntreprise(e));
        assertSame(e, controller.updateEntreprise(e));
        assertSame(e, controller.getEntrepriseById(1L));
        assertEquals(1, controller.getAllEntreprises().size());
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void equipeController_delegueAuService() {
        IEquipeService service = mock(IEquipeService.class);
        EquipeController controller = new EquipeController(service);
        Equipe e = new Equipe();
        when(service.addEquipe(e)).thenReturn(e);
        when(service.updateEquipe(e)).thenReturn(e);
        when(service.getEquipeById(1L)).thenReturn(e);
        when(service.getAllEquipes()).thenReturn(List.of(e));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(e));
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        assertSame(e, controller.addEquipe(e));
        assertSame(e, controller.updateEquipe(e));
        assertSame(e, controller.getEquipeById(1L));
        assertEquals(1, controller.getAllEquipes().size());
        assertEquals(1, controller.getEquipesByEntreprise(2L).size());
        assertSame(e, controller.assignEquipeToEntreprise(1L, 2L));
        assertSame(e, controller.assignEquipeToProjet(1L, 3L));
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void projetController_delegueAuService() {
        IProjetService service = mock(IProjetService.class);
        ProjetController controller = new ProjetController(service);
        Projet p = new Projet();
        when(service.addProjet(p)).thenReturn(p);
        when(service.updateProjet(p)).thenReturn(p);
        when(service.getProjetById(1L)).thenReturn(p);
        when(service.getAllProjets()).thenReturn(List.of(p));

        assertSame(p, controller.addProjet(p));
        assertSame(p, controller.updateProjet(p));
        assertSame(p, controller.getProjetById(1L));
        assertEquals(1, controller.getAllProjets().size());
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void projetDetailleController_delegueAuService() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        ProjetDetailleController controller = new ProjetDetailleController(service);
        ProjetDetaille d = new ProjetDetaille();
        when(service.addProjetDetaille(d)).thenReturn(d);
        when(service.updateProjetDetaille(d)).thenReturn(d);
        when(service.getProjetDetailleById(1L)).thenReturn(d);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(d));
        when(service.getProjetDetaillesByProjet(3L)).thenReturn(List.of(d));
        when(service.assignProjetDetailleToProjet(1L, 3L)).thenReturn(d);

        assertSame(d, controller.addProjetDetaille(d));
        assertSame(d, controller.updateProjetDetaille(d));
        assertSame(d, controller.getProjetDetailleById(1L));
        assertEquals(1, controller.getAllProjetsDetailles().size());
        assertEquals(1, controller.getProjetDetaillesByProjet(3L).size());
        assertSame(d, controller.assignProjetDetailleToProjet(1L, 3L));
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
}
