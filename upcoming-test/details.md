Device: emulator-5554
Start state: Used seeded data from the Subscriptions CRUD pass.

Steps taken:
1. From Subscriptions, tapped the Upcoming bottom-nav item at bounds `[441,1647][640,1857]`, center `(540,1752)`.
2. Dumped the UI hierarchy and verified title `Upcoming bills`.
3. Captured `01_upcoming_screen.png`, `02_base_state.png`, and `03_bill_cards.png`.
4. Cross-checked the single visible bill against the Netflix subscription created earlier.

Screenshots captured:
- `01_upcoming_screen.png`
- `02_base_state.png`
- `03_bill_cards.png`

Observed results:
- Screen title was `Upcoming bills`.
- One bill card rendered: `Netflix • Soon`
- Card contained due date `Mar 20, 2026`, amount `$17.99`, and `Uncategorized • Monthly`.
- The bill was within 30 days of the test date (2026-03-15).

Deviations:
- Category displayed as `Uncategorized` because the upstream subscription category did not persist as intended.
- Content did not exceed the viewport, so scrolling behavior could not be meaningfully exercised.

PASS/FAIL summary:
- PASS: Upcoming bills screen loads from bottom nav
- PASS: Title is correct
- PASS: Populated bill card includes name, date, amount, category, and billing cycle
- N/A: Empty state was not present in this seeded run
- N/A: Screen scrolls when content exceeds viewport
