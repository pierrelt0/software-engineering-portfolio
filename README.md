# Pierre Lteif

**Electrical and Electronic Engineering student | Software engineering and Java**

Jounieh, Lebanon · [GitHub](https://github.com/pierrelt0) · [LinkedIn](https://www.linkedin.com/in/pierre-lteif-ab3863320/)

I am a second-year engineering student at the Holy Spirit University of Kaslik (USEK). I started in Computer Engineering before moving to Electrical and Electronic Engineering, and I have kept programming as an important part of my studies. I enjoy working through technical problems, understanding how software behaves, and building applications that solve practical engineering and business problems.

I am looking for an opportunity where I can contribute to a software or engineering team, learn from experienced developers, and continue my education.

**Code samples:** [Java maintenance tracker](examples/MaintenanceTracker.java) · [JavaScript approval workflow](examples/approval-workflow.js) · [Python document ranking](examples/document_ranking.py)

## Education

**Holy Spirit University of Kaslik (USEK)** — Bachelor of Engineering in Electrical and Electronic Engineering (in progress)

First-year academic average: **90.8/100 (A range on USEK’s 4.0 grading scale)**. Fall 2026 semester completed; degree in progress.

| Relevant coursework | Areas studied |
| --- | --- |
| Java Programming and Object-Oriented Programming | methods, classes, inheritance, abstraction, strings, program structure |
| Logic Design | Boolean algebra, combinational circuits, multiplexers, decoders, adders and comparators |
| Electric Circuits and Electronics | circuit analysis, diodes, transistors and biasing |
| Electronics Laboratory | circuit assembly, measurement and troubleshooting |
| Engineering Mathematics | linear algebra, differential equations, multivariable calculus and statistics |
| Computer-Aided Design | AutoCAD drawings, dimensions, projections and sections |

I am also interested in digital electronics, control systems, numerical methods, and electric power systems as I progress through my degree.

## Java and software development

Java is my strongest academic programming language. My university assignments have included string processing, method design, object-oriented programming, and working with existing class structures. I earned **96/100** on my Object-Oriented Programming final exam.

One assignment involved a grid-based game with an abstract `Entity` class, `Player` and `Enemy` subclasses, and a `Position` class. It gave me practical experience with inheritance, class relationships, package organization, and separating responsibilities between objects.

The original Java assignments are in university coursework rather than this public repository. The class names above describe the work I studied; the source has not been republished here.

### Laboratory equipment maintenance tracker

A supplemental Java practice example for an engineering laboratory. It models maintenance tasks and automatically lists due and overdue equipment, with the earliest due dates first.

- Object-oriented classes, encapsulation, enums, collections, and Java date APIs.
- Duplicate ID prevention, input validation, status transitions, and deterministic ordering.
- 13 executable checks covering normal operation and error handling.

**Source:** [MaintenanceTracker.java](examples/MaintenanceTracker.java)

Run the fictional-data demonstration and checks using a JDK (Java 17 or newer):

```bash
java examples/MaintenanceTracker.java
java examples/MaintenanceTracker.java --self-test
```

All 13 checks passed locally on December 18, 2026. This is a new practice example, not a university assignment or deployed maintenance system.

## Selected software projects

### Company Brain / Brain AI

A local-first business software prototype for internal knowledge, project decisions, task ownership, onboarding and management briefings. The 0.1.0 release candidate uses a Python HTTP application, SQLite, a browser client and an in-process scheduler.

- Scoped document retrieval and version-linked evidence.
- Role- and project-based access, invitations, task and approval workflows.
- Importing documents and structured trackers, with a review process for uncertain information.
- Management briefings, audit records, and fictional-data demonstrations.
- Release validation: 51 recorded acceptance checks across the saved local release candidate, including separate installations, permission boundaries and recovery-related scenarios.

The system is a prototype, not a claim of production customer deployments.

**Source extract:** [document_ranking.py](examples/document_ranking.py) includes three keyword-ranking functions from the original 0.1.0 release and three fictional-data checks added for this portfolio. It illustrates tokenization, passage segmentation, normalized scoring, and abstaining when no relevant evidence is found.

```bash
python3 examples/document_ranking.py
```

All three checks passed locally on December 18, 2026. The extract is not the full application.

### Procurement approval workflow

A standalone JavaScript example that models a material request, validates the data, prevents conflicting duplicate IDs, and requires an independent manager's approval before preparing a dry-run order.

**Source:** [approval-workflow.js](examples/approval-workflow.js) · [Original public sample](https://github.com/pierrelt0/ai-automation-portfolio/blob/main/examples/approval-workflow.js)

Run with Node.js 18 or newer:

```bash
node examples/approval-workflow.js
```

All 11 acceptance checks passed in a local rerun on December 18, 2026. The sample uses synthetic data and no network connections; it does not place real orders.

### HotelFlow

An independent hospitality software prototype for managing guest inquiries and staff-reviewed replies. The work explored Gmail and Google Apps Script integrations, multilingual request classification, hotel-approved information, reservation safeguards, and exception handling.

- Controlled staging work with API integrations and operational review steps.
- Request validation, duplicate prevention, audit logs and pause controls.
- Staff approval of outbound replies; automated processing is not enabled for live guests.
- The November 12 revision package records 71 passing focused checks across three suites. These are fixture-based results, not independent production or mobile acceptance.

The complete product source and private configuration remain outside this public portfolio. The goal was to learn how to turn a workflow into a testable application while keeping operational decisions under control.

## Engineering projects and coursework

- **Static Hazards in Digital Logic Circuits:** research paper examining how delay differences can produce unwanted transient outputs in combinational circuits.
- **Smart Automatic Lighting System:** group electronics project using a light-dependent resistor, a transistor and an LED to demonstrate light-dependent switching.
- **Electronics Lab:** BJT characterization, biasing and oscilloscope measurements.
- **AutoCAD:** measured room plans, individual projections and a section drawing.

## Technical skills

- **Languages:** Java, JavaScript, Python; HTML/CSS.
- **Software engineering:** object-oriented programming, debugging, version control (Git/GitHub), input validation, testing and documentation.
- **Backend and integrations:** REST APIs, JSON, Google Apps Script, SQLite, OAuth concepts.
- **Systems:** Linux, Windows, virtual machines, cloud-hosting fundamentals, technical troubleshooting.
- **Engineering:** circuit analysis, digital logic, electronics laboratory work and AutoCAD.
- **Languages spoken:** English, French and Arabic.

I am interested in learning more about infrastructure as code, including Terraform; I am not presenting a completed Terraform project here.

## Additional practical experience

I completed an IT support internship at SoftSolution in Lebanon and have continued helping people troubleshoot software, Windows, devices and connectivity issues. That experience has helped me develop a structured approach to diagnosing problems and communicating solutions.

## Source code and project scope

This portfolio contains selected examples and project documentation, not a complete archive of private products or academic submissions. Examples are clearly identified by their origin and scope. The public repository contains no live customer records, private configurations, or credentials.

I am happy to discuss trade-offs, explain the source, demonstrate the checks, and provide additional work samples when sharing is permitted.
