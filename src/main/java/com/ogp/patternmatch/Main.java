package com.ogp.patternmatch;

import com.ogp.patternmatch.model.AgencyContacts;
import com.ogp.patternmatch.model.DataPayload;
import com.ogp.patternmatch.service.PatternMatchService;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {
        PatternMatchService service = new PatternMatchService();

        List<DataPayload> parsedData = service.processRawData();

        // Part 1
        System.out.println(service.groupByAgency(parsedData));

        // Part 2
        Map<String, AgencyContacts> part2 = service.getAgencyContactMap(parsedData);
        part2.forEach((agency, contacts) -> System.out.println(agency + ": " + contacts));

        // Part 3
        System.out.println(service.getInvalidSlugs(parsedData));

        // add additional method calls here as the problem expands:
        // service.processOperations(parsedData);
        // service.printSummary();
    }
}
