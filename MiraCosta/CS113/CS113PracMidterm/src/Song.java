public class Song {
    private String name;
    private int duration;

    Song(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    Song(Song other) {
        this.name = other.getName();
        this.duration = other.getDuration();
    }

    public String getName() {
        return this.name;
    }

    public int getDuration() {
        return this.duration;
    }

    public boolean setName(String name) {
        if(name != null) {
            this.name = name;
            return true;
        }

        return false;
    }

    public boolean setDuration(int duration) {
        this.duration = duration;
        return true;
    }

    @Override
    public String toString() {
        return "Name: " + name + " Duration: " + duration;
    }
}
