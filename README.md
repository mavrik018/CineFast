<img src="docs/readme/hero.png" width="100%" alt="CineFast: pick a film, choose your seats and add snacks. Shown with screens from the Android app.">

# CineFast

A native Android app for booking cinema tickets: choose a film, pick your seats, add snacks and keep your bookings in one place. I built it in Java as a university project.

## What it does

- **Browse films** in Now Showing and Coming Soon tabs, with trailers.
- **Pick seats** on a seat map that marks which ones are free, selected or taken.
- **Add snacks** and watch the total update as you change quantities.
- **Check the ticket summary** before you confirm.
- **See or cancel bookings** from the menu. Past bookings can't be cancelled.
- **Sign up and sign in** by email, with a "remember me" option.

<p>
  <img src="docs/screens/1-films.png" width="24%" alt="Now Showing list with four films, each with Trailer and Book Seats buttons">
  <img src="docs/screens/2-seats.png" width="24%" alt="Seat map with taken seats in red and two selected seats in green">
  <img src="docs/screens/3-snacks.png" width="24%" alt="Snack menu with quantity buttons and a grand total of 43.97 dollars">
  <img src="docs/screens/4-summary.png" width="24%" alt="Ticket summary listing seats, snacks and the total">
</p>

## How it works

One main activity hosts the booking flow as a set of fragments, and each step passes its choices to the next.

```mermaid
flowchart LR
  A[Films] --> B[Seat map]
  B --> C[Snacks]
  B --> D[Ticket summary]
  C --> D
  D --> E[My bookings]
```

| Data | Where it lives |
| :-- | :-- |
| Accounts | Firebase Authentication |
| Bookings | Firebase Realtime Database |
| Snack menu | SQLite on the phone |
| Film list | `movies.json` in the app |
| Sign-in choice | SharedPreferences |

## Run it

You need Android Studio with Android SDK 36, and a device or emulator on Android 7.0 or newer.

1. Clone the repo and open it in Android Studio.
2. Create a Firebase project with an Android app named `com.example.cinefast`.
3. Turn on email and password sign-in, and create a Realtime Database.
4. Replace `app/google-services.json` with the file from your project.
5. Press Run.

To build from a terminal instead:

```bash
./gradlew assembleDebug
```

## Known limits

- Taken seats are remembered on the phone until the app closes. They aren't shared between users.
- No payment is taken. Confirming a ticket only saves the booking.
- The film list is fixed and ships with the app.
