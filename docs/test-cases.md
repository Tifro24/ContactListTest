# Contact List Application — Automated Test Cases

## API Test Cases

### TC-001 — Successful User Registration

**Precondition:** A unique email address is available.

**Steps:** Submit valid user registration details using `POST /users`.

**Expected:** HTTP 201, correct returned user details and non-empty authentication token.

**Priority:** High

### TC-002 — Login with Invalid Credentials

**Precondition:** A registered user exists.

**Steps:** Submit the user's email with an incorrect password using `POST /users/login`.

**Expected:** HTTP 401 and no valid authentication token.

**Priority:** High

### TC-003 — Login with Valid Credentials

**Precondition:** A registered user exists.

**Steps:** Submit valid credentials using `POST /users/login`.

**Expected:** HTTP 200 and a valid authentication token.

**Priority:** High

### TC-004 — Successful Contact Creation and Retrieval

**Precondition:** An authenticated user exists.

**Steps:**
1. Create a contact using `POST /contacts`.
2. Verify HTTP 201 and returned contact details.
3. Store the contact ID.
4. Retrieve the contact using `GET /contacts/{id}`.

**Expected:** HTTP 200 for retrieval, with contact details matching the submitted data.

**Priority:** High

### TC-005 — Reject Missing Required Contact Fields

**Precondition:** An authenticated user exists.

**Test data:** Missing first name or missing last name (two scenario-outline examples).

**Steps:**
1. Submit the invalid contact using `POST /contacts`.
2. Retrieve the user's contact list using `GET /contacts`.

**Expected:** Creation returns HTTP 400. Retrieval returns HTTP 200 and an empty contact list for the fresh test user.

**Priority:** High

### TC-006 — Successful Contact Deletion

**Precondition:** An authenticated user owns a contact.

**Steps:**
1. Delete the contact using `DELETE /contacts/{id}`.
2. Attempt to retrieve it using `GET /contacts/{id}`.

**Expected:** HTTP 200 for deletion, followed by HTTP 404 for retrieval.

**Priority:** High

### TC-007 — Reject Missing Authentication

**Steps:** Submit `GET /contacts` without an authentication token.

**Expected:** HTTP 401.

**Priority:** High

### TC-008 — Reject Invalid Authentication

**Steps:** Submit `GET /contacts` using an invalid token.

**Expected:** HTTP 401.

**Priority:** High

### TC-009 — Prevent Cross-User Contact Access

**Precondition:** User A and User B are independently registered, and User A owns a contact.

**Steps:**
1. User B attempts to retrieve User A's contact.
2. Verify the response.
3. User A attempts to retrieve the same contact.

**Expected:** User B receives HTTP 404. User A receives HTTP 200 and the correct contact ID.

**Priority:** High

---

## UI Test Cases

### UI-001 — Verify Login Form

**Steps:** Navigate to the login page.

**Expected:** Email field, password field and Submit button are displayed.

### UI-002 — Successful UI Login

**Precondition:** A test user is registered through the API.

**Steps:** Enter valid credentials and submit.

**Expected:** Contact List page heading and controls are displayed.

### UI-003 — Invalid UI Login

**Precondition:** A test user is registered through the API.

**Steps:** Enter the registered email with an incorrect password.

**Expected:** The expected login error message is displayed.

### UI-004 — Successful UI Contact Creation

**Precondition:** An authenticated test user exists.

**Steps:** Open Add Contact, enter valid contact details and submit.

**Expected:** Exactly one matching contact appears in the Contact List.

### UI-005 — Successful UI Contact Deletion

**Precondition:** A contact is created using the API for the authenticated user.

**Steps:**
1. Locate and open the existing contact.
2. Verify its details.
3. Click Delete.
4. Verify and accept the confirmation dialog.
5. Check the Contact List.
6. Attempt to retrieve the deleted contact using the API.

**Expected:** The contact no longer appears in the UI, and API retrieval returns HTTP 404.

---

## Execution and Cleanup

Tests use scenario-specific data and Cucumber hooks for cleanup. The complete regression suite runs locally through Maven and automatically through GitHub Actions.

The current feature files represent 15 executed scenarios, including the two TC-005 examples.