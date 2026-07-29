package com.arian.orderservice.service;

import com.arian.orderservice.exception.InvalidRefreshTokenException;
import com.arian.orderservice.model.RefreshToken;
import com.arian.orderservice.model.User;
import com.arian.orderservice.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(User user) {

        System.out.println("Deleting refresh token for user: " + user.getId());

        repository.deleteByUserId(user.getId());

        repository.flush();

        System.out.println("Delete finished");

        RefreshToken refreshToken = RefreshToken.builder()
                .token(UUID.randomUUID().toString())
                .user(user)
                .expiryDate(LocalDateTime.now().plusDays(7))
                .build();

        return repository.save(refreshToken);
    }

    @Transactional(readOnly = true)
    public RefreshToken verifyToken(String token) {

        RefreshToken refreshToken = repository.findByToken(token)
                .orElseThrow(() ->
                        new InvalidRefreshTokenException("Refresh token not found"));

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {

            repository.delete(refreshToken);

            throw new InvalidRefreshTokenException("Refresh token expired");
        }

        return refreshToken;
    }
}