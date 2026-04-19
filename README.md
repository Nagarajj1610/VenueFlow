# VenueFlow — Event Management Super-App

VenueFlow is a production-grade Android application built for large-scale sporting venues. This project was developed for the **Google Prompt War Hackathon**.

## Architecture
The project follows **Clean Architecture** principles with a **Multi-Module** structure:
- `:app`: Shell and Navigation.
- `:core:network`: API clients (Gemini AI, Retrofit).
- `:core:data`: Repositories and Firebase (Auth, Firestore).
- `:core:domain`: Pure business logic, models, and interfaces.
- `:core:ui`: Material 3 Design System and shared components.
- `:feature:*`: Role-specific UI features (Attendee, Staff, Vendor, Admin).

## Google Services Integrated
- **Firebase Auth**: Role-based access control via custom claims.
- **Cloud Firestore**: Real-time event data and crowd tracking.
- **Firebase Cloud Functions**: Backend logic for exit batching and role assignment.
- **Gemini 1.5 Flash**: Context-aware AI assistant.
- **FCM**: Real-time push notifications.
- **Google Wallet**: Digital ticket integration.
- **ML Kit**: QR ticket scanning.

## Setup
1. Open the project in **Android Studio (Iguana or later)**.
2. Add your `google-services.json` to the `app/` directory.
3. Configure your Gemini API key in `core:network/NetworkModule.kt`.
4. Deploy Cloud Functions using `firebase deploy --only functions`.
5. Apply Firestore rules from `firestore.rules`.

---
*Created for Google Prompt War Hackathon*
