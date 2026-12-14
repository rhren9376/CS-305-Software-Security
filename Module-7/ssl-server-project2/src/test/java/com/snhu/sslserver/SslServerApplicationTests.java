package com.snhu.sslserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.hamcrest.Matchers.containsString;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SslServerApplicationTests {

    private static final String DATA =
            "Richard Hren - Artemis Financial - CS 305 Project Two Secure Data Verification";

    private static final String EXPECTED_CHECKSUM =
            "9d44e19d966ae19a9e756a0a040355946e2c2afd3e3f53401aa845f5602d0765";

    @Autowired
    private MockMvc mockMvc;

    // Verify that the Spring Boot application context loads.
    @Test
    void contextLoads() {
    }

    // Verify SHA-256 against a known reference hash.
    @Test
    void testKnownSHA256Value() {
        String expected =
                "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad";

        assertEquals(expected,
                SslServerApplication.generateChecksum("abc"));
    }

    // Verify that the checksum contains exactly 64 characters.
    @Test
    void testChecksumLength() {
        String checksum =
                SslServerApplication.generateChecksum(DATA);

        assertEquals(64, checksum.length());
    }

    // Verify that the checksum contains valid hexadecimal characters.
    @Test
    void testHexadecimalFormat() {
        String checksum =
                SslServerApplication.generateChecksum(DATA);

        assertTrue(checksum.matches("[0-9a-f]{64}"));
    }

    // Verify that identical input produces identical checksums.
    @Test
    void testConsistentChecksum() {
        String first =
                SslServerApplication.generateChecksum(DATA);

        String second =
                SslServerApplication.generateChecksum(DATA);

        assertEquals(first, second);
    }

    // Verify that modifying the data changes the checksum.
    @Test
    void testModifiedData() {
        String original =
                SslServerApplication.generateChecksum(DATA);

        String modified =
                SslServerApplication.generateChecksum(DATA + "!");

        assertNotEquals(original, modified);
    }

    // Verify the Artemis Financial checksum against the reference value.
    @Test
    void testArtemisFinancialChecksum() {
        assertEquals(EXPECTED_CHECKSUM,
                SslServerApplication.generateChecksum(DATA));
    }

    // Verify the REST endpoint and its returned information.
    @Test
    void testHashEndpoint() throws Exception {
        mockMvc.perform(get("/hash").secure(true))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        containsString("Artemis Financial")))
                .andExpect(content().string(
                        containsString("Richard Hren")))
                .andExpect(content().string(
                        containsString(DATA)))
                .andExpect(content().string(
                        containsString("SHA-256")))
                .andExpect(content().string(
                        containsString(EXPECTED_CHECKSUM)));
    }
}