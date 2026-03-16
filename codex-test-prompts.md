# Android Test Prompts for Codex

These prompts drive interactive ADB testing for the Subscription Cost Analyzer Android app in this repository. Each prompt is standalone and should be usable by Codex or another agent with Android device control and screenshot access.

This file is tailored to the current project state in `/Users/andrew/Development/codex-subscription-tracker`. Do not assume features from earlier prompt versions still exist.

## Project Facts

- App name: `Subscription Cost Analyzer`
- Package: `com.example.subscriptioncostanalyzer`
- Platform: Android, Jetpack Compose, Material 3
- Start destination: `Dashboard`
- Bottom navigation labels: `Dashboard`, `Subscriptions`, `Upcoming`, `Analytics`, `Settings`
- Data storage: Room + DataStore, so screen state can persist across launches

## ADB Tool Mapping

Use the ADB MCP tools available in this Codex environment when possible.

| Intent | Preferred tool |
|---|---|
| List connected devices | `mcp__android_adb__adb_devices` |
| Launch app | `mcp__android_adb__launch_app` |
| Run shell commands | `mcp__android_adb__adb_shell` |
| Save screenshot locally | `mcp__android_adb__take_screenshot_and_save` |

If your environment also supports UI dump tooling, use it. If not, rely on screenshots plus `adb shell uiautomator dump` via `mcp__android_adb__adb_shell`.

## Global Instructions

### Device setup

At the start of every test:

1. Verify at least one Android device or emulator is connected.
2. If multiple devices are connected, list the serials and ask the user which one to use.
3. If no devices are connected, stop and tell the user to connect or start one.

### Coordinate finding

Before tapping a specific element:

1. Capture a UI hierarchy dump if available.
2. Find the element bounds.
3. Tap the center point.
4. State the bounds and calculated center before tapping.

Example:

`Found element bounds [120,640][960,760]. Tapping center at (540,700).`

### Navigation recovery

- If the app is on the wrong screen, use bottom navigation first.
- If a text field has focus and the keyboard is blocking content, use BACK once to dismiss the keyboard before navigating away.
- If the app crashes, capture a screenshot, relaunch `com.example.subscriptioncostanalyzer`, and continue from the last stable screen.

### Data handling

- Prefer testing both empty and populated states.
- If persistent data already exists, document it instead of assuming a fresh install.
- If you need a clean slate, clear app data with:
  `pm clear com.example.subscriptioncostanalyzer`
- If you need deterministic seed data, add it through the UI unless the user explicitly allows direct database manipulation.

### Important project-specific constraints

- The Dashboard screen does not have a visible `Dashboard` title. It starts with cards titled `Overview`, `Top subscriptions`, `Category totals`, and `Upcoming billing`.
- The dashboard uses buttons, not `See all` links:
  - `Manage subscriptions`
  - `View all upcoming bills`
- The subscription search field label is `Search by name`.
- Search behavior is substring, case-insensitive, because the filtering logic uses `contains(..., ignoreCase = true)`.
- Category filtering is a dropdown field labeled `Category filter`, not an icon menu and not a chip.
- Sorting is a dropdown field labeled `Sort by`, with options `Name`, `Amount`, and `Next billing date`.
- The Add/Edit screen uses plain text date fields:
  - `Next billing date`
  - `Trial end date`
  There is no date picker in the current implementation.
- The Add/Edit screen uses a freeform `Category` text field with suggested categories in helper text. There is no category dropdown on that screen.
- The save button text is always `Save subscription`, even on edit.
- The Settings screen currently contains:
  - `Currency symbol`
  - `Reminder timing`
  - `Default categories`
  - `Theme placeholder`
  There is no dark mode toggle, reminder enable switch, or about section.

### Test artifacts

After every test run, write two files into the test folder:

1. `<test-name>/details.md`
2. `<test-name>/test.md`

`details.md` should include:

- Device or emulator used
- Whether the app started with existing data or after `pm clear`
- Exact steps taken, including coordinates for taps
- Screenshots captured
- Observed results and deviations
- PASS/FAIL summary

`test.md` should include:

- Short rerunnable step list
- Exact checks to make after each step
- PASS/FAIL checklist template

## Prompt 1: Test Dashboard

