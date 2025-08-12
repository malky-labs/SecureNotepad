# QA Test Plan

## Encryption
- Create note, close app, reopen and verify data persists encrypted.
- Attempt opening database file externally to ensure ciphertext.

## OCR
- Use camera/import image; recognized text should populate note editor.

## Ads
- Debug build: confirm test banner displays.
- Release build: confirm real banner and interstitial after several saves.
- Rewarded ad unlocks premium demo for 24h.

## Onboarding
- Launch fresh install; onboarding slides appear and dismiss correctly.

## UI
- Switch between light/dark theme, Arabic/English language and verify layout adapts (RTL).
