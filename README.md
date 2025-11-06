# Chargeback - What I've Done So Far

## Setup
Using Kotlin 2.0.21 with Jetpack Compose (BOM 2024.09.00), Material 3, targeting SDK 36, min SDK 24. Built with Gradle + Kotlin DSL.

## What's Done

### Screens
- Intro screen that goes to home when you click next
- Home screen with top bar, bottom nav, and a search FAB

### Components
- SubscriptionCard - card with colored top section, offset image, "2D" text, shows name and price
- SpendingGraph - graph comparing current vs previous period spending
- SpendingGraphCard - card showing the spending graph
- SummaryCard - cards for showing metrics

### Models
- Subscription model (id, name, amount, colors, image, etc.)

### Navigation
- Navigation from intro to home screen

### Styling
- Material 3 theme with custom colors and spacing
