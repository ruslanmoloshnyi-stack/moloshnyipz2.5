package com.ua.autoparts.service;
import com.ua.autoparts.domain.Part;
import com.ua.autoparts.repository.PartRepository;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.*;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;
class PartServiceTest {
    private final PartRepository repository = mock(PartRepository.class);
    private final PartService service = new PartService(repository);
    @Test
    void findByIdReturnsPart() {
        Part part = new Part(1L, "Filter", "Mann", "Filters", "A1", BigDecimal.TEN, 2, "Filter");
        when(repository.findById(1L)).thenReturn(Optional.of(part));
        assertThat(service.findById(1L)).isEqualTo(part);
    }
    @Test
    void findByIdNotFound() {
        when(repository.findById(999L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findById(999L)).isInstanceOf(PartNotFoundException.class);
    }
    @Test
    void deletePart() {
        when(repository.findById(1L)).thenReturn(Optional.of(new Part(1L, "Filter", "Mann", "Filters", "A1", BigDecimal.TEN, 2, "Filter")));
        service.delete(1L);
        verify(repository).deleteById(1L);
    }
}
