package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SslServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SslServerApplication.class, args);
    }

    // REST endpoint for SHA-256 checksum verification.
    @GetMapping("/hash")
    public String hash() {

        // Unique data string containing the developer's name.
        String data = "Richard Hren - Artemis Financial - CS 305 Project Two Secure Data Verification";

        // Generate the SHA-256 checksum.
        String checksum = generateChecksum(data);

        // Display the original data, algorithm, and checksum.
        return "<h1>Artemis Financial</h1>"
                + "<h2>Secure Data Verification</h2>"
                + "<p><strong>Developer:</strong> Richard Hren</p>"
                + "<p><strong>Data:</strong> " + data + "</p>"
                + "<p><strong>Algorithm:</strong> SHA-256</p>"
                + "<p><strong>Checksum:</strong> " + checksum + "</p>";
    }

    // Generate a SHA-256 hash using Java's built-in security library.
    public static String generateChecksum(String data) {

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Convert the input data into UTF-8 bytes and generate the hash.
            byte[] hashBytes = digest.digest(
                    data.getBytes(StandardCharsets.UTF_8));

            // Convert the hash bytes into hexadecimal format.
            StringBuilder hexString = new StringBuilder();

            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b & 0xff));
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(
                    "SHA-256 algorithm is unavailable.", e);
        }
    }
}