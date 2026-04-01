package com.example.auth.server.service;


import com.example.auth.server.model.RefreshToken;
import com.example.auth.server.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.auth.server.model.User;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(User user){
    RefreshToken token = new RefreshToken();
    token.setUser(user);
    token.setToken(UUID.randomUUID().toString());
    token.setExpiryDate(Instant.now().plus(7, ChronoUnit.DAYS));
        return repository.save(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token){
        if(token.getExpiryDate().isBefore(Instant.now())){
            repository.delete(token);
            throw new RuntimeException("Refresh token expirado");
        }
        return token;
    }

    public Optional<RefreshToken> findByToken(String token){
        return repository.findByToken(token);
    }
}
