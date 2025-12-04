package com.university.model;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DatabaseService {


    private ArrayList<User> userList;
    private ArrayList<Course> courseList;
    private ArrayList<RoutineSlot> routineList;


    private static final String USER_FILE = "users.dat";
    private static final String COURSE_FILE = "courses.dat";
    private static final String ROUTINE_FILE = "routines.dat";

    public DatabaseService() {

        this.userList = loadData(USER_FILE);
        this.courseList = loadData(COURSE_FILE);
        this.routineList = loadData(ROUTINE_FILE);


        if (userList == null) userList = new ArrayList<>();
        if (courseList == null) courseList = new ArrayList<>();
        if (routineList == null) routineList = new ArrayList<>();
    }

    // --- Getters ---
    public ArrayList<User> getUserList() { return userList; }
    public ArrayList<Course> getCourseList() { return courseList; }
    public ArrayList<RoutineSlot> getRoutineList() { return routineList; }

    // --- Statistics ---

    public Map<String, Integer> getStudentCountsByBatch() {
        Map<String, Integer> batchCounts = new HashMap<>();
        for (User user : userList) {
            if (user instanceof Student) {
                Student student = (Student) user;
                String batch = student.getBatch();
                batchCounts.put(batch, batchCounts.getOrDefault(batch, 0) + 1);
            }
        }
        return batchCounts;
    }

    // --- Add Methods ---

    public boolean addUser(User user) {
        for (User u : userList) {
            if (u.getUserId().equals(user.getUserId())) {
                return false;
            }
        }
        userList.add(user);
        saveData(userList, USER_FILE);
        return true;
    }

    public void addCourse(Course course) {
        courseList.add(course);
        saveData(courseList, COURSE_FILE);
    }

    public void addRoutineSlot(RoutineSlot slot) {
        routineList.add(slot);
        saveData(routineList, ROUTINE_FILE);
    }

    // --- Generic Save/Load Helpers ---


    private <T> void saveData(ArrayList<T> list, String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(list);
            System.out.println("Saved data to: " + fileName);
        } catch (IOException e) {
            System.err.println("Error saving " + fileName + ": " + e.getMessage());
        }
    }


    private <T> ArrayList<T> loadData(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (ArrayList<T>) ois.readObject();
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}