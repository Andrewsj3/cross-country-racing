package seng201.team032.services;

import java.io.*;

/**
 * Facilitates reading and writing Serializable objects to and from disk
 */
public class DiskService {
    /**
     * Reads an object from disk
     *
     * @param filename The path to read the object from
     * @return The deserialized object
     */
    @SuppressWarnings("unchecked")
    public static <T> T readFromDisk(String filename) {
        try (FileInputStream fstream = new FileInputStream(filename);
             ObjectInputStream objReader = new ObjectInputStream(fstream)) {
            return (T) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Reads an object from disk
     *
     * @param name The resource name
     * @return The deserialized object
     */
    @SuppressWarnings("unchecked")
    public static <T> T readFromResource(String name) {
        try (InputStream stream = DiskService.class.getResourceAsStream(name);
             ObjectInputStream objReader = new ObjectInputStream(stream)) {
            return (T) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Writes an object to disk
     *
     * @param filename The path to write the object to
     */
    public static void writeToDisk(String filename, Object object) {
        try (FileOutputStream fstream = new FileOutputStream(
                filename); ObjectOutputStream ostream = new ObjectOutputStream(fstream)) {
            ostream.writeObject(object);
            ostream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
