# Screenshots - Consultant Management System

## Screenshots Guide

This document describes the expected screenshots for the Consultant Management System application.

## 1. Dashboard Page (`/`)

**File:** `dashboard.png`

**Description:**

- Header with navigation menu
- Title: "Dashboard"
- Three stat cards showing:
    - Total Consultants (number)
    - Active Records (same as total)
    - System Ready (100%)
- Quick Actions section with buttons:
    - "View All" button
    - "Add New" button
    - "Search" button
- Footer with copyright information

**Features Visible:**

- Responsive gradient background (purple to violet)
- White content card with rounded corners
- Bootstrap navigation bar
- Animated entrance effects

---

## 2. Consultants List Page (`/consultants`)

**File:** `consultants_list.png`

**Description:**

- Header with "All Consultants" title
- "Add Consultant" button in top right
- Responsive data table with columns:
    - Name
    - Email
    - Phone
    - Technology (badge style)
    - Experience (badge style with years)
    - Actions (Edit and Delete buttons)
- Pagination controls at bottom
- Shows "Showing X to Y of Z consultants"
- Success alert (if consultant was just added/updated/deleted)

**Features Visible:**

- Modern table styling with hover effects
- Color-coded badges for Technology and Experience
- Action buttons styled as primary and danger
- Pagination with page numbers
- Sortable columns
- Responsive design for mobile

---

## 3. Add Consultant Form Page (`/consultants/add`)

**File:** `add_consultant.png`

**Description:**

- Page title: "Add New Consultant"
- Form with fields:
    - Full Name (text input with icon)
    - Email Address (email input with icon)
    - Phone Number (text input with icon)
    - Technology (text input with icon)
    - Experience (number input with icon)
- Two buttons:
    - "Add Consultant" button (primary color)
    - "Cancel" button (secondary color)
- Input validation error messages (if any)

**Features Visible:**

- Icon prefixes for each field
- Placeholder text in input fields
- Form validation feedback
- Rounded input fields with border
- Gradient buttons with hover effects

---

## 4. Edit Consultant Form Page (`/consultants/edit/{id}`)

**File:** `edit_consultant.png`

**Description:**

- Page title: "Edit Consultant"
- Form pre-filled with existing consultant data
- Same fields as Add form:
    - Full Name
    - Email Address
    - Phone Number
    - Technology
    - Experience
- Two buttons:
    - "Update Consultant" button (primary color)
    - "Cancel" button (secondary color)

**Features Visible:**

- All fields populated with current data
- Same styling as add form
- Updated title and button text

---

## 5. Search Results Page (`/consultants/search?searchTerm=...`)

**File:** `search_results.png`

**Description:**

- Page title: "Search Results"
- Alert showing search term used
- Table with filtered results:
    - Name
    - Email
    - Phone
    - Technology (badge)
    - Experience (badge)
    - Actions (Edit, Delete)
- Pagination controls (if multiple pages)
- Empty state message if no results found

**Features Visible:**

- Search term display
- Filtered data table
- Same table styling as list page
- Pagination support

---

## 6. Validation Error Page

**File:** `validation_error.png`

**Description:**

- Add/Edit form with validation errors
- Error messages displayed in red below each field:
    - "Name is required"
    - "Email should be valid"
    - "Phone number format is invalid"
    - "Technology is required"
    - "Experience is required"
- Form fields highlighted with red border
- Submit button visible (disabled or enabled based on validation)

**Features Visible:**

- Inline error messages
- Red borders on invalid fields
- Clear error text
- Field icons visible

---

## 7. Error 404 Page

**File:** `error_404.png`

**Description:**

- Large "404" error code
- Message: "Consultant Not Found"
- Description: "The consultant you're looking for doesn't exist or has been deleted."
- "Back to Dashboard" button with icon
- Centered in page with white card on gradient background

**Features Visible:**

- Responsive error layout
- Icon representation (warning/exclamation)
- Clear call-to-action button

---

## 8. Error 500 Page

**File:** `error_500.png`

**Description:**