```text
You are an interactive Android testing guide. Test the Dashboard screen of the Subscription Cost Analyzer app using ADB-capable tools. Explain each step briefly, capture screenshots, and verify behavior against the current implementation in this repository.

App info:
- Package: com.example.subscriptioncostanalyzer
- Dashboard is the start destination

What the screen should contain:
- Card titled "Overview"
  - "Monthly spend: ..."
  - "Yearly spend: ..."
  - "Active subscriptions: ..."
- Card titled "Top subscriptions"
  - Empty state: "No active subscriptions yet."
  - Button: "Manage subscriptions"
- Card titled "Category totals"
  - Empty state: "Add subscriptions to see category totals."
- Card titled "Upcoming billing"
  - Empty state: "No bills due in the next 30 days."
  - Button: "View all upcoming bills"

Test steps:

Step 1: Setup
1. Create folder `dashboard-test/`.
2. Confirm a device is connected.
3. Launch `com.example.subscriptioncostanalyzer`.
4. Capture screenshot `dashboard-test/01_launch.png`.
5. Capture a UI dump and verify the Dashboard screen is visible.

Step 2: Verify empty or current state
1. Capture screenshot `dashboard-test/02_dashboard_state.png`.
2. Verify the four cards are present: Overview, Top subscriptions, Category totals, Upcoming billing.
3. Record whether the app is empty or already contains data.
4. If empty, verify these strings are present:
   - "No active subscriptions yet."
   - "Add subscriptions to see category totals."
   - "No bills due in the next 30 days."

Step 3: Verify navigation buttons
1. Find and tap `Manage subscriptions`.
2. Capture screenshot `dashboard-test/03_manage_subscriptions.png`.
3. Verify the `Subscriptions` screen appears.
4. Return to Dashboard.
5. Find and tap `View all upcoming bills`.
6. Capture screenshot `dashboard-test/04_view_all_upcoming.png`.
7. Verify the `Upcoming bills` screen appears.
8. Return to Dashboard.

Step 4: Verify content formatting
1. On the Overview card, verify Monthly spend, Yearly spend, and Active subscriptions each render a value.
2. If populated data exists, verify Top subscriptions lists rows and Upcoming billing lists items instead of empty-state text.
3. Scroll down and back up if needed.
4. Capture screenshot `dashboard-test/05_scrolled.png`.

Step 5: Summary
Report PASS/FAIL for:
- Dashboard opens as start destination
- Overview card shows all 3 summary lines
- Top subscriptions card renders correctly
- Category totals card renders correctly
- Upcoming billing card renders correctly
- `Manage subscriptions` navigates to Subscriptions
- `View all upcoming bills` navigates to Upcoming bills

Step 6: Write `dashboard-test/details.md` and `dashboard-test/test.md`
```

## Prompt 2: Test Subscriptions CRUD, Search, Filter, and Sort

