public class Main {
    public static void main(String[] args) {
        Artist moldanazar = new Artist("Moldanazar", "synth-pop", 2013);
        Artist weeknd = new Artist("The Weeknd", "pop", 2010);
        System.out.println("Artists: " + moldanazar + " | " + weeknd);

        Artist badArtist = new Artist("   ", "", 1850);
        Song badSong = new Song(null, null, -15);
        System.out.println("Invalid artist -> " + badArtist);
        System.out.println("Invalid song   -> " + badSong);
        System.out.println();

        Song s1 = new Song("Akpen Birge", moldanazar, 215);
        Song s2 = new Song("Assylbek", moldanazar, 185);
        Song s3 = new Song("Blinding Lights", weeknd, 200);
        Song s4 = new Song("Starboy", weeknd, 230);

        Playlist chill = new Playlist("Evening Chill", 5);
        chill.add(s1);
        chill.add(s2);
        chill.add(s3);

        Playlist road = new Playlist("Road Trip", 5);
        road.add(s2);
        road.add(s4);

        chill.playAll();
        chill.playAll();
        road.playAll();

        s1.like();
        s2.like();
        s2.like();
        s3.like();

        chill.printReport();
        System.out.println();
        road.printReport();
        System.out.println();

        System.out.println("Shared song plays in Evening Chill: " + chill.get(1).getPlays());
        System.out.println("Shared song plays in Road Trip: " + road.get(0).getPlays());
        System.out.println("Same Song object: " + (chill.get(1) == road.get(0)));
        System.out.println();

        System.out.println("Most played in Evening Chill: " + chill.mostPlayed());
        chill.moveUp(2);
        Song removed = chill.remove(0);
        System.out.println("Moved index 2 up, removed: " + removed.getTitle());
        chill.printReport();
        System.out.println();

        Song[] copy = chill.getSongs();
        copy[0] = null;
        System.out.println("After setting copy[0] = null, chill.get(0) is still:");
        System.out.println("  " + chill.get(0));
    }
}
