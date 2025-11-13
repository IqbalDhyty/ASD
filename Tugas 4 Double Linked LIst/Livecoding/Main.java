import java.util.*;

// Class to represent each song in the playlist
class Song {
    String title;
    Song next;
    Song prev;

    public Song(String title) {
        this.title = title;
        this.next = null;
        this.prev = null;
    }
}

// Class to manage the playlist using a Doubly Linked List
class Playlist {
    private Song head;
    private Song tail;

    public Playlist() {
        head = null;
        tail = null;
    }

    /**
     * Adds a new song to the end of the playlist.
     * @param title The title of the song to add.
     */
    public void addSong(String title) {
        Song newSong = new Song(title);
        if (head == null) {
            // If the playlist is empty, the new song is both the head and the tail
            head = newSong;
            tail = newSong;
        } else {
            // Otherwise, link the new song to the end of the list
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong; // Update the tail to be the new song
        }
    }

    /**
     * Prints all songs from the beginning to the end.
     */
    public void playForward() {
        if (head == null) {
            System.out.println("EMPTY");
            return;
        }
        Song current = head;
        while (current != null) {
            System.out.print(current.title);
            if (current.next != null) {
                System.out.print(" - ");
            }
            current = current.next;
        }
        System.out.println();
    }

    /**
     * Prints all songs from the end to the beginning.
     */
    public void playBackward() {
        if (tail == null) {
            System.out.println("EMPTY");
            return;
        }
        Song current = tail;
        while (current != null) {
            System.out.print(current.title);
            if (current.prev != null) {
                System.out.print(" - ");
            }
            current = current.prev;
        }
        System.out.println();
    }

    /**
     * Deletes a song with the specified title from the playlist.
     * @param title The title of the song to delete.
     */
    public void deleteSong(String title) {
        Song current = head;
        // Find the song to be deleted
        while (current != null && !current.title.equals(title)) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("NOT_FOUND");
            return;
        }

        // Case 1: Deleting the only node
        if (current == head && current == tail) {
            head = null;
            tail = null;
        }
        // Case 2: Deleting the head node
        else if (current == head) {
            head = head.next;
            head.prev = null;
        }
        // Case 3: Deleting the tail node
        else if (current == tail) {
            tail = tail.prev;
            tail.next = null;
        }
        // Case 4: Deleting a node from the middle
        else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        System.out.println(title + " DELETED");
    }

    /**
     * Reverses the order of the entire playlist.
     */
    public void shuffle() {
        if (head == null || head.next == null) {
            return; // No need to shuffle if the list is empty or has only one song
        }

        Song temp = null;
        Song current = head;

        // Swap the 'next' and 'prev' pointers for every song in the list
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // Move to the next node in the original list
        }

        // Swap the head and tail pointers to complete the reversal
        temp = head;
        head = tail;
        tail = temp;
    }
}

// Main class to run the program and handle user input
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playlist playlist = new Playlist();

        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();
            if (input.equals("")) continue;

            String[] parts = input.split(" ", 2);
            String command = parts[0];

            switch (command) {
                case "ADD":
                    if (parts.length > 1) {
                        playlist.addSong(parts[1]);
                    }
                    break;
                case "PLAY_FORWARD":
                    playlist.playForward();
                    break;
                case "PLAY_BACKWARD":
                    playlist.playBackward();
                    break;
                case "DELETE":
                     if (parts.length > 1) {
                        playlist.deleteSong(parts[1]);
                    }
                    break;
                case "SHUFFLE":
                    playlist.shuffle();
                    break;
                case "EXIT":
                    System.out.println("Program selesai");
                    sc.close();
                    return; // Exit the program
            }
        }
        sc.close();
    }
}