```text
You are an interactive Android testing guide. Test the Subscriptions screen and the Add/Edit flow for the Subscription Cost Analyzer app. Use screenshots and UI dumps to verify each step.

App info:
- Package: com.example.subscriptioncostanalyzer
- Bottom nav label: Subscriptions

What the screen should contain:
- Title: "Subscriptions"
- Search field labeled "Search by name"
- Dropdown field labeled "Category filter"
- Dropdown field labeled "Sort by"
- FAB with content description "Add subscription"
- Empty state when list is empty: "No subscriptions match the current filters."

Important implementation details:
- Search is substring match, case-insensitive.
- Sort options are Name, Amount, Next billing date.
- Amount sorting is descending in the current code.
- Category filter options come from settings default categories plus any existing category data.
- Add/Edit uses text input for dates in YYYY-MM-DD format.
- Save button text is always "Save subscription".

Test steps:

Step 1: Setup
1. Create folder `subscriptions-test/`.
2. Confirm a device is connected.
3. Optionally clear app data with `pm clear com.example.subscriptioncostanalyzer` if a clean run is desired.
4. Launch the app and navigate to `Subscriptions`.
5. Capture screenshot `subscriptions-test/01_subscriptions_screen.png`.

Step 2: Verify initial list state
1. Capture a UI dump.
2. Verify the title, search field, category filter field, sort field, and add FAB exist.
3. Capture screenshot `subscriptions-test/02_initial_state.png`.
4. If the list is empty, verify "No subscriptions match the current filters." is shown.

Step 3: Add first subscription
1. Tap the add FAB.
2. Capture screenshot `subscriptions-test/03_add_form_empty.png`.
3. Verify these fields are present:
   - Name
   - Amount
   - Billing cycle
   - Category
   - Next billing date
   - Trial end date
   - Notes
   - Active subscription
   - Save subscription
4. Fill the form with:
   - Name: Netflix
   - Amount: 15.99
   - Billing cycle: Monthly
   - Category: Streaming
   - Next billing date: 2026-03-20
   - Trial end date: leave empty
   - Notes: primary video plan
   - Active subscription: on
5. Save.
6. Capture screenshot `subscriptions-test/04_after_first_save.png`.
7. Verify Netflix appears in the list.

Step 4: Add second subscription
1. Tap add again.
2. Fill:
   - Name: Spotify
   - Amount: 9.99
   - Billing cycle: Monthly
   - Category: Music
   - Next billing date: 2026-03-25
   - Notes: family plan
3. Save.
4. Capture screenshot `subscriptions-test/05_after_second_save.png`.
5. Verify both subscriptions are visible.

Step 5: Edit an existing subscription
1. Open Netflix for editing by tapping the row or edit icon.
2. Capture screenshot `subscriptions-test/06_edit_screen.png`.
3. Verify the title is `Edit subscription`.
4. Change Amount from `15.99` to `17.99`.
5. Save.
6. Capture screenshot `subscriptions-test/07_after_edit.png`.
7. Verify the list shows the updated amount.

Step 6: Validate required fields
1. Tap add again.
2. Without entering data, tap `Save subscription`.
3. Capture screenshot `subscriptions-test/08_validation.png`.
4. Verify a validation error is shown.
5. Record the exact error text.
6. Cancel or go back.

Step 7: Test search
1. Focus `Search by name`.
2. Search for `net`.
3. Capture screenshot `subscriptions-test/09_search_net.png`.
4. Verify Netflix is shown and Spotify is hidden.
5. Replace the query with `OTI`.
6. Capture screenshot `subscriptions-test/10_search_oti.png`.
7. Verify Spotify is shown, demonstrating substring and case-insensitive matching.
8. Clear the search query and verify both rows return.

Step 8: Test category filter
1. Open `Category filter`.
2. Capture screenshot `subscriptions-test/11_category_filter_menu.png`.
3. Select `Streaming`.
4. Capture screenshot `subscriptions-test/12_filtered_streaming.png`.
5. Verify Netflix is shown and Spotify is hidden.
6. Reopen `Category filter` and select `All categories`.
7. Verify both rows return.

Step 9: Test sort behavior
1. Open `Sort by`.
2. Select `Amount`.
3. Capture screenshot `subscriptions-test/13_sorted_amount.png`.
4. Verify the higher amount appears first.
5. Open `Sort by` again and select `Name`.
6. Capture screenshot `subscriptions-test/14_sorted_name.png`.
7. Verify rows are alphabetically ordered.

Step 10: Test delete
1. Tap the delete icon for Spotify.
2. Capture screenshot `subscriptions-test/15_after_delete.png`.
3. Verify Spotify is removed from the list.

Step 11: Summary
Report PASS/FAIL for:
- Subscriptions screen loads from bottom nav
- List controls render correctly
- Add subscription works
- Edit subscription works
- Validation blocks empty required data
- Search is substring and case-insensitive
- Category filter works
- Sort works for Amount and Name
- Delete works

Step 12: Write `subscriptions-test/details.md` and `subscriptions-test/test.md`
```

## Prompt 3: Test Upcoming Bills

```text
You are an interactive Android testing guide. Test the Upcoming bills screen of the Subscription Cost Analyzer app and verify it matches the current Compose implementation.

App info:
- Package: com.example.subscriptioncostanalyzer
- Bottom nav label: Upcoming

What the screen should contain:
- Title: "Upcoming bills"
- Empty state: "No bills due in the next 30 days."
- If populated, each bill appears in an AppCard with:
  - Title like "<subscription name> • <relative label>"
  - A row containing display date and amount
  - A line containing "<category> • <billing cycle>"

Test steps:

Step 1: Setup
1. Create folder `upcoming-test/`.
2. Confirm a device is connected.
3. Launch the app and navigate to `Upcoming`.
4. Capture screenshot `upcoming-test/01_upcoming_screen.png`.

Step 2: Verify base structure
1. Capture a UI dump.
2. Verify the title `Upcoming bills` is present.
3. If empty, verify `No bills due in the next 30 days.` is present.
4. Capture screenshot `upcoming-test/02_base_state.png`.

Step 3: Verify populated state if data exists
1. If there are bill cards, inspect each visible card.
2. Verify each card contains:
   - subscription name
   - due date text
   - amount
   - category
   - billing cycle
3. Scroll if needed and capture screenshot `upcoming-test/03_bill_cards.png`.

Step 4: Cross-check against Subscriptions if needed
1. If bills are visible, compare at least one item with the corresponding subscription details from the Subscriptions screen.
2. Confirm only bills within the next 30 days are shown.

Step 5: Summary
Report PASS/FAIL for:
- Upcoming bills screen loads from bottom nav
- Title is correct
- Empty state is correct when no bills exist
- Populated bill cards include name, date, amount, category, and billing cycle
- Screen scrolls when content exceeds viewport

Step 6: Write `upcoming-test/details.md` and `upcoming-test/test.md`
```

## Prompt 4: Test Analytics

