public class Arrangement {

    public int id;
    public String name;
    public String location;
    public String organizer;
    public String type;
    public long arrangementTime;

    public Arrangement(int id,
                       String name,
                       String location,
                       String organizer,
                       String type,
                       long arrangementTime) {

        this.id = id;
        this.name = name;
        this.location = location;
        this.organizer = organizer;
        this.type = type;
        this.arrangementTime = arrangementTime;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getOrganizer() { return organizer; }
    public String getType() { return type; }
    public long getArrangementTime() { return arrangementTime; }

    public String toString () {
        return "Arrangement: " + id + ", Name: " + name + ", Location: " + location + ", Organizer: " + organizer + ", Type: " + type + ", ArrangementTime: " + arrangementTime;
    }

}