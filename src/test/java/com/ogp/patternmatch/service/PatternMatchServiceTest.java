package com.ogp.patternmatch.service;

import static org.junit.jupiter.api.Assertions.*;

import com.ogp.patternmatch.model.AgencyContacts;
import com.ogp.patternmatch.model.DataPayload;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PatternMatchServiceTest {

    private final PatternMatchService service = new PatternMatchService();

    private List<DataPayload> input;

    @BeforeEach
    void init() {
        input = List.of(
            new DataPayload(
                "/moh/news/covid-update",
                "COVID-19 Update",
                "Visit https://moh.gov.sg for details. Contact us at feedback@moh.gov.sg"
            ),
            new DataPayload("/invalid-slug", "Bad Page", "No agency here")
        );
    }

    // Part 1 - Extract agency from the slug
    @Test
    void getAgencyFromSlugTest() {
        // agency is the first path segment e.g. /moh
        Map<String, List<String>> agencySlugMap = service.groupByAgency(input);

        Map<String, List<String>> expectedMap = new HashMap<>();
        expectedMap.put("MOH", List.of("/moh/news/covid-update"));
        expectedMap.put("INVALID", List.of("/invalid-slug"));
        assertEquals(agencySlugMap, expectedMap);
    }

    // Part 2 - Extract all email and URL from content. For each agency, list all email and URL.
    @Test
    void getAgencyEmailAndUrlTest() {
        Map<String, AgencyContacts> agencyContactMap = service.getAgencyContactMap(input);
        AgencyContacts moh = agencyContactMap.get("MOH");
        assertEquals(Arrays.asList("feedback@moh.gov.sg"), moh.email);
        assertEquals(Arrays.asList("https://moh.gov.sg"), moh.url);

        AgencyContacts invalid = agencyContactMap.get("INVALID");
        assertEquals(Arrays.asList(), invalid.email);
        assertEquals(Arrays.asList(), invalid.url);

        /* TIP - avoid this if not high chance of fail due to different memory address */
        /*
        Map<String, AgencyContacts> expectedMap = new HashMap<>();
        AgencyContacts mohContacts = new AgencyContacts(
            Arrays.asList("feedback@moh.gov.sg"),
            Arrays.asList("https://moh.gov.sg")
        );
        AgencyContacts invalidContacts = new AgencyContacts(Arrays.asList(), Arrays.asList());
        expectedMap.put("MOH", mohContacts);
        expectedMap.put("INVALID", invalidContacts);

        assertEquals(agencyContactMap, expectedMap); 
        */
    }

    // Part 3 - slug validation. If not 3 path segments, all lowercase, hyphens allowed, deemed invalid. Return a list of invalid slugs
    @Test
    void getInvalidSlugsTest() {
        List<String> invalidSlugs = service.getInvalidSlugs(input);

        assertEquals(Arrays.asList("/invalid-slug"), invalidSlugs);
    }

    /* --- RED PHASE: define what the code should do, run and watch it fail --- */
    /* --- GREEN PHASE: write bare minimum to pass --- */
    /* --- REFACTOR PHASE: clean up, re-run to confirm still green --- */
}
