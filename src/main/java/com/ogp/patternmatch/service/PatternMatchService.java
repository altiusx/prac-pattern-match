package com.ogp.patternmatch.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ogp.patternmatch.model.AgencyContacts;
import com.ogp.patternmatch.model.DataPayload;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatchService {

    // Add your data structures here, e.g.:
    // private final Map<String, Double> totals = new HashMap<>();
    // private final Map<String, List<String>> grouped = new HashMap<>();

    private enum ContactType {
        EMAIL,
        URL,
    }

    public List<DataPayload> processRawData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
            new File("src/main/resources/input.json"),
            new TypeReference<List<DataPayload>>() {}
        );
    }

    // Part 1 - get the agency from slug (/moh/news/update)
    public Map<String, List<String>> groupByAgency(List<DataPayload> pages) {
        Map<String, List<String>> agencySlugMap = new HashMap<>();
        for (DataPayload page : pages) {
            String agency = extractAgency(page.slug);
            agencySlugMap.computeIfAbsent(agency, k -> new ArrayList<>()).add(page.slug);
        }
        return agencySlugMap;
    }

    // use split("/"), will split into >3 parts if valid,
    // but for invalid-slug will just be 2 ("", "invalid-slug")
    private String extractAgency(String slug) {
        String[] elements = slug.split("/");
        return elements.length >= 3 ? elements[1].toUpperCase() : "INVALID";
    }

    // Part 2 - Extract all email and URL from content. For each agency, list all email and URL.
    public Map<String, AgencyContacts> getAgencyContactMap(List<DataPayload> input) {
        Map<String, AgencyContacts> agencyContactMap = new HashMap<>();
        for (DataPayload data : input) {
            String agencyName = extractAgency(data.slug);
            List<String> emailList = extractDetailsFromString(data.content, ContactType.EMAIL);
            List<String> urlList = extractDetailsFromString(data.content, ContactType.URL);
            // cannot just put because it will overwrite if 2 inputs are from the same agency
            AgencyContacts contacts = agencyContactMap.computeIfAbsent(agencyName, k ->
                new AgencyContacts()
            );
            contacts.email.addAll(emailList);
            contacts.url.addAll(urlList);
        }
        return agencyContactMap;
    }

    private List<String> extractDetailsFromString(String input, ContactType type) {
        List<String> output = new ArrayList<>();
        String regex;
        // regex for URL
        if (type.equals(ContactType.URL)) {
            regex = "\\b(https?|ftp|file)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]";
        } else {
            // regex for email
            regex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}\\b";
        }
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(input);
        while (matcher.find()) {
            output.add(matcher.group());
        }
        return output;
    }

    // Part 3 - slug validation. If not 3 path segments, all lowercase, hyphens allowed -> deemed invalid.
    public List<String> getInvalidSlugs(List<DataPayload> input) {
        List<String> invalidSlugs = new ArrayList<>();
        for (DataPayload entry : input) {
            String slug = entry.slug;
            if (!checkValidSlug(slug)) {
                invalidSlugs.add(slug);
            }
        }
        return invalidSlugs;
    }

    private Boolean checkValidSlug(String slug) {
        // remove first slash and split by slash
        String[] slugElements = slug.substring(1).split("/");
        // if elements is not 3, not valid slug
        if (slugElements.length != 3) {
            return false;
        }

        // check if slug elements only has lowercase and hyphens
        for (String slugElement : slugElements) {
            if (!slugElement.matches("^[a-z0-9-]+$")) {
                return false;
            }
        }
        return true;
    }
}
