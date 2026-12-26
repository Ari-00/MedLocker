package com.medlocker.controller;

import java.util.Map;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReadinessController {
    private final JdbcTemplate jdbc;

    public ReadinessController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // On demand only. Periodic infrastructure probes should use the static homepage.
    @GetMapping("/api/v1/ready")
    public ResponseEntity<Map<String, Boolean>> ready() {
        jdbc.queryForList("select 1 from vault_users, medical_documents, share_sessions, "
                + "password_reset_codes, social_identities where false");
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(Map.of("ready", true));
    }
}
