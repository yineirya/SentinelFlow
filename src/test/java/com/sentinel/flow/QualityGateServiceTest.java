package com.sentinel.flow;

import com.sentinel.flow.model.InspectionArtifact;
import com.sentinel.flow.repository.ArtifactRepository;
import com.sentinel.flow.service.QualityGateService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QualityGateServiceTest {

    @Mock
    private ArtifactRepository repository;

    @InjectMocks
    private QualityGateService qualityGateService;

    @Test
    void whenConductInspection_thenSaveArtifact() {
        // GIVEN
        String service = "Auth-Service";
        
        // WHEN
        InspectionArtifact artifact = qualityGateService.conductInspection(service);
        
        // THEN
        assertNotNull(artifact);
        assertEquals("PASSED", artifact.getInspectionStatus());
        verify(repository, times(1)).save(any());
    }
}