# Author History (Java)

Fetches an author's `about` text and all article titles from the HackerRank
JSON mock API.

## Local setup
1. Install JDK 11 or newer (`java -version`) and Maven 3.6+ (`mvn -v`).
2. Clone the repo and `cd` into it.
3. Run with the default author (`epaga`):
   `mvn -q compile exec:java`
4. Run with a specific author:
   `mvn -q compile exec:java -Dexec.args="epaga"`

## Behavior
- `about` (if non-empty) is added first.
- Each article adds `title`, falling back to `story_title`; records with
  neither are skipped.
- All pages are fetched using `total_pages` and `&page=N`.

## Known limitations
- Pages are fetched sequentially (simple, but slower for many pages).
- No retry or rate-limit handling; a non-200 response throws an IOException.
- If several users match the username, only the first record is used.
- Requires network access to jsonmock.hackerrank.com.