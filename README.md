# Assignment 2: Playlist

## 1. What the program does

This project models the core of a music app using three classes: `Artist`, `Song`, and `Playlist`. An `Artist` stores a name, genre, and debut year and cannot be modified after it is created. A `Song` belongs to one `Artist` and tracks its length, play count, and likes, keeping likes from going higher than plays. `Playlist` stores songs in a fixed-size array and supports adding, removing, moving songs up, playing the whole list, and sharing the same `Song` object across multiple playlists.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Run from the `assignment2-playlist` directory with Java 17 or newer:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

`Main` output:

![Main output](docs/screenshots/main-output.png)

`LabTests` output:

![LabTests output](docs/screenshots/tests-output.png)

## 3. Questions and reflection

`getArtist()` can return the `Artist` object directly because `Artist` is immutable. Every field inside `Artist` is `private final` and there are no setters, so outside code can read the artist's fields without being able to change anything on it. `getSongs()` has to return a new array because arrays in Java are mutable even if the field holding the array is `final`. If `Playlist` handed out its internal `songs` array, external code could set `arr[0] = null` or drop in a duplicate song without updating `count`. Returning a fresh array of length `count` lets callers read the songs without messing up the playlist's internal array or `count`.

The link between `Playlist` and `Song` is an aggregation because a `Song` exists independently from any `Playlist`. Songs are created on their own and can sit in more than one playlist at the same time. Removing a song from a playlist (or getting rid of the playlist altogether) still leaves the `Song` object intact.

While writing `remove(int index)` in `Playlist`, I first shifted the remaining songs with `for (int i = index; i < count; i++)` and `songs[i] = songs[i + 1]`. It looked fine on playlists that still had empty slots at the end because `songs[count]` happened to be `null`. Once I tested removing a song from a full playlist, `i + 1` hit `songs.length` and threw an `ArrayIndexOutOfBoundsException`. I fixed it by looping only up to `count - 1`, decrementing `count`, and then setting `songs[count] = null`.

## 4. AI use

AI was used to double-check edge cases from the assignment specification, help lay out the UML diagram, and review the README wording. AI code completion in the IDE was turned off.
