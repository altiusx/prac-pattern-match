package com.ogp.patternmatch.model;

import java.util.ArrayList;
import java.util.List;

public class AgencyContacts {

    public List<String> email;
    public List<String> url;

    // very important: in case there is an empty list returned
    public AgencyContacts() {
        this.email = new ArrayList<>();
        this.url = new ArrayList<>();
    }

    public AgencyContacts(List<String> email, List<String> url) {
        this.email = email;
        this.url = url;
    }

    // for printing results
    @Override
    public String toString() {
        return "url= " + url + ", email= " + email;
    }
}
