import java.io.*;

interface BackupSerializable {}

class UserData implements BackupSerializable, Serializable {
    String name = "Sumit";
}

public class BackupDemo {
    public static void main(String[] args) throws Exception {
        UserData u = new UserData();
        FileOutputStream fos = new FileOutputStream("backup.dat");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(u);
        oos.close();
        System.out.println("UserData serialized for backup");
    }
}