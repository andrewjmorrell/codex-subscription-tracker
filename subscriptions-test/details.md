Device: emulator-5554
Start state: Began from a `pm clear` run, then seeded data entirely through the UI.

Steps taken:
1. Opened Subscriptions from Dashboard `Manage subscriptions` and verified controls in the UI dump.
2. Used FAB bounds `[891,1458][1038,1605]`, tapped center `(965,1531)` to open Add subscription.
3. First add flow:
   - Name field `[53,244][1027,412]`, tapped `(540,328)`, entered `Netflix`
   - Amount `[53,454][1027,622]`, tapped `(540,538)`, entered `15.99`
   - Next billing date `[53,1179][1027,1400]`, tapped `(540,1288)`, cleared existing value with repeated BACKSPACE, entered `2026-03-20`
   - Scrolled once
   - Notes `[53,900][1027,1179]`, tapped `(540,1040)`, entered `primary video plan`
   - Save button `[53,1521][1027,1626]`, tapped `(540,1574)`
   - Captured `04_after_first_save.png`
4. Second add flow:
   - Opened Add subscription again from `(965,1531)`
   - Entered `Spotify`, `9.99`, attempted to replace Category with `Music`, changed next billing date to `2026-03-25`, entered notes `family plan`, and saved.
   - Captured `05_after_second_save.png`
5. Edit flow:
   - Opened Netflix edit icon at `[829,794][955,920]`, tapped `(892,857)`
   - Verified `Edit subscription`
   - Amount field tapped at `(540,538)`, cleared, entered `17.99`
   - Scrolled and saved at `(540,1574)`
   - Captured `06_edit_screen.png` and `07_after_edit.png`
6. Validation flow:
   - Opened Add subscription, scrolled to save, tapped `(540,1574)` with blank required fields
   - Captured `08_validation.png`
7. Search flow:
   - Search field `[0,181][1080,349]`, tapped `(540,265)`, entered `net`
   - Captured `09_search_net.png`
   - Cleared search, entered `OTI`
   - Captured `10_search_oti.png`
8. Category filter flow:
   - Filter field `[0,381][1080,549]`, tapped `(540,465)`
   - Filter menu contained `All categories`, `MusicStreaming`, `Uncategorized`
   - Selected `Uncategorized` at `[0,822][332,948]`, tapped `(166,885)`
   - Captured `11_category_filter_menu.png` and `12_filtered_streaming.png`
9. Sort flow:
   - Sort field `[0,581][1080,749]`, tapped `(540,665)`
   - Selected `Amount` at `[0,896][329,1022]`, center `(164,959)`, captured `13_sorted_amount.png`
   - Reopened sort and selected `Name` at `[0,770][329,896]`, center `(164,833)`, captured `14_sorted_name.png`
10. Delete flow:
   - Spotify delete icon `[955,975][1080,1101]`, tapped `(1018,1038)`
   - Captured `15_after_delete.png`

Screenshots captured:
- `01_subscriptions_screen.png`
- `02_initial_state.png`
- `03_add_form_empty.png`
- `04_after_first_save.png`
- `05_after_second_save.png`
- `06_edit_screen.png`
- `07_after_edit.png`
- `08_validation.png`
- `09_search_net.png`
- `10_search_oti.png`
- `11_category_filter_menu.png`
- `12_filtered_streaming.png`
- `13_sorted_amount.png`
- `14_sorted_name.png`
- `15_after_delete.png`

Observed results:
- Screen title, search field, category filter, sort field, and add FAB were present.
- Add, edit, search, sort, and delete interactions all worked at a basic level.
- Search was substring and case-insensitive: `net` matched Netflix and `OTI` matched Spotify.
- Amount sort placed `$17.99` before `$9.99`; Name sort listed Netflix before Spotify.

Deviations:
- Netflix saved as `Uncategorized • Mar 20, 2026` even though the form showed Category `Streaming`.
- Spotify saved as `MusicStreaming • Mar 25, 2026`, indicating category text corruption while editing the freeform field.
- Category filter did not offer the expected `Streaming` option because category persistence was wrong.
- Tapping `Save subscription` on a blank form did not expose a visible validation error in the captured state.

Exact validation error text:
- None visible in the captured UI after saving a blank form.

PASS/FAIL summary:
- PASS: Subscriptions screen loads from bottom nav / dashboard navigation
- PASS: List controls render correctly
- PASS: Add subscription works
- PASS: Edit subscription works
- FAIL: Validation blocks empty required data with visible error messaging
- PASS: Search is substring and case-insensitive
- FAIL: Category filter works as specified
- PASS: Sort works for Amount and Name
- PASS: Delete works
