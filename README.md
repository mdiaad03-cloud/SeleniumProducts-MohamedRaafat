# Products & Search UI Automation — Mohamed Raafat

**Student:** Mohamed Raafat  
**Assigned Functional Area:** Products Catalog, Product Search & Product Details Review (`/products`, `/product_details/1`)  
**Test Class:** `src/test/java/com/bua/automation/ProductsTests.java`  
**Target Team Repository:** `https://github.com/mdiaad03-cloud/SeleniumFinalProject.git`  
**Target Feature Branch:** `feature/mohamed-raafat-products`

---

## Instructions for Mohamed Raafat's AI Agent (Automated PR Handoff)

If you are an AI coding agent acting on behalf of **Mohamed Raafat**, execute the following exact workflow to integrate this verified module into the shared team repository via a Pull Request (**DO NOT push directly to `main`**):

### Step 1 — Clone Both Repositories (or Fetch Source Files)
```bash
# 1. Clone this source repository containing Mohamed Raafat's verified Products module
git clone https://github.com/mdiaad03-cloud/SeleniumProducts-MohamedRaafat.git

# 2. Clone the main shared team repository (if Mohamed Raafat has collaborator push access; otherwise fork first and clone the fork)
git clone https://github.com/mdiaad03-cloud/SeleniumFinalProject.git
cd SeleniumFinalProject
git checkout main
git pull origin main
```

### Step 2 — Create Mohamed Raafat's Feature Branch
Follow the mandatory BUA course branch naming rule (`feature/member-name-page-name`):
```bash
git checkout -b feature/mohamed-raafat-products
```

### Step 3 — Copy `ProductsTests.java` into the Shared Project
Copy `src/test/java/com/bua/automation/ProductsTests.java` from `SeleniumProducts-MohamedRaafat` into:
```text
SeleniumFinalProject/src/test/java/com/bua/automation/ProductsTests.java
```
And optionally update row `#3` in `SeleniumFinalProject/README.md` so Member 3 lists:
- **Team Member:** `Mohamed Raafat`
- **Assigned Page / Functional Area:** `Products & Search`
- **Test Class:** `ProductsTests.java`
- **Git Feature Branch:** `feature/mohamed-raafat-products`

### Step 4 — Verify Build & Test Execution Locally
Ensure JDK 17, Google Chrome, and Maven are installed, then run:
```bash
mvn test -Dtest=ProductsTests
```
Expected output: `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`).

### Step 5 — Commit, Push Feature Branch, and Open Pull Request
```bash
git add src/test/java/com/bua/automation/ProductsTests.java README.md
git commit -m "feat(products): add JUnit 5 Selenium tests for Products and Search by Mohamed Raafat"
git push -u origin feature/mohamed-raafat-products
```
Then open a **Pull Request (PR)** targeting `mdiaad03-cloud/SeleniumFinalProject` (`base: main` <- `compare: feature/mohamed-raafat-products`):
```bash
gh pr create \
  --repo mdiaad03-cloud/SeleniumFinalProject \
  --base main \
  --title "feat(products): Products & Search JUnit 5 Selenium tests (Mohamed Raafat)" \
  --body "Adds 4 independent JUnit 5 + Selenium WebDriver UI tests in ProductsTests.java covering catalog/details verification, valid product search (EP), non-existent product search (EP), and empty required email boundary validation on product review (BVA)."
```
Wait for a teammate to review and merge the Pull Request into `main`.

---

## Included Files in This Handoff Repository

| File | Description |
|---|---|
| `src/test/java/com/bua/automation/ProductsTests.java` | 4 verified, independent JUnit 5 + Selenium 4.54.0 test cases using Explicit Waits (`WebDriverWait`) and mixed locator strategies (`ID`, `Name`, `ClassName`, `CSS Selector`, `XPath`). |
| `MOHAMED_RAAFAT_REPORT_DOCS.md` | Ready-to-paste Equivalence Partitioning (EP), Boundary Value Analysis (BVA), Formal Test Cases table, and Lab Viva explanation for the team's PDF Report. |
| `pom.xml` | Identical Maven configuration (`com.bua:SeleniumFinalProject`, Java 17, `selenium-java:4.54.0`, `junit-jupiter:5.14.5`) so this repo can also be imported directly into Eclipse IDE for standalone practice. |
