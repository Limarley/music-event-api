package com.musicevents.api.service.impl;

import com.musicevents.api.dto.request.ArtistRequest;
import com.musicevents.api.dto.response.ArtistResponse;
import com.musicevents.api.entity.Artist;
import com.musicevents.api.exception.BusinessException;
import com.musicevents.api.exception.ResourceNotFoundException;
import com.musicevents.api.mapper.ArtistMapper;
import com.musicevents.api.repository.ArtistRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@SuppressWarnings("null")
@ExtendWith(MockitoExtension.class)
@DisplayName("ArtistServiceImpl Tests")
class ArtistServiceImplTest {

    @Mock
    private ArtistRepository artistRepository;

    @Mock
    private ArtistMapper artistMapper;

    @InjectMocks
    private ArtistServiceImpl artistService;

    private Artist artist;
    private ArtistRequest request;
    private ArtistResponse response;

    @BeforeEach
    void setUp() {
        artist = Artist.builder()
                .id(1L)
                .name("Carlos Santana")
                .stageName("Santana")
                .genre("Rock")
                .email("santana@test.com")
                .feePerShow(new BigDecimal("5000.00"))
                .active(true)
                .build();

        request = new ArtistRequest();
        request.setName("Carlos Santana");
        request.setStageName("Santana");
        request.setGenre("Rock");
        request.setEmail("santana@test.com");
        request.setFeePerShow(new BigDecimal("5000.00"));

        response = ArtistResponse.builder()
                .id(1L)
                .name("Carlos Santana")
                .stageName("Santana")
                .genre("Rock")
                .email("santana@test.com")
                .feePerShow(new BigDecimal("5000.00"))
                .active(true)
                .build();
    }

    // ==================== CREATE ====================

    @Nested
    @DisplayName("create()")
    class Create {

        @Test
        @DisplayName("should create artist successfully when email is not in use")
        void shouldCreateArtistSuccessfully() {
            when(artistRepository.existsByEmail(anyString())).thenReturn(false);
            when(artistMapper.toEntity(request)).thenReturn(artist);
            when(artistRepository.save(artist)).thenReturn(artist);
            when(artistMapper.toResponse(artist)).thenReturn(response);

            ArtistResponse result = artistService.create(request);

            assertThat(result).isNotNull();
            assertThat(result.getName()).isEqualTo("Carlos Santana");
            assertThat(result.getGenre()).isEqualTo("Rock");
            verify(artistRepository).save(artist);
        }

        @Test
        @DisplayName("should throw BusinessException when email is already in use")
        void shouldThrowWhenEmailAlreadyExists() {
            when(artistRepository.existsByEmail(anyString())).thenReturn(true);

            assertThatThrownBy(() -> artistService.create(request))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining("Email already in use");

            verify(artistRepository, never()).save(any());
        }

        @Test
        @DisplayName("should create artist without checking email when email is null")
        void shouldCreateArtistWhenEmailIsNull() {
            request.setEmail(null);
            when(artistMapper.toEntity(request)).thenReturn(artist);
            when(artistRepository.save(artist)).thenReturn(artist);
            when(artistMapper.toResponse(artist)).thenReturn(response);

            ArtistResponse result = artistService.create(request);

            assertThat(result).isNotNull();
            verify(artistRepository, never()).existsByEmail(any());
        }
    }

    // ==================== FIND BY ID ====================

    @Nested
    @DisplayName("findById()")
    class FindById {

        @Test
        @DisplayName("should return artist when found and active")
        void shouldReturnArtistWhenFound() {
            when(artistRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(artist));
            when(artistMapper.toResponse(artist)).thenReturn(response);

            ArtistResponse result = artistService.findById(1L);

            assertThat(result).isNotNull();
            assertThat(result.getId()).isEqualTo(1L);
            assertThat(result.getName()).isEqualTo("Carlos Santana");
        }

        @Test
        @DisplayName("should throw ResourceNotFoundException when artist does not exist")
        void shouldThrowWhenArtistNotFound() {
            when(artistRepository.findByIdAndActiveTrue(99L)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> artistService.findById(99L))
                    .isInstanceOf(ResourceNotFoundException.class)
                    .hasMessageContaining("99");
        }
    }

