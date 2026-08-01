# Werkstudent posting scraper
#
# Move / adapt the existing Stepstone_NewJob_Notifications logic here.
# Target output: structured records (title, company, location, date_posted,
# tech_keywords) that the Spring Boot API can ingest or read from.

def scrape_postings():
    raise NotImplementedError("Port existing scraper logic here")


if __name__ == "__main__":
    scrape_postings()
