package com.swastik.StreamSelectionSystem.service;

import com.swastik.StreamSelectionSystem.model.Stream;
import com.swastik.StreamSelectionSystem.repository.StreamRepository;

import java.util.List;

public class StreamService {
    private final StreamRepository streamRepository;

    public StreamService(StreamRepository streamRepository) {
        this.streamRepository = streamRepository;
    }

    public List<Stream> getAllStreams() {
        return streamRepository.findAll();
    }

    public Stream getStream(Long id) {
        return streamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stream not found"));
    }

//    public boolean requiresPayment(Stream eligible,
//                                   Stream selected) {
//
//        return !eligible.getId().equals(selected.getId());
//    }
}
