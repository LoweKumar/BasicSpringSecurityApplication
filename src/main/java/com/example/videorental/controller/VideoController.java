package com.example.videorental.controller;

import com.example.videorental.model.Video;
import com.example.videorental.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoRepository videoRepository;

    // Any authenticated user can view videos
    @GetMapping
    public List<Video> listVideos() {
        return videoRepository.findAll();
    }

    // ADMIN only - create video
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Video createVideo(@RequestBody Video v, Authentication auth) {
        return videoRepository.save(v);
    }

    // ADMIN only - update
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> updateVideo(@PathVariable Long id, @RequestBody Video v) {
        Optional<Video> opt = videoRepository.findById(id);
        if (!opt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Video not found");
        }
        Video existing = opt.get();
        existing.setTitle(v.getTitle());
        existing.setDirector(v.getDirector());
        existing.setGenre(v.getGenre());
        existing.setAvailable(v.isAvailable());
        videoRepository.save(existing);
        return ResponseEntity.ok(existing);
    }

    // ADMIN only - delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> deleteVideo(@PathVariable Long id) {
        Optional<Video> opt = videoRepository.findById(id);
        if (!opt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Video not found");
        }
        videoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
