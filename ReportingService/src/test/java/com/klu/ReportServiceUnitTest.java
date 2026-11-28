package com.klu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.klu.entity.IncidentReport;
import com.klu.repository.ReportRepository;
import com.klu.service.ReportService;

@ExtendWith(MockitoExtension.class)
class ReportServiceUnitTest {
    @Mock private ReportRepository repository;
    @InjectMocks private ReportService service;

    @Test
    void calculatesSummaryFromRepositoryCounts() {
        when(repository.count()).thenReturn(8L);
        when(repository.countByStatusIgnoreCase("OPEN")).thenReturn(2L);
        when(repository.countByStatusIgnoreCase("IN_PROGRESS")).thenReturn(3L);
        when(repository.countByStatusIgnoreCase("RESOLVED")).thenReturn(2L);
        when(repository.countByStatusIgnoreCase("CLOSED")).thenReturn(1L);

        assertThat(service.getSummary()).containsEntry("totalReports", 8L)
                .containsEntry("inProgressReports", 3L);
    }

    @Test
    void returnsNullForMissingAndUpdatesExistingReport() {
        IncidentReport existing = report("Original");
        IncidentReport update = report("Updated");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(2L)).thenReturn(Optional.empty());
        when(repository.save(existing)).thenReturn(existing);

        assertThat(service.updateReport(1L, update)).isSameAs(existing);
        assertThat(existing.getTitle()).isEqualTo("Updated");
        assertThat(service.getReportById(2L)).isNull();
    }

    private IncidentReport report(String title) {
        IncidentReport report = new IncidentReport();
        report.setTitle(title); report.setDescription("Description"); report.setStatus("OPEN");
        report.setIncidentType("FIRE"); report.setLocation("Campus");
        return report;
    }
}
