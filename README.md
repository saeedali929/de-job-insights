# werkstudent-radar

Scans and analyzes Werkstudent job postings across Germany — a small end-to-end pipeline from raw scraping to a queryable API to a Power BI dashboard.

**Status: actively in progress.** This repo is being built in public as I learn Java/Spring Boot, so expect commits that show the process, not just the finished result.

## Why this exists

I was already scraping Stepstone for new Werkstudent postings to help my own job search. This project turns that scraper into something bigger: a proper backend API storing the postings, and a Power BI dashboard analyzing trends across cities, companies, and tech stacks — built specifically to demonstrate backend (Java/Spring Boot) and data analytics (Power BI) skills in one project.

## Stack

- **Scraper**: Python — collects job postings (title, company, location, date posted, tech keywords)
- **API**: Java + Spring Boot — REST endpoints serving the collected data
- **Database**: [TBD — Postgres or H2, depending on stage]
- **Dashboard**: Power BI, connected via the API's REST/OData endpoints

## Roadmap

- [x] Python scraper for Stepstone postings
- [x] Spring Boot project scaffolded, first controller (`/hello`)
- [ ] Dynamic query-param endpoint (`/greet?name=`)
- [ ] Data model + database layer for job postings
- [ ] `/postings` endpoint with filtering (by city, by stack)
- [ ] Power BI dashboard connected to the live API
- [ ] Deployment (TBD)

## Endpoints (so far)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/hello` | Health check / hello world |

More endpoints documented here as they're built.

## Running locally

```bash
# clone the repo
git clone https://github.com/<your-username>/werkstudent-radar.git
cd werkstudent-radar

# run the Spring Boot app
./mvnw spring-boot:run
```

Then visit `http://localhost:8080/hello`.

## Notes

This is a learning project as much as a portfolio piece — coming from a Python background, moving into Java/Spring Boot on purpose to build toward backend/data roles in Germany. Feedback and suggestions welcome via issues.
