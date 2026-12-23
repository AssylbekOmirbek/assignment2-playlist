public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal cases
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist keeps valid fields and formats toString",
                aru.getName().equals("Aru Nova")
                        && aru.getGenre().equals("pop")
                        && aru.getDebutYear() == 2018
                        && aru.isActiveIn(2025)
                        && !aru.isActiveIn(2017)
                        && aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song track = new Song("Night Drive", aru, 185);
        track.play();
        track.play();
        boolean firstLike = track.like();
        check("song counts plays, likes, likeRate and formats duration",
                track.getTitle().equals("Night Drive")
                        && track.getArtist() == aru
                        && track.getSeconds() == 185
                        && track.getPlays() == 2
                        && firstLike && track.getLikes() == 1
                        && Math.abs(track.likeRate() - 0.5) < 0.0001
                        && track.duration().equals("3:05"));

        Song s1 = new Song("One", aru, 120);
        Song s2 = new Song("Two", aru, 180);
        Song s3 = new Song("Three", aru, 95);
        Playlist mix = new Playlist("Mix", 5);
        mix.add(s1);
        mix.add(s2);
        mix.add(s3);
        mix.playAll();
        s2.play();
        check("playlist adds songs, sums totalSeconds and finds mostPlayed",
                mix.getCount() == 3 && mix.getCapacity() == 5
                        && mix.totalSeconds() == 395
                        && s1.getPlays() == 1 && s2.getPlays() == 2 && s3.getPlays() == 1
                        && mix.mostPlayed() == s2);

        Playlist second = new Playlist("Second", 3);
        second.add(s1);
        second.playAll();
        check("shared song has same plays in both playlists",
                mix.get(0) == second.get(0) && mix.get(0).getPlays() == 2 && second.get(0).getPlays() == 2);

        boolean moved = mix.moveUp(2);
        Song removed = mix.remove(0);
        check("moveUp swaps with previous and remove shifts remaining songs left",
                moved && removed == s1 && mix.getCount() == 2
                        && mix.get(0) == s3 && mix.get(1) == s2 && mix.get(2) == null);

        // boundary cases
        Artist oldest = new Artist("Old", "jazz", 1900);
        Artist newest = new Artist("New", "pop", 2026);
        Artist tooOld = new Artist("Old2", "jazz", 1899);
        Artist future = new Artist("Fut", "pop", 2027);
        check("artist debutYear boundaries 1900 and 2026",
                oldest.getDebutYear() == 1900 && oldest.isActiveIn(1900)
                        && newest.getDebutYear() == 2026 && newest.isActiveIn(2026)
                        && tooOld.getDebutYear() == 0 && future.getDebutYear() == 0);

        Song shortest = new Song("Short", aru, 1);
        Song longest = new Song("Long", aru, 3600);
        shortest.play();
        boolean okLike = shortest.like();
        boolean extraLike = shortest.like();
        check("song duration boundaries 1..3600 and at most one like per play",
                shortest.duration().equals("0:01") && longest.duration().equals("60:00")
                        && okLike && !extraLike && shortest.getLikes() == 1);

        Playlist minCap = new Playlist("Small", 0);
        Playlist maxCap = new Playlist("Huge", 250);
        boolean addedOne = minCap.add(s1);
        boolean addedFull = minCap.add(s2);
        check("playlist capacity clamps to 1..100 and rejects add when full",
                minCap.getCapacity() == 1 && maxCap.getCapacity() == 100
                        && addedOne && !addedFull && minCap.getCount() == 1);

        Playlist tieList = new Playlist("Tie", 4);
        Song a = new Song("A", aru, 100);
        Song b = new Song("B", aru, 100);
        tieList.add(a);
        tieList.add(b);
        tieList.playAll();
        Playlist empty = new Playlist("Empty", 3);
        check("mostPlayed picks first on tie and returns null when empty",
                tieList.mostPlayed() == a && empty.mostPlayed() == null && empty.totalSeconds() == 0);

        boolean badMove0 = tieList.moveUp(0);
        boolean badMoveEnd = tieList.moveUp(2);
        Song removedLast = tieList.remove(1);
        check("moveUp rejects index 0 or out of range, remove handles last element",
                !badMove0 && !badMoveEnd && removedLast == b
                        && tieList.getCount() == 1 && tieList.get(1) == null);

        // invalid cases
        Artist unknown = new Artist("   ", null, 1800);
        check("artist handles blank/null fields and unknown debut year",
                unknown.getName().equals("Unknown artist")
                        && unknown.getGenre().equals("other")
                        && unknown.getDebutYear() == 0
                        && !unknown.isActiveIn(2020)
                        && unknown.toString().equals("Unknown artist (other)"));

        Song badSong = new Song(" ", null, 4000);
        Song zeroLen = new Song("Zero", aru, 0);
        check("song handles bad title, null artist and invalid length",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0 && badSong.duration().equals("-:--")
                        && zeroLen.getSeconds() == 0 && zeroLen.duration().equals("-:--"));

        check("song with zero plays rejects like and has likeRate 0.0",
                !badSong.like() && badSong.getLikes() == 0 && badSong.likeRate() == 0.0);

        Playlist badList = new Playlist("", -3);
        Playlist dupList = new Playlist("Dup", 3);
        dupList.add(s1);
        check("playlist handles blank name, rejects null, duplicates and bad indexes",
                badList.getName().equals("New playlist") && badList.getCapacity() == 1
                        && !dupList.add(null) && !dupList.add(s1) && dupList.getCount() == 1
                        && dupList.get(-1) == null && dupList.get(1) == null
                        && dupList.remove(-1) == null && dupList.remove(1) == null);

        // defensive copy check
        Playlist copyTest = new Playlist("Copy", 4);
        copyTest.add(s1);
        copyTest.add(s2);
        Song[] arr = copyTest.getSongs();
        arr[0] = null;
        arr[1] = s3;
        check("getSongs returns a copy that does not change the playlist",
                arr.length == 2 && copyTest.get(0) == s1 && copyTest.get(1) == s2);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
