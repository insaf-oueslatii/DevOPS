package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjet_shouldSaveAndReturnProjet() {
        Projet projet = Projet.builder().sujet("Gestion de projets").build();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertNotNull(result);
        assertEquals("Gestion de projets", result.getSujet());
        verify(projetRepository, times(1)).save(projet);
    }

    @Test
    void updateProjet_shouldSaveAndReturnProjet() {
        Projet projet = Projet.builder().id(1L).sujet("Sujet modifie").build();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.updateProjet(projet);

        assertEquals("Sujet modifie", result.getSujet());
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet_shouldCallDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetById_shouldReturnProjetWhenFound() {
        Projet projet = Projet.builder().id(1L).sujet("Test").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getProjetById_shouldReturnNullWhenNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_shouldReturnList() {
        List<Projet> projets = Arrays.asList(
                Projet.builder().id(1L).sujet("A").build(),
                Projet.builder().id(2L).sujet("B").build());
        when(projetRepository.findAll()).thenReturn(projets);

        List<Projet> result = projetService.getAllProjets();

        assertEquals(2, result.size());
        verify(projetRepository).findAll();
    }
}
