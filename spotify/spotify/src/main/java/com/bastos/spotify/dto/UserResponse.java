package com.bastos.spotify.dto;

import com.bastos.spotify.domain.Playlist;

import java.util.List;

public record UserResponse(String name, String email, List<Playlist> playlist) {

}
