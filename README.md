# Project

Scenario: Page Validator

Agencies submit page configurations via API. Each page has a slug, title, and content. Your job is to validate and extract information from them.

```

[
{ "slug": "/moh/news/covid-update", "title": "COVID-19 Update", "content": "Visit https://moh.gov.sg for details. Contact us at feedback@moh.gov.sg" },
{ "slug": "/moe/programmes/psle-2024", "title": "PSLE 2024", "content": "For more info visit https://moe.gov.sg. Email us at contact@moe.gov.sg" },
{ "slug": "/mom/news/employment-act", "title": "Employment Act Update", "content": "Visit https://mom.gov.sg or email hr@mom.gov.sg for queries" },
{ "slug": "/moh/faqs/vaccination", "title": "Vaccination FAQ", "content": "Email questions to vax@moh.gov.sg" },
{ "slug": "/invalid-slug", "title": "Bad Page", "content": "No agency here" }
]

```

---

**Part 1: Extract agency from slug**
The agency is the first path segment. Group pages by agency:

```

MOH: [/moh/news/covid-update, /moh/faqs/vaccination]
MOE: [/moe/programmes/psle-2024]
MOM: [/mom/news/employment-act]
INVALID: [/invalid-slug]

```

---

**Part 2: Extract all URLs and emails from content**
For each agency, list unique URLs and emails found:

```

MOH: urls=[https://moh.gov.sg], emails=[feedback@moh.gov.sg, vax@moh.gov.sg]
MOE: urls=[https://moe.gov.sg], emails=[contact@moe.gov.sg]
MOM: urls=[https://mom.gov.sg], emails=[hr@mom.gov.sg]

```

---

**Part 3: Validate slugs**
A valid slug must match `/agency/category/page-name` — exactly 3 path segments, all lowercase, hyphens allowed. Return invalid slugs:

````

Invalid slugs: [/invalid-slug]

## Run the app

```bash
mvn compile exec:java
````

## Run tests

```bash
mvn test
```
