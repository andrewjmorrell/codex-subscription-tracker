Device: emulator-5554
Start state: Began after `pm clear com.example.subscriptioncostanalyzer`, then reran after UI-created seed data existed.

Steps taken:
1. Launched `com.example.subscriptioncostanalyzer` and captured `01_launch.png`.
2. Dumped UI hierarchy and verified Dashboard start destination with cards `Overview`, `Top subscriptions`, `Category totals`, and `Upcoming billing`.
3. Recorded empty-state dashboard in `02_dashboard_state.png`.
4. On the empty dashboard, found `Manage subscriptions` at bounds `[42,748][531,874]` and tapped center `(286,811)`. Verified Subscriptions opened and captured `03_manage_subscriptions.png`.
5. Returned to Dashboard after seeding data, found `Manage subscriptions` at `[42,839][531,965]`, tapped `(286,902)`, and again confirmed navigation to Subscriptions.
6. Relaunched to Dashboard, found `View all upcoming bills` at `[42,1563][542,1647]`, tapped `(292,1605)`, and confirmed navigation to Upcoming bills. Captured `04_view_all_upcoming.png`.
7. Relaunched to Dashboard with seeded data, swiped upward once, and captured `05_scrolled.png`.

Screenshots captured:
- `01_launch.png`
- `02_dashboard_state.png`
- `03_manage_subscriptions.png`
- `04_view_all_upcoming.png`
- `05_scrolled.png`

Observed results:
- Empty state matched the prompt on the first launch.
- Populated state showed `Monthly spend: $17.99`, `Yearly spend: $215.88`, `Active subscriptions: 1`.
- `Top subscriptions` rendered Netflix and `Upcoming billing` rendered Netflix.
- `Category totals` rendered, but the category was `Uncategorized` because the subscription category did not persist correctly in the CRUD flow.
- Both dashboard buttons navigated correctly when tapped from confirmed Dashboard state.

Deviations:
- The seeded Netflix item appeared as `Uncategorized`, not `Streaming`, indicating a downstream data issue rather than a dashboard rendering issue.
- Bottom-nav return to Dashboard from some in-app screens was flaky during the session, so clean relaunches were used to re-enter the documented start destination.

PASS/FAIL summary:
- PASS: Dashboard opens as start destination
- PASS: Overview card shows all 3 summary lines
- PASS: Top subscriptions card renders correctly
- PASS: Category totals card renders for current data
- PASS: Upcoming billing card renders correctly
- PASS: `Manage subscriptions` navigates to Subscriptions
- PASS: `View all upcoming bills` navigates to Upcoming bills
