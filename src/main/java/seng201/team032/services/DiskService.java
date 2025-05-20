package seng201.team032.services;

import java.io.*;

/**
 * Facilitates reading and writing Serializable objects to and from disk
 */
public abstract class DiskService {
    /**
     * Reads an object from disk
     * @param filename The path to read the object from
     * @return The deserialized object
     */
    public static DiskService readFromDisk(String filename) {
        try (FileInputStream fstream = new FileInputStream(
                filename); ObjectInputStream objReader = new ObjectInputStream(fstream)) {
            return (DiskService) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Writes an object to disk
     * @param filename The path to write the object to
     */
    public void writeToDisk(String filename) {
        try (FileOutputStream fstream = new FileOutputStream(
                filename); ObjectOutputStream ostream = new ObjectOutputStream(fstream)) {
            ostream.writeObject(this);
            ostream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
