Rerunnable steps:
1. Launch the app. Check that Dashboard is the first screen and the four cards are visible.
2. If testing empty state, clear app data first. Check for the three empty-state strings on Top subscriptions, Category totals, and Upcoming billing.
3. Tap `Manage subscriptions`. Check that the Subscriptions screen opens.
4. Return to Dashboard and tap `View all upcoming bills`. Check that Upcoming bills opens.
5. Seed at least one subscription through the UI, relaunch to Dashboard, and check Overview values plus populated Top subscriptions and Upcoming billing content.
6. Scroll once and confirm content remains stable.

PASS/FAIL checklist:
- [ ] Dashboard is the start destination
- [ ] Overview shows Monthly spend, Yearly spend, and Active subscriptions
- [ ] Top subscriptions renders the correct empty or populated state
- [ ] Category totals renders the correct empty or populated state
- [ ] Upcoming billing renders the correct empty or populated state
- [ ] `Manage subscriptions` navigates to Subscriptions
- [ ] `View all upcoming bills` navigates to Upcoming bills