- Large "500" error code
- Message: "Server Error"
- Description: "An unexpected error occurred. Please try again later."
- "Back to Dashboard" button with icon
- Similar styling to 404 page

**Features Visible:**

- Server error handling
- User-friendly message
- Navigation back to safety

---

## 9. Mobile View - Dashboard

**File:** `mobile_dashboard.png`

**Description:**

- Dashboard on mobile device (< 768px width)
- Navigation menu collapsed into hamburger menu
- Stat cards stack vertically
- Quick action buttons stack vertically
- All content readable and accessible

**Features Visible:**

- Responsive navigation
- Vertical layout
- Touch-friendly buttons
- Readable text size

---

## 10. Mobile View - Consultants List

**File:** `mobile_consultants_list.png`

**Description:**

- Consultants table on mobile device
- Table adapted for small screen:
    - May be horizontally scrollable or stacked
    - Action buttons visible and accessible
- Pagination controls responsive
- "Add Consultant" button visible
- Navigation menu collapsed

**Features Visible:**

- Mobile-friendly table layout
- Touch-friendly buttons
- Readable content
- Proper spacing

---

## How to Take Screenshots

### 1. Local Testing

```bash
# Start the application
./gradlew bootRun

# Navigate to http://localhost:8080
# Take screenshots of each page
```

### 2. Using Browser DevTools

- Press F12 or Cmd+Option+I
- Go to Device Emulation
- Select different devices (Desktop, Tablet, Mobile)
- Take screenshots at each breakpoint

### 3. Chrome DevTools

- Right-click → Inspect
- Click Device Toggle Toolbar (Cmd+Shift+M on Mac)
- Select mobile phone device
- Take full-page screenshots

### 4. Browser Extensions

- Use "Awesome Screenshot" or similar extensions
- Capture full page or specific regions
- Annotate if needed

## Screenshot Naming Convention

```
1_dashboard.png
2_consultants_list.png
3_add_consultant.png
4_edit_consultant.png
5_search_results.png
6_validation_error.png
7_error_404.png
8_error_500.png
9_mobile_dashboard.png
10_mobile_consultants_list.png
```

## Expected Colors in Screenshots

- **Primary Gradient**: #667eea to #764ba2 (Purple/Violet)
- **Text**: #333 (Dark gray)
- **Borders**: #e9ecef (Light gray)
- **Success**: #198754 to #20c997 (Green)
- **Error**: #dc3545 (Red)
- **Info**: #0dcaf0 (Cyan)

## Resolution Recommendations

- **Desktop**: 1920x1080 or 1366x768
- **Tablet**: 768x1024 (iPad size)
- **Mobile**: 375x667 (iPhone 6/7/8 size)

## Animation/Interactive Elements

Some elements will show animations that can be captured by:

1. Hovering over buttons (shows transform effect)
2. Focusing on form fields (shows blue border)
3. Loading states (if applicable)

## Sample Data in Screenshots

Use the sample data from `database.sql`:

- John Doe, Java, 5 years
- Jane Smith, Python, 7 years
- Mike Johnson, JavaScript, 4 years
- Sarah Williams, React, 6 years
- Robert Brown, Spring Boot, 8 years
- Emily Davis, SQL, 3 years

---

**Last Updated**: 2024 **Version**: 1.0.0

---

## GitHub Submission Instructions

1. Create a folder called `screenshots` in the repository
2. Add all screenshot images to this folder
3. Name them according to the convention above
4. Include this `SCREENSHOTS.md` file
5. Reference in main README.md

Example file structure:

```
consultant-management-system/
├── screenshots/
│   ├── SCREENSHOTS.md (this file)
│   ├── 1_dashboard.png
│   ├── 2_consultants_list.png
│   ├── 3_add_consultant.png
│   ├── 4_edit_consultant.png
│   ├── 5_search_results.png
│   ├── 6_validation_error.png
│   ├── 7_error_404.png
│   ├── 8_error_500.png
│   ├── 9_mobile_dashboard.png
│   └── 10_mobile_consultants_list.png
```
