# SmartHub – Android Assignment 2 (Java + XML)

An Android app that demonstrates the common screens found in most apps:
Splash, Login, Register, Forgot Password, Reset Password and a Dashboard.
Authentication is **simulated locally** (no backend).

## Demo credentials
| Email | Password |
|-------|----------|
| user@example.com | Pass@123 |

You can also create a new account on the Register screen (kept in memory while the app runs).

## Implemented features
- **Splash** – logo, app name and tagline, then auto-navigates to Login (2 s).
- **Login** – email + password, Login / Register buttons, Forgot Password link.
- **Register** – name, email, password, confirm password with validation.
- **Forgot Password** – accepts an email and starts a simulated recovery.
- **Reset Password** – new password + confirm password with validation.
- **Dashboard** – user info, 6 module cards (icon + text) in a grid, Logout with confirmation.

## Technical requirements covered
| Requirement | Where |
|---|---|
| Default + alternative resources | `values/strings.xml`, `values-ur/strings.xml` (Urdu), `values/colors.xml`, `values-night/colors.xml` (dark mode) |
| LinearLayout | `activity_register.xml` (and forgot/reset screens) |
| GridLayout | `activity_dashboard.xml` (2x3 module cards) |
| ConstraintLayout | `activity_splash.xml`, `activity_login.xml` |
| Text / email / password controls | `textPersonName`, `textEmailAddress`, `textPassword` (with show/hide toggle) |
| Button clicks + input validation | all Activities + `Validator.java` |
| Explicit Intents | `new Intent(A.this, B.class)` in every Activity |
| Consistent UI | shared theme `Theme.SmartHub`, same colors/buttons/fields everywhere |

## Navigation flow
```
Splash -> Login -+-> Register -> (success) -> Login
                 +-> Forgot Password -> Reset Password -> Login
                 +-> (valid login) -> Dashboard -> Logout -> Login
```

## Run
Open the folder in Android Studio (Hedgehog or newer), let Gradle sync, run on an emulator or device (API 24+).
