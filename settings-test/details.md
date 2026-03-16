Device: emulator-5554
Start state: Used the same persisted app state created during the CRUD pass.

Steps taken:
1. Opened Settings from bottom nav and dumped the UI hierarchy to verify `Currency symbol`, `Reminder timing`, `Default categories`, and `Theme placeholder`.
2. Captured `01_settings_screen.png` and `02_structure.png`.
3. Currency test:
   - Tapped Currency symbol field `[53,244][1027,412]`, center `(540,328)`
   - Deleted `$`
   - Attempted to enter `€`, but `adb shell input text` failed on non-ASCII input
   - Entered ASCII surrogate `X` instead and captured `03_currency_euro.png`
   - Navigated to Dashboard, verified values changed to `X$17.99` and `X$215.88`, captured `04_dashboard_euro.png`
   - Returned to Settings and attempted to restore `$`, but final persisted value became `X$`
4. Reminder timing test:
   - Opened dropdown `[53,454][1027,622]`, center `(540,538)`
   - Verified `Same day`, `1 day before`, `3 days before`
   - Selected `3 days before` at `[53,895][347,1021]`, center `(200,958)`
   - Captured `05_reminder_menu.png` and `06_reminder_selected.png`
5. Default categories test:
   - Tapped near the end of `Default categories` and appended `,Music,Cloud Storage`
   - Captured `07_default_categories.png`
   - Navigated to Add subscription and inspected helper text
   - Captured `08_category_suggestions.png`
6. Theme placeholder test:
   - Opened dropdown `[53,980][1027,1148]`, center `(540,1064)`
   - Verified `System`, `Light`, `Dark`
   - Selected `Dark` at `[53,1421][347,1547]`, center `(200,1484)`
   - Navigated away and back, then verified final field value `Dark`
   - Captured `09_theme_menu.png`

Screenshots captured:
- `01_settings_screen.png`
- `02_structure.png`
- `03_currency_euro.png`
- `04_dashboard_euro.png`
- `05_reminder_menu.png`
- `06_reminder_selected.png`
- `07_default_categories.png`
- `08_category_suggestions.png`
- `09_theme_menu.png`

Observed results:
- All four settings fields rendered.
- Reminder timing persisted as `3 days before`.
- Theme placeholder persisted as `Dark`.
- Currency changes propagated to Dashboard values.

Deviations:
- Non-ASCII `€` could not be injected through the available ADB text input path, so `X` was used as a surrogate for persistence verification.
- Currency restoration did not return to a clean `$`; final persisted value became `X$`.
- Appending categories through ADB text entry produced corrupted text: helper text became `..., MculouSde` rather than the intended appended values.

PASS/FAIL summary:
- PASS: Settings screen loads from bottom nav
- PASS: All settings fields render
- FAIL: Currency symbol persistence is not fully correct in this run (`X$` persisted after attempted restore)
- PASS: Reminder timing persists
- FAIL: Default categories editing through the current input path produced corrupted suggestions
- PASS: Theme placeholder persists as a stored value
