package com.example.smarthub;

/** One course record stored in the SQLite database. */
public class Course {
    private final long id;
    private final String name;
    private final String teacher;
    private final int credits;
    private final boolean done;

    public Course(long id, String name, String teacher, int credits, boolean done) {
        this.id = id;
        this.name = name;
        this.teacher = teacher;
        this.credits = credits;
        this.done = done;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getTeacher() { return teacher; }
    public int getCredits() { return credits; }
    public boolean isDone() { return done; }
}
