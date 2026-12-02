# Android Chat Room

A native Android chat app that saves messages to an on-device SQLite database and updates the list automatically when the data changes. It adapts its layout to phones and tablets.

> Individual project for CST2335 Mobile Graphical Interface Programming (Summer 2023).

## Features

- Send and receive messages, each with a timestamp, shown in a `RecyclerView` with separate layouts for sent and received messages
- Messages persist across app restarts (Room / SQLite)
- Tap a message to open a details view with its database ID, time and direction
- Delete the selected message from the toolbar menu, with a confirmation dialog and a Snackbar
- **Responsive layout:** on tablets (`sw600dp`) the list and the details pane sit side by side; on phones the details open as an overlay

## Tech stack

Java · Android SDK 33 (min SDK 22) · Room · ViewModel + LiveData · RecyclerView · Fragments · View Binding · Material Components · Gradle

## Key technical decisions

- **Reactive UI from the database.** The DAO returns `LiveData<List<ChatMessage>>` ([`ChatMessageDAO`](app/src/main/java/algonquin/cst2335/onel0001/ChatMessageDAO.java)), so the list updates itself after every insert or delete. There is no manual refresh code.
- **Database writes run off the UI thread** on a background `Executor`; only the UI update returns to the main thread ([`ChatRoom`](app/src/main/java/algonquin/cst2335/onel0001/ChatRoom.java)).
- **The selected message lives in a `ViewModel`** ([`ChatRoomViewModel`](app/src/main/java/algonquin/cst2335/onel0001/ChatRoomViewModel.java)), so the selection survives screen rotation.
- **One activity, two layouts.** The same `ChatRoom` activity loads [`layout/`](app/src/main/res/layout/) or [`layout-sw600dp/`](app/src/main/res/layout-sw600dp/) depending on screen width, and the details `Fragment` is reused in both.

## Run it

Prerequisites: JDK 17 and the Android SDK (or open the folder in Android Studio).

```bash
./gradlew assembleDebug          # build the APK
./gradlew installDebug           # install on a running emulator or device
```

## Project layout

```text
app/src/main/java/algonquin/cst2335/onel0001/
  ChatRoom.java                 launcher activity, RecyclerView adapter, menu actions
  ChatMessage.java              Room entity
  ChatMessageDAO.java           queries (LiveData), insert, delete
  MessageDatabase.java          Room database
  ChatRoomViewModel.java        selected-message state
  MessageDetailsFragment.java   details pane
```
