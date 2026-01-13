public class HashTable {

    private int size = 7;
    private Node[] dataMap;

    public HashTable() {
        dataMap = new Node[size];
    }

    public void printTable() {
        for (int i=0; i < dataMap.length; i++) {
            System.out.println(i + " : ");
            Node temp = dataMap[i];

            while (temp != null) {
                System.out.println("  {"+temp.key+ "=" +temp.value+ "}   ");
                temp = temp.next;
            }
        }
    }

    public int hash(String key) {
        int hash = 0;
        char[] keyChar = key.toCharArray();//['y','u','s','u','f']

        for (int i = 0; i < keyChar.length; i++) {
            int asciiValue = keyChar[i];
            hash = (hash + asciiValue*23) % dataMap.length;
        }
        return hash;

    }

    public void set(String key, int value) {

        int index = hash(key);
        Node newNode = new Node(key, value);
        if (dataMap[index] == null) {
            dataMap[index] = newNode;
        } else {
            Node temp = dataMap[index];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public int get(String key) {

        int index = hash(key);
        Node temp = dataMap[index];
        while (temp != null) {
            if (temp.key == key) {
                return temp.value;
            }
            temp = temp.next;
        }

        return 0;
    }

}

class Node {
     String key;
     int value;
     Node next;

    public Node(String key, int value) {
        this.key = key;
        this.value = value;
    }
}

class Main {
    public static void main(String[] args) {

        HashTable myHashTable = new HashTable();

        myHashTable.set("yusuf", 100);
        myHashTable.set("kerem", 50);
        myHashTable.set("alp", 63);
        myHashTable.set("semi", 52);
        myHashTable.set("aybars", 31);
        myHashTable.set("emir", 77);

        myHashTable.printTable();

        System.out.println(myHashTable.get("alp"));

    }
}
