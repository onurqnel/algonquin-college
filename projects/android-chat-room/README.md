# Android Chat Room

A native Android chat app that saves messages to an on-device SQLite database and updates the list automatically when the data changes. It adapts its layout to phones and tablets.

## Features

- Send and receive messages, each with a timestamp, shown in a `RecyclerView` with separate layouts for sent and received messages
- Messages persist across app restarts (Room / SQLite)
- Tap a message to open a details view with its database ID, time and direction
- Delete the selected message from the toolbar menu, with a confirmation dialog and a Snackbar
- **Responsive layout:** on tablets (`sw600dp`) the list and the details pane sit side by side; on phones the details open as an overlay

## Tech stack

Java · Android SDK 33 (min SDK 22) · Room · ViewModel + LiveData · RecyclerView · Fragments · View Binding · Material Components · Gradle

