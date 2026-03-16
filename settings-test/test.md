Rerunnable steps:
1. Open Settings and verify the four fields are visible.
2. Change Currency symbol to a testable value and navigate to Dashboard. Check that money displays update, then restore the original value.
3. Open Reminder timing. Check that the menu contains `Same day`, `1 day before`, and `3 days before`. Select one option, navigate away and back, and confirm persistence.
4. Edit Default categories, then open Add subscription and inspect the Category helper text.
5. Open Theme placeholder. Check that `System`, `Light`, and `Dark` are present. Select one, navigate away and back, and confirm persistence.

PASS/FAIL checklist:
- [ ] Settings opens from bottom nav
- [ ] Currency symbol updates and restores cleanly
- [ ] Reminder timing menu contains the expected options
- [ ] Reminder timing persists after navigation
- [ ] Default categories update without corruption
- [ ] Category helper text reflects updated defaults
- [ ] Theme placeholder menu contains System/Light/Dark
- [ ] Theme placeholder persists after navigation
