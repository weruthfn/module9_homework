package module9_homework;

import java.util.ArrayList;
import java.util.List;

class TV {
    private boolean isOn = false;
    private int currentChannel = 1;

    public void turnOn() {
        isOn = true;
        System.out.println("TV turned on");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("TV turned off");
    }

    public void setChannel(int channel) {
        if (isOn) {
            currentChannel = channel;
            System.out.println("TV channel set to " + channel);
        } else {
            System.out.println("TV is off, cannot change channel");
        }
    }

    public void setAudioInput() {
        if (isOn) {
            System.out.println("TV audio input set");
        }
    }
}

class AudioSystem {
    private boolean isOn = false;
    private int volume = 10;

    public void turnOn() {
        isOn = true;
        System.out.println("Audio system turned on");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Audio system turned off");
    }

    public void setVolume(int level) {
        if (isOn) {
            volume = Math.max(0, Math.min(100, level));
            System.out.println("Volume set to " + volume);
        } else {
            System.out.println("Audio system is off");
        }
    }

    public void increaseVolume(int delta) {
        setVolume(volume + delta);
    }

    public void decreaseVolume(int delta) {
        setVolume(volume - delta);
    }
}

class DVDPlayer {
    private boolean isOn = false;
    private boolean isPlaying = false;

    public void turnOn() {
        isOn = true;
        System.out.println("DVD player turned on");
    }

    public void turnOff() {
        isOn = false;
        isPlaying = false;
        System.out.println("DVD player turned off");
    }

    public void play() {
        if (isOn) {
            isPlaying = true;
            System.out.println("DVD is playing");
        } else {
            System.out.println("DVD player is off");
        }
    }

    public void pause() {
        if (isOn && isPlaying) {
            System.out.println("DVD is paused");
        } else if (isOn) {
            System.out.println("DVD is not playing");
        } else {
            System.out.println("DVD player is off");
        }
    }

    public void stop() {
        if (isOn) {
            isPlaying = false;
            System.out.println("DVD stopped");
        }
    }
}

class GameConsole {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("Game console turned on");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Game console turned off");
    }

    public void startGame(String gameName) {
        if (isOn) {
            System.out.println("Starting game: " + gameName);
        } else {
            System.out.println("Console is off, cannot start game");
        }
    }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole gameConsole;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole gameConsole) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.gameConsole = gameConsole;
    }

    public void watchMovie(String movieName) {
        System.out.println("\nStarting movie: " + movieName);
        tv.turnOn();
        audio.turnOn();
        audio.setVolume(25);
        dvd.turnOn();
        dvd.play();
        System.out.println("Movie " + movieName + " started\n");
    }

    public void turnOffAll() {
        System.out.println("\nShutting down entire system");
        dvd.turnOff();
        gameConsole.turnOff();
        audio.turnOff();
        tv.turnOff();
        System.out.println("System turned off\n");
    }

    public void startGame(String gameName) {
        System.out.println("\nStarting gaming session: " + gameName);
        tv.turnOn();
        tv.setChannel(4);
        audio.turnOn();
        audio.setVolume(30);
        gameConsole.turnOn();
        gameConsole.startGame(gameName);
        System.out.println("Game " + gameName + " started\n");
    }

    public void listenMusic() {
        System.out.println("\nActivating music listening mode");
        tv.turnOn();
        tv.setAudioInput();
        audio.turnOn();
        audio.setVolume(20);
        System.out.println("Music mode activated\n");
    }

    public void setVolume(int level) {
        System.out.println("\nAdjusting volume through facade");
        audio.setVolume(level);
    }

    public void increaseVolume(int delta) {
        System.out.println("\nIncreasing volume by " + delta);
        audio.increaseVolume(delta);
    }

    public void decreaseVolume(int delta) {
        System.out.println("\nDecreasing volume by " + delta);
        audio.decreaseVolume(delta);
    }
}

abstract class FileSystemComponent {
    protected String name;

    public FileSystemComponent(String name) {
        this.name = name;
    }

    public abstract void display(String indent);
    public abstract int getSize();

    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("This component cannot contain other components");
    }

    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("This component cannot contain other components");
    }

    public FileSystemComponent getChild(int index) {
        throw new UnsupportedOperationException("This component has no children");
    }
}

class File extends FileSystemComponent {
    private int size;

    public File(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + " KB)");
    }

    @Override
    public int getSize() {
        return size;
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    @Override
    public void add(FileSystemComponent component) {
        if (component != null) {
            children.add(component);
            System.out.println("Added to directory " + name + ": " + component.name);
        }
    }

    @Override
    public void remove(FileSystemComponent component) {
        if (component != null && children.remove(component)) {
            System.out.println("Removed from directory " + name + ": " + component.name);
        } else {
            System.out.println("Component not found in directory " + name);
        }
    }

    @Override
    public FileSystemComponent getChild(int index) {
        if (index >= 0 && index < children.size()) {
            return children.get(index);
        }
        return null;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Directory: " + name + " (size: " + getSize() + " KB)");
        for (FileSystemComponent child : children) {
            child.display(indent + "  ");
        }
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("PART 1: FACADE PATTERN - Multimedia Center");
        System.out.println("============================================================");

        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole gameConsole = new GameConsole();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audio, dvd, gameConsole);

        homeTheater.watchMovie("Test Movie");
        homeTheater.setVolume(35);

        homeTheater.startGame("Test Game");

        homeTheater.listenMusic();
        homeTheater.increaseVolume(10);
        homeTheater.decreaseVolume(5);

        homeTheater.turnOffAll();

        System.out.println("\n============================================================");
        System.out.println("PART 2: COMPOSITE PATTERN - File System");
        System.out.println("============================================================");

        Directory root = new Directory("Root");

        Directory documents = new Directory("Documents");
        File file1 = new File("document1.docx", 2048);
        File file2 = new File("document2.pdf", 512);
        documents.add(file1);
        documents.add(file2);

        Directory music = new Directory("Music");
        File song1 = new File("song1.mp3", 4096);
        File song2 = new File("song2.mp3", 3584);
        music.add(song1);
        music.add(song2);

        Directory videos = new Directory("Videos");
        Directory movies = new Directory("Movies");
        File movie1 = new File("movie1.mp4", 102400);
        File movie2 = new File("movie2.avi", 81920);
        movies.add(movie1);
        movies.add(movie2);
        videos.add(movies);

        File configFile = new File("config.ini", 1);

        root.add(documents);
        root.add(music);
        root.add(videos);
        root.add(configFile);

        System.out.println("\n--- Testing component removal ---");
        root.remove(configFile);
        root.remove(configFile);

        System.out.println("\n--- File system structure ---");
        root.display("");

        System.out.println("\n--- Size information ---");
        System.out.println("Documents size: " + documents.getSize() + " KB");
        System.out.println("Music size: " + music.getSize() + " KB");
        System.out.println("Videos size: " + videos.getSize() + " KB");
        System.out.println("Root total size: " + root.getSize() + " KB");

        System.out.println("\n--- Access by index ---");
        FileSystemComponent firstChild = root.getChild(0);
        if (firstChild != null) {
            System.out.println("First element in root: " + firstChild.name);
        }

        System.out.println("\nProgram completed successfully!");
    }
}
