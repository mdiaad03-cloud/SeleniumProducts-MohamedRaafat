# Formal Report Documentation — Products & Search (Mohamed Raafat)

**Student Name:** Mohamed Raafat  
**Assigned Page / Functional Area:** Products Catalog, Search & Product Review (`/products`, `/product_details/1`)  
**Test Class:** `com.bua.automation.ProductsTests`  
**Git Branch:** `feature/mohamed-raafat-products`

---

## 1. Equivalence Partitioning (EP) Analysis

| Input / Feature | Valid Equivalence Classes | Representative Valid Data | Invalid Equivalence Classes | Representative Invalid Data |
|---|---|---|---|---|
| **Product Catalog & Details Navigation (`/products` -> `/product_details/1`)** | **EC-V1:** Existing product ID / catalog item link | Click `View Product` for Product `#1` (`Blue Top`) | **EC-I1:** N/A via standard UI buttons (all catalog links point to active items) | N/A |
| **Product Search Box (`#search_product`)** | **EC-V2:** Keyword matching one or more catalog product names | `"Dress"` | **EC-I2:** Alphanumeric string matching zero catalog items | `"NonExistentItemXYZ999"` |
| **Product Review Form Required Email (`#email` on `/product_details/1`)** | **EC-V3:** Non-empty valid email format (`user@domain`) | `"raafat.demo@example.com"` | **EC-I3:** Empty required email field<br>**EC-I4:** Malformed email missing `@` | `""` (empty string) |

---

## 2. Boundary Value Analysis (BVA)

> **Rule Compliance Note:** Per project guidelines (*"Select test data from the website's visible validation rules or requirements; do not invent input limits. If no meaningful boundary applies, state 'Not Applicable' and explain why"*):

| Input Field | Enforced Website Rule | Minimum / Maximum Boundary | Tested Boundary Values & Expected Behavior |
|---|---|---|---|
| **Write Your Review — Required Email (`#email`)** | HTML5 `required` attribute enforces minimum character length `>= 1` (with valid email syntax); no `maxlength` attribute is enforced by the website. | **Min Length = 1 character** (`Max = Not Applicable` — no `maxlength` limit exists in DOM) | - **Just Below Min (`0` chars / `""`):** Rejected by browser HTML5 validation (`validationMessage` non-empty; review not submitted). **(Tested in `TC-PRD-04`)**<br>- **At/Above Min (`>= 1` valid email):** Accepted by form validation. |
| **Product Search Input (`#search_product`)** | Free-text search box without `minlength` or `maxlength` attributes (submitting `0` chars returns all products rather than an error). | **Not Applicable** | **Not Applicable:** The website does not enforce a minimum or maximum character limit on search queries. |

---

## 3. Formal Test Cases Table

| TC ID | Member / Page | Preconditions | Test Steps | Test Data / EP Class | Boundary Values | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|---|---|---|
| **TC-PRD-01** | Mohamed Raafat / Products & Details | Chrome open; `/products` reachable | 1. Navigate to `/products`<br>2. Verify `.features_items` catalog is visible<br>3. Click `View Product` on first item (`/product_details/1`)<br>4. Inspect `.product-information` details | Product `#1` (`Blue Top`) — **EC-V1 (Valid Navigation)** | Not Applicable | Navigates to `/product_details/1` and displays Product Name (`Blue Top`), Category, Price (`Rs.`), and Availability | Product details page loaded with all metadata visible | **PASS** |
| **TC-PRD-02** | Mohamed Raafat / Products Search | Chrome open on `/products` | 1. Locate `#search_product`<br>2. Type `"Dress"`<br>3. Click `#submit_search`<br>4. Verify `SEARCHED PRODUCTS` heading and product titles | Keyword: `"Dress"` — **EC-V2 (Valid Matching Search)** | Not Applicable | `SEARCHED PRODUCTS` appears and returns `>= 1` product containing `"dress"` | `SEARCHED PRODUCTS` displayed matching Dress items | **PASS** |
| **TC-PRD-03** | Mohamed Raafat / Products Search | Chrome open on `/products` | 1. Locate `#search_product`<br>2. Type `"NonExistentItemXYZ999"`<br>3. Click `#submit_search`<br>4. Count rendered `.product-image-wrapper` cards | Keyword: `"NonExistentItemXYZ999"` — **EC-I2 (Invalid Unmatched Search)** | Not Applicable | `SEARCHED PRODUCTS` heading renders with `0` matching product cards | `0` product cards displayed | **PASS** |
| **TC-PRD-04** | Mohamed Raafat / Product Details Review | Chrome open on `/product_details/1` | 1. Enter `"Mohamed Raafat"` in `#name`<br>2. Leave `#email` empty (`""`)<br>3. Enter review text in `name="review"`<br>4. Click `#button-review` | Name: `"Mohamed Raafat"`, Email: `""` — **EC-I3 (Empty Required Field)** | **Length = `0` chars** (just below minimum required `1`) | Submission blocked; `#email` reports non-empty HTML5 `validationMessage`; `.alert-success` remains hidden | Browser blocked submission with validation message; success banner hidden | **PASS** |

---

## 4. Locator Strategies & Waits Used (Lab Viva Summary)

- **`By.id`:** `By.id("search_product")`, `By.id("submit_search")`, `By.id("name")`, `By.id("email")`, `By.id("button-review")`
- **`By.name`:** `By.name("review")`
- **`By.className`:** `By.className("features_items")`, `By.className("product-information")`
- **`By.cssSelector`:** `By.cssSelector("a[href='/product_details/1']")`, `By.cssSelector(".features_items .productinfo p")`, `By.cssSelector("#review-section .alert-success")`
- **`By.xpath`:** `By.xpath("//h2[contains(@class,'title') and ...]")`
- **Synchronization:** `WebDriverWait` (15 seconds) with `ExpectedConditions.visibilityOfElementLocated(...)` and `ExpectedConditions.elementToBeClickable(...)`. Zero `Thread.sleep()` calls.
- **Cleanup:** `@AfterEach` closes the browser via `driver.quit()` after every `@Test` so all 4 tests execute independently in fresh Chrome sessions.
