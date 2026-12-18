# Pierre Lteif

**Electrical and Electronics Engineering student at USEK | Java and software development**

Jounieh, Lebanon · [LinkedIn](https://www.linkedin.com/in/pierre-lteif-ab3863320/) · [GitHub profile](https://github.com/pierrelt0)

I am a second-year engineering student interested in electronic systems, programming and practical problem-solving. Java is my strongest academic programming language. My studies have also given me experience in circuit analysis, electronics laboratory work and digital logic. Outside university, I have explored business software prototypes and provided IT support.

## Source code

[![Verify source samples](https://github.com/pierrelt0/software-engineering-portfolio/actions/workflows/verify.yml/badge.svg)](https://github.com/pierrelt0/software-engineering-portfolio/actions/workflows/verify.yml)

| Sample | What it demonstrates | Checks |
| --- | --- | ---: |
| [Java — Laboratory Maintenance Tracker](examples/MaintenanceTracker.java) | OOP, enums, collections, dates, validation and ordering | 13 |
| [JavaScript — Procurement Approval Workflow](examples/approval-workflow.js) | Input validation, duplicate requests, approval rules, audit records | 11 |
| [Python — Document Ranking](examples/document_ranking.py) | Keyword matching, passage segmentation and ranking | 3 |

All 27 checks passed in a local rerun of the public files on December 18, 2026. The repository includes a GitHub Actions workflow that runs the same checks on pushes and pull requests. These examples use fictional data; they do not send emails, place orders or access production systems.

### Run the examples

Requirements: JDK 17+, Node.js 18+, Python 3. No external libraries or credentials are needed.

```bash
git clone https://github.com/pierrelt0/software-engineering-portfolio.git
cd software-engineering-portfolio
java examples/MaintenanceTracker.java --self-test
node examples/approval-workflow.js
python3 examples/document_ranking.py
```

To see the Java demonstration without the checks, run `java examples/MaintenanceTracker.java`.

## Education

**Holy Spirit University of Kaslik (USEK), Lebanon** — Bachelor's degree in Electrical and Electronics Engineering, in progress (expected May 2030).

- First-year academic average: 90.8/100.
- Object-Oriented Programming final exam: 96/100.
- Relevant coursework: Java Programming, Object-Oriented Programming, Logic Design, Electric Circuits, Electronics, Electronics Laboratory, Linear Algebra, Differential Equations, Multivariable Calculus, Statistics and AutoCAD.

Java assignments included string processing, method design and a grid-based game structure using an abstract Entity class, Player and Enemy subclasses, and a Position class. The original university assignments are not republished here. The laboratory maintenance tracker is a new supplemental practice example, not an original university assignment or a deployed system.

## Selected projects

### HotelFlow — hospitality workflow prototype (2026)

A personal prototype for organizing hotel guest inquiries and preparing staff-reviewed replies. The project explored Gmail and Google Apps Script integration, multilingual request classification, reservation safeguards, input validation, audit logs and pause controls. The November 12 staging revision records 71 passing fixture-based checks across three suites. The complete application and private configurations are not included in this repository; this was controlled staging work, not a live customer deployment.

### Workflow automation and document ranking

The [approval workflow](examples/approval-workflow.js) is a standalone synthetic demonstration of a material request, conflict checks and independent manager approval before a dry-run order. The [document ranking extract](examples/document_ranking.py) contains three functions from the Company Brain 0.1.0 personal prototype, with three fictional-data checks added for this portfolio. It is keyword-based retrieval, not a full document system or an embedding model. The source samples demonstrate specific components rather than complete private products.

An earlier WhatsApp automation project used Python and Selenium to explore browser interactions and troubleshooting. Its source is not included here.

### Engineering coursework

- **Smart Automatic Lighting System:** group electronics project using a light-dependent resistor, a 2N2222 BJT and an LED to demonstrate automatic switching.
- **Static Hazards in Digital Logic Circuits:** coursework research on transient outputs caused by unequal propagation delays in combinational logic.
- **Electronics Laboratory:** transistor characterization, biasing and oscilloscope measurements.
- **AutoCAD:** measured room plans, projections and section drawings.

## Skills and practical experience

- Programming: Java (OOP, inheritance and abstraction), Python, JavaScript, HTML/CSS.
- Software: Git/GitHub, debugging, REST APIs, JSON, SQLite, Google Apps Script, validation and testing.
- Engineering: circuit analysis, digital logic, electronics laboratory measurements and AutoCAD.
- Systems: Windows, Linux, device troubleshooting and basic networking.
- Languages: English, French and Arabic.

I completed an IT support internship at SoftSolution in Lebanon (June–August 2024) and have continued helping with Windows, software, devices and connectivity. I am interested in engineering and software roles where I can learn from experienced colleagues and contribute to real technical work.

This repository contains selected source samples and project descriptions. I can discuss the implementation, explain the checks and share additional coursework when permitted.
