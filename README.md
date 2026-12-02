# MemeArchive — Digital Museum of Internet Culture

MemeArchive is a full-stack web application designed as an interactive digital museum documenting the origins, cultural meaning, timelines, and verified primary sources of internet memes.

## Repository Structure
- `backend/` — Complete Java 21 / Spring Boot application and static HTML/Tailwind/JS frontend
- `database/memearchive.sql` — MySQL database schema and seeded archival specimens
- `docs/SRS_MemeArchive.md` — Software Requirements Specification (FR, NFR, User Stories, Acceptance Criteria)
- `docs/Tools_and_Technologies.md` — Detailed breakdown of development tools and frameworks
- `docs/diagrams/` — System architecture, ERD, and UML diagrams
- `docs/tool_screenshots/` — Annotated screenshots of the development environment and tools
- `Paid_Tools_Links.txt` — Reference list of external/premium APIs and tools

## Tech Stack
- **Backend:** Java 21, Spring Boot, Spring Data JPA, Spring Security (BCrypt + Session Auth)
- **Database:** MySQL 8
- **Frontend:** HTML5, Tailwind CSS, Vanilla JavaScript, Lucide Icons
- **AI Integration:** Google Gemini API (with MySQL archival fallback)

## Setup & Execution Instructions

### 1. Database Setup
1. Open **MySQL Workbench** (or MySQL CLI).
2. Import `database/memearchive.sql` to create the `memearchive` schema and populate initial specimens, categories, and citations.

### 2. Backend Configuration
1. Open `backend/src/main/resources/application.properties`.
2. Update your local MySQL credentials (and optional Gemini API key):
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/memearchive?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
   spring.datasource.username=root
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   spring.jpa.hibernate.ddl-auto=update

   gemini.api.key=YOUR_GEMINI_API_KEY
   gemini.model=gemini-3.8-flash

### 3. Compilation and Run
1. Open backend/ from the repository in IDE:
.\mvnw.cmd spring-boot:run   
- from root:
   cd backend
  .\mvnw.cmd spring-boot:run   
2. Open Browser on http://localhost:8080/index.html