    // ==================== FIND ALL ====================

    @Nested
    @DisplayName("findAll()")
    class FindAll {

        @Test
        @DisplayName("should return paginated list of active artists")
        void shouldReturnPaginatedArtists() {
            Pageable pageable = PageRequest.of(0, 10);
            Page<Artist> artistPage = new PageImpl<>(List.of(artist), pageable, 1);

            when(artistRepository.findAllByActiveTrue(pageable)).thenReturn(artistPage);
            when(artistMapper.toResponse(artist)).thenReturn(response);

            Page<ArtistResponse> result = artistService.findAll(pageable);

            assertThat(result).isNotNull();
            assertThat(result.getTotalElements()).isEqualTo(1);
            assertThat(result.getContent().getFirst().getName()).isEqualTo("Carlos Santana");
        }

        @Test
        @DisplayName("should return empty page when no active artists exist")
        void shouldReturnEmptyPage() {
            Pageable pageable = PageRequest.of(0, 10);

            when(artistRepository.findAllByActiveTrue(pageable)).thenReturn(Page.empty(pageable));

            Page<ArtistResponse> result = artistService.findAll(pageable);

            assertThat(result).isNotNull();
            assertThat(result.getTotalElements()).isZero();
        }
    }

    // ==================== UPDATE ====================

    @Nested
    @DisplayName("update()")
    class Update {

        @Test
        @DisplayName("should update artist successfully when same email is kept")
        void shouldUpdateArtistSuccessfully() {
            when(artistRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(artist));
            when(artistRepository.save(artist)).thenReturn(artist);
            when(artistMapper.toResponse(artist)).thenReturn(response);

            ArtistResponse result = artistService.update(1L, request);

            assertThat(result).isNotNull();
            verify(artistMapper).updateEntity(artist, request);
            verify(artistRepository).save(artist);
        }

        @Test
        @DisplayName("should throw ResourceNotFoundException when artist does not exist")
        void shouldThrowWhenArtistNotFound() {
            when(artistRepository.findByIdAndActiveTrue(99L)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> artistService.update(99L, request))
                    .isInstanceOf(ResourceNotFoundException.class);

            verify(artistRepository, never()).save(any());
        }

        @Test
        @DisplayName("should throw BusinessException when new email is already taken by another artist")
        void shouldThrowWhenNewEmailAlreadyInUse() {
            artist.setEmail("old@test.com");
            request.setEmail("taken@test.com");

            when(artistRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(artist));
            when(artistRepository.existsByEmail("taken@test.com")).thenReturn(true);

            assertThatThrownBy(() -> artistService.update(1L, request))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining("Email already in use");

            verify(artistRepository, never()).save(any());
        }

        @Test
        @DisplayName("should update without email check when email does not change")
        void shouldUpdateWithoutEmailCheckWhenEmailNotChanged() {
            when(artistRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(artist));
            when(artistRepository.save(artist)).thenReturn(artist);
            when(artistMapper.toResponse(artist)).thenReturn(response);

            artistService.update(1L, request);

            verify(artistRepository, never()).existsByEmail(any());
        }
    }

    // ==================== DELETE ====================

    @Nested
    @DisplayName("delete()")
    class Delete {

        @Test
        @DisplayName("should soft-delete artist by setting active to false")
        void shouldSoftDeleteArtist() {
            when(artistRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(artist));
            when(artistRepository.save(artist)).thenReturn(artist);

            artistService.delete(1L);

            assertThat(artist.getActive()).isFalse();
            verify(artistRepository).save(artist);
        }

        @Test
        @DisplayName("should throw ResourceNotFoundException when artist not found or already deleted")
        void shouldThrowWhenArtistNotFound() {
            when(artistRepository.findByIdAndActiveTrue(99L)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> artistService.delete(99L))
                    .isInstanceOf(ResourceNotFoundException.class);

            verify(artistRepository, never()).save(any());
        }
    }
}
