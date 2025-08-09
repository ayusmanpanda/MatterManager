import java.io.*;
import java.util.*;

public class MatterManager {
    private final Map<String, Matter> matters = new HashMap<>();
    private static final String SOLID_FILE = "solid_matter.txt";

    public MatterManager() {
        loadSolidMatters();
    }

    public void addMatter(String name) {
        if (!matters.containsKey(name)) {
            Matter m = new Matter(name);
            matters.put(name, m);
        }
    }

    public void deleteMatter(String name) {
        matters.remove(name);
    }

    public boolean changeState(String name) {
        Matter m = matters.get(name);
        if (m != null && m.changeState()) {
            if ("solid".equals(m.getState())) {
                persistSolid(m);
                matters.remove(name); // Remove from memory
            }
            return true;
        }
        return false;
    }

    public void showMatters() {
        for (Matter m : matters.values()) {
            System.out.println(m.getName() + " -> " + m.getState());
        }
    }

    public void summary() {
        int gas = 0, liquid = 0, solid = 0;
        for (Matter m : matters.values()) {
            switch (m.getState()) {
                case "gas": gas++; break;
                case "liquid": liquid++; break;
            }
        }
        solid = loadSolidCount();

        System.out.println("Gas: " + gas);
        System.out.println("Liquid: " + liquid);
        System.out.println("Solid: " + solid);
    }

    private void persistSolid(Matter matter) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SOLID_FILE, true))) {
            writer.write(matter.getName() + "\n");
        } catch (IOException e) {
            System.out.println("Error persisting solid matter: " + e.getMessage());
        }
    }

    private void loadSolidMatters() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SOLID_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matter m = new Matter(line);
                m.changeState(); // gas -> liquid
                m.changeState(); // liquid -> solid
                matters.put(m.getName(), m);
            }
        } catch (FileNotFoundException e) {
            // No solids persisted yet
        } catch (IOException e) {
            System.out.println("Error loading solid matters: " + e.getMessage());
        }
    }

    private int loadSolidCount() {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(SOLID_FILE))) {
            while (reader.readLine() != null) count++;
        } catch (IOException ignored) {}
        return count;
    }
}