```text
You are an interactive Android testing guide. Test the Analytics screen of the Subscription Cost Analyzer app and verify the current cards and values.

App info:
- Package: com.example.subscriptioncostanalyzer
- Bottom nav label: Analytics

What the screen should contain:
- Title: "Analytics"
- Card titled "Spend summary"
  - "Monthly: ..."
  - "Yearly: ..."
  - "Active vs inactive: X / Y"
- Card titled "Category totals"
  - one row per category when data exists
- Card titled "Most expensive"
  - Empty state: "No subscriptions yet."

Test steps:

Step 1: Setup
1. Create folder `analytics-test/`.
2. Confirm a device is connected.
3. Launch the app and navigate to `Analytics`.
4. Capture screenshot `analytics-test/01_analytics_screen.png`.

Step 2: Verify structure
1. Capture a UI dump.
2. Verify the title and the 3 card titles:
   - Spend summary
   - Category totals
   - Most expensive
3. Capture screenshot `analytics-test/02_structure.png`.

Step 3: Verify summary values
1. Check that Monthly and Yearly values are shown.
2. Check that `Active vs inactive` is shown in `X / Y` format.
3. If data exists, compare counts against the Subscriptions screen.

Step 4: Verify category totals
1. If category totals are present, verify each row shows a category label and amount.
2. If no category totals are present, note the current behavior. The card may render with no rows and no explicit empty-state text.
3. Capture screenshot `analytics-test/03_category_totals.png`.

Step 5: Verify most expensive section
1. If there are subscriptions, verify rows list subscription name and amount.
2. If there are no subscriptions, verify `No subscriptions yet.` appears.
3. Capture screenshot `analytics-test/04_most_expensive.png`.

Step 6: Summary
Report PASS/FAIL for:
- Analytics screen loads from bottom nav
- Spend summary renders
- Active vs inactive count renders
- Category totals render as expected for current data state
- Most expensive section renders correctly

Step 7: Write `analytics-test/details.md` and `analytics-test/test.md`
```

## Prompt 5: Test Settings

```text
You are an interactive Android testing guide. Test the Settings screen of the Subscription Cost Analyzer app. Verify persisted settings changes where possible.

App info:
- Package: com.example.subscriptioncostanalyzer
- Bottom nav label: Settings

What the screen should contain:
- Title: "Settings"
- Text field: "Currency symbol"
- Dropdown field: "Reminder timing"
- Text field: "Default categories"
- Dropdown field: "Theme placeholder"

Important implementation details:
- The screen persists settings through DataStore.
- Theme selection is currently a placeholder setting; do not expect the UI theme to change.
- Reminder timing options come from:
  - Same day
  - 1 day before
  - 3 days before
- Currency symbol changes should propagate to money displays in Dashboard, Subscriptions, Upcoming, and Analytics.

Test steps:

Step 1: Setup
1. Create folder `settings-test/`.
2. Confirm a device is connected.
3. Launch the app and navigate to `Settings`.
4. Capture screenshot `settings-test/01_settings_screen.png`.

Step 2: Verify structure
1. Capture a UI dump.
2. Verify all four fields are present.
3. Capture screenshot `settings-test/02_structure.png`.

Step 3: Test currency symbol persistence
1. Change `Currency symbol` to `€`.
2. Capture screenshot `settings-test/03_currency_euro.png`.
3. Navigate to Dashboard.
4. Verify money values now use `€`.
5. Capture screenshot `settings-test/04_dashboard_euro.png`.
6. Return to Settings and restore `$`.

Step 4: Test reminder timing dropdown
1. Open `Reminder timing`.
2. Capture screenshot `settings-test/05_reminder_menu.png`.
3. Verify the options are:
   - Same day
   - 1 day before
   - 3 days before
4. Select `3 days before`.
5. Capture screenshot `settings-test/06_reminder_selected.png`.
6. Navigate away and back to Settings.
7. Verify `3 days before` persisted.

Step 5: Test default categories
1. Edit `Default categories` to a clearly testable list such as:
   `Streaming,Music,Cloud Storage,Productivity`
2. Capture screenshot `settings-test/07_default_categories.png`.
3. Navigate to Subscriptions and open the add form.
4. Verify the `Category` supporting text includes the updated suggested categories.
5. Capture screenshot `settings-test/08_category_suggestions.png`.

Step 6: Test theme placeholder persistence
1. Open `Theme placeholder`.
2. Capture screenshot `settings-test/09_theme_menu.png`.
3. Verify the options are `System`, `Light`, and `Dark`.
4. Select `Dark`.
5. Navigate away and back.
6. Verify the field still shows `Dark`.
7. Do not fail the test because the actual app theme does not change.

Step 7: Summary
Report PASS/FAIL for:
- Settings screen loads from bottom nav
- All settings fields render
- Currency symbol persists and affects other screens
- Reminder timing persists
- Default categories persist and affect category suggestions
- Theme placeholder persists as a stored value

Step 8: Write `settings-test/details.md` and `settings-test/test.md`
```
