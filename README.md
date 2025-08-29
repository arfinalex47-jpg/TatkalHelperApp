Tatkal Helper - Starter Android Project
=====================================

What's included:
- Kotlin + Jetpack Compose (Material3)
- Room DB with Passenger and Reminder tables
- Simple Compose UI: Home, Passenger list (with Add dialog), Reminders (add via TimePicker)
- AlarmManager-based scheduling that triggers a BroadcastReceiver -> system Notification with sound+vibration
- Demo passenger inserted on first run

How to use:
1. Download the ZIP and open in Android Studio (prefer Arctic Fox or later).
2. Build & run on a real device (notifications & alarms behave best on a real device).
3. Grant Notification permission if required (Android 13+).
4. Go to Reminders -> Add Reminder -> pick a time.
5. At the scheduled time a notification will appear (title, passenger count) with sound + vibration.
6. Tap notification to open the app.

Notes & caveats:
- This is a starter/demo project. For production:
  - Remove allowMainThreadQueries and use proper coroutine + repository patterns.
  - Use WorkManager if you need persisted, reliable background work across reboots.
  - Handle device reboot to reschedule alarms (BOOT_COMPLETED broadcast & permission).
  - Respect IRCTC ToS: this app is a helper only and does not automate booking.
