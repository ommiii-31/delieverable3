package ca.sheridancollege.project;
// Base class supplied in Deliverable 1.
public abstract class Player {
    private String name;
    public Player(String name) { this.name = name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public abstract void play();
}
