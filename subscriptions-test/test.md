Rerunnable steps:
1. Open Subscriptions and verify title, search field, category filter, sort field, and add FAB.
2. Add `Netflix` with amount `15.99`, category `Streaming`, next billing date `2026-03-20`, then save. Check the saved row text.
3. Add `Spotify` with amount `9.99`, category `Music`, next billing date `2026-03-25`, then save. Check both rows.
4. Edit Netflix amount to `17.99`. Check the updated value in the list.
5. Open Add subscription and save with blank required fields. Check for a visible validation error.
6. Search for `net`, then `OTI`. Check that search is substring and case-insensitive.
7. Use Category filter to isolate one category, then return to `All categories`.
8. Sort by `Amount`, then `Name`. Check row order after each selection.
9. Delete Spotify. Check that only Netflix remains.

PASS/FAIL checklist:
- [ ] Screen controls render correctly
- [ ] First add saves with the expected category and date
- [ ] Second add saves with the expected category and date
- [ ] Edit updates amount in the list
- [ ] Blank required fields surface visible validation feedback
- [ ] Search is substring and case-insensitive
- [ ] Category filter options match saved categories and filter correctly
- [ ] Amount sort is descending
- [ ] Name sort is alphabetical
- [ ] Delete removes the selected subscription
