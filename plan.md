## Plan: Learning-First Placement Portal Roadmap

Build the backend in progressive phases over 3–4 weeks, starting from secure authentication and role boundaries, then core placement workflows (jobs, eligibility, applications), and finally admin reporting. You implement each step yourself; AI is used only for concept explanation, code review, and debugging support.

**Steps**
1. Phase 0 — Project setup and cleanup (Day 1)  
   - Confirm toolchain: Java 21, Maven wrapper, H2, Spring Boot run path.  
   - Fix package consistency (`entity`, not `enitty`), naming consistency, and baseline compile issues.  
   - Verify current endpoints run and H2 console is reachable.  
   - Output: clean runnable baseline. 

2. Phase 1 — Data model foundation (Days 2–4)  
   - Define role model (`STUDENT`, `COMPANY`, `ADMIN`) and choose user architecture (recommended: single `User` + role, with profile tables for student/company details).  
   - Expand domain entities for learning MVP: `User`, `StudentProfile`, `CompanyProfile`, `Job`, `Application`.  
   - Add JPA relationships and enums (`ApplicationStatus`).  
   - Add repositories for each aggregate.  
   - Output: schema can persist users, jobs, and applications. *depends on 1*

3. Phase 2 — Authentication and authorization (Days 5–8)  
   - Add Spring Security + JWT dependencies and config.  
   - Build auth flow: register student/company, login, token generation, token validation filter.  
   - Add password hashing (`BCryptPasswordEncoder`).  
   - Protect APIs with role-based route rules (`/student/**`, `/company/**`, `/admin/**`).  
   - Output: secure login + role-protected APIs. *depends on 2*

4. Phase 3 — Student workflow APIs (Days 9–11)  
   - Implement student profile update/read endpoints (CGPA, branch, skills, resume link/path).  
   - Implement “view eligible jobs” API with eligibility filtering (min CGPA, branch, required skills).  
   - Implement apply API and student application history/status API.  
   - Output: complete student-side core flow. *depends on 3*

5. Phase 4 — Company workflow APIs (Days 12–14)  
   - Implement company job posting endpoints (create/list/manage own jobs).  
   - Implement applicant viewing per job and status update endpoint (shortlisted/interviewed/selected/rejected).  
   - Enforce ownership checks so companies can only manage their own jobs/applications.  
   - Output: complete company-side recruitment flow. *depends on 4*

6. Phase 5 — Admin workflow APIs (Days 15–17)  
   - Implement company approval flow (`pending -> approved`).  
   - Implement admin views: all students, all companies, job/activity overview.  
   - Implement basic reports: company-wise hires, department-wise placed count, student placement status.  
   - Output: centralized control/reporting for placement cell. *depends on 4; parallel with late part of 5 where possible*

7. Phase 6 — Validation, errors, and consistency (Days 18–19)  
   - Add request DTOs + Bean Validation (`@NotBlank`, `@Email`, range checks for CGPA).  
   - Add global exception handler and consistent API error format.  
   - Add pagination/sorting to list endpoints to keep APIs scalable.  
   - Output: safer and cleaner API contract. *depends on 3–5*

8. Phase 7 — Testing and documentation (Days 20–22)  
   - Write focused tests: service logic (eligibility), controller integration tests (auth + apply flow), repo tests.  
   - Add seeded test data strategy for reproducible API testing.  
   - Add OpenAPI/Swagger docs and endpoint usage examples.  
   - Output: verified and documented backend MVP. *depends on 6*

9. Phase 8 — Optional frontend start (Days 23–28)  
   - Start UI only after backend APIs are stable.  
   - Build login + role-based dashboard shells first, then one workflow at a time (student apply flow first).  
   - Output: thin frontend over stable backend contracts. *depends on 7*

**Weekly learning routine (how you learn, not copy)**
1. Read concept for the day (30–45 min): JPA mapping / JWT / validation / testing.
2. Implement one small endpoint group yourself (60–120 min).
3. Test via Postman and H2 console (30 min).
4. Ask AI only for review using this template: “Review my approach, point out mistakes, do not write final code unless asked.”
5. Keep a dev log: what you built, errors faced, fixes learned.

**Relevant files**
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/pom.xml` — add security/JWT/docs dependencies and test support.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/java/com/placement/demo/PlacementAndInternshipManagementPortalApplication.java` — app entrypoint and component scanning baseline.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/java/com/placement/demo/entity/Student.java` — extend/refactor toward profile model.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/java/com/placement/demo/entity/Company.java` — extend/refactor for company profile + approval state.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/java/com/placement/demo/controller/StudentController.java` — evolve from basic auth methods to student workflow endpoints.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/java/com/placement/demo/service/StudentService.java` — move toward service-layer business logic and eligibility checks.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/java/com/placement/demo/repo/StudentRepo.java` — naming and query method cleanup; pattern for other repositories.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/main/resources/application.properties` — JWT/H2/JPA/security configuration.
- `c:/Users/Bhara/OneDrive/Documents/PROJECTS/Placement and Internship management portal/Placement Portal/src/test/java/com/placement/demo/PlacementAndInternshipManagementPortalApplicationTests.java` — baseline for expanding tests.

**Verification**
1. After each phase, run `./mvnw test` (or `mvn test` on Windows shell equivalent) and confirm no regressions.
2. Maintain a Postman collection by role (`auth`, `student`, `company`, `admin`) and re-run smoke tests each phase.
3. Validate DB state in H2 console after key flows: register, job create, apply, status update.
4. For security phase, verify unauthorized role access returns 401/403 correctly.
5. For reporting phase, verify report numbers against seeded sample data.

**Decisions**
- Included scope (MVP backend): auth + role security, student/company/admin flows, eligibility, application lifecycle, basic reporting.
- Excluded for now: email/SMS notifications, file storage service for resume binaries, advanced analytics dashboard, deployment/CI.
- Architecture recommendation: backend-first with DTO-driven APIs and role-protected endpoints.

**Further Considerations**
1. Resume handling choice: Option A store file path/URL (recommended for MVP), Option B store binary in DB, Option C external object storage.
2. User model choice: Option A single `User` with profiles (recommended), Option B separate student/company tables with duplicated auth fields.
3. Eligibility strictness: Option A exact skill match threshold, Option B percentage-based skill match, Option C admin-configurable scoring later.
