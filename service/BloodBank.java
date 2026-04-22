package service;

import model.BloodRequest;
import model.Donor;

import java.io.*;
import java.util.ArrayList;

public class BloodBank {

    private ArrayList<Donor> donors;
    private final String FILE_NAME = "donors.dat";

    public BloodBank() {
        loadFromFile();
    }

    // 🔹 ADD or UPDATE donor using phone as unique ID
    public boolean addOrUpdateDonor(Donor newDonor) {
        for (Donor d : donors) {
            if (d.getPhone().equals(newDonor.getPhone())) {
                // Existing donor found → reactivate
                d.setAvailable(true);
                saveToFile();
                return false; // updated, not added
            }
        }

        // New donor
        donors.add(newDonor);
        saveToFile();
        return true; // newly added
    }

    public ArrayList<Donor> getAllDonors() {
        return donors;
    }

    public ArrayList<Donor> findMatchingDonors(BloodRequest request) {
        ArrayList<Donor> matches = new ArrayList<>();

        for (Donor d : donors) {
            if (d.isAvailable()
                    && d.getBloodGroup().equalsIgnoreCase(request.getBloodGroup())
                    && d.getCity().equalsIgnoreCase(request.getCity())) {
                matches.add(d);
                if (matches.size() == request.getQuantity()) {
                    break;
                }
            }
        }
        return matches;
    }

    public void deleteDonor(int index) {
        if (index >= 0 && index < donors.size()) {
            donors.remove(index);
            saveToFile();
        }
    }

    public void saveChanges() {
        saveToFile();
    }

    // ================= FILE HANDLING =================

    private void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(donors);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            donors = new ArrayList<>();
            return;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            donors = (ArrayList<Donor>) ois.readObject();

        } catch (Exception e) {
            donors = new ArrayList<>();
        }
    }
}
