class Entry {
    String key;
    int value;
    boolean isDeleted; // Lazy Deletion için bayrak (Silindi mi?)

    public Entry(String key, int value) {
        this.key = key;
        this.value = value;
        this.isDeleted = false;
    }
}

public class HashTableOpenAddressing {
    private int size = 7;
    private Entry[] dataMap;
    private int count = 0; // Doluluk oranını takip etmek için

    public HashTableOpenAddressing() {
        dataMap = new Entry[size];
    }

    public int hash(String key) {
        int hash = 0;
        char[] keyChar = key.toCharArray();
        for (int i = 0; i < keyChar.length; i++) {
            int asciiValue = keyChar[i];
            hash = (hash + asciiValue * 23) % size;
        }
        return hash;
    }

    // SET (EKLEME) - Linear Probing Mantığı
    public void set(String key, int value) {
        // Tablo çok dolduysa performans ölür (%50 kuralı)
        if (count >= size / 2) {
            System.out.println("UYARI: Tablo doluyor! Rehashing lazım. (" + key + " eklenemedi)");
            return;
        }

        int index = hash(key);
        int originalIndex = index; // Sonsuz döngüye girmemek için başlangıcı tut

        // 1. KURAL: Boş yer bulana kadar VEYA kendi anahtarını bulana kadar ilerle
        while (dataMap[index] != null && !dataMap[index].isDeleted) {
            // Eğer anahtar zaten varsa güncelle
            if (dataMap[index].key.equals(key)) {
                dataMap[index].value = value;
                return;
            }

            // ÇARPIŞMA VAR! Bir sonrakine bak (Linear Probing)
            index = (index + 1) % size; // Dizi sonuna gelince başa dön (Wraparound)

            // Dizi tamamen doluysa ve başa döndüysek dur (Sonsuz döngü koruması)
            if (index == originalIndex) return;
        }

        // 2. Boş yeri bulduk, otur.
        dataMap[index] = new Entry(key, value);
        count++;
    }

    // GET (BULMA)
    public int get(String key) {
        int index = hash(key);
        int originalIndex = index;

        while (dataMap[index] != null) {
            // Silinmemişse ve anahtar tutuyorsa döndür
            if (!dataMap[index].isDeleted && dataMap[index].key.equals(key)) {
                return dataMap[index].value;
            }

            // Bulamadık, bir sonrakine bak
            index = (index + 1) % size;

            if (index == originalIndex) break; // Tüm tabloyu gezdik yok
        }
        return -1; // Bulunamadı
    }

    // REMOVE (SİLME) - Lazy Deletion
    public void remove(String key) {
        int index = hash(key);
        int originalIndex = index;

        while(dataMap[index] != null) {
            if(!dataMap[index].isDeleted && dataMap[index].key.equals(key)) {
                dataMap[index].isDeleted = true; // SİLME, SADECE İŞARETLE!
                count--;
                System.out.println(key + " silindi (Lazy Deletion).");
                return;
            }
            index = (index + 1) % size;
            if (index == originalIndex) break;
        }
    }

    public void printTable() {
        for (int i = 0; i < size; i++) {
            System.out.print(i + " : ");
            if (dataMap[i] == null) {
                System.out.println("[BOŞ]");
            } else if (dataMap[i].isDeleted) {
                System.out.println("[SİLİNMİŞ - " + dataMap[i].key + "]");
            } else {
                System.out.println("{" + dataMap[i].key + "=" + dataMap[i].value + "}");
            }
        }
    }
}

class MainOpenAddressing {
    public static void main(String[] args) {
        HashTableOpenAddressing ht = new HashTableOpenAddressing();

        // Separate Chaining örneğindeki aynı veriler
        // Varsayalım hash("alp") = 6, hash("semi") = 2, hash("emir") = 2 olsun.
        ht.set("yusuf", 100);
        ht.set("kerem", 50);
        ht.set("semi", 52);  // 2. indekse oturdu diyelim
        ht.set("emir", 77);  // 2. indeks dolu! 3'e kayacak (Linear Probing)
        ht.set("alp", 63);

        ht.printTable();

        System.out.println("Emir'in notu: " + ht.get("emir")); // 2'ye bakacak, semi'yi görecek, 3'e kayıp bulacak.

        ht.remove("semi"); // Semi'yi sil (işaretle)
        System.out.println("Semi silindikten sonra Emir aranıyor: " + ht.get("emir")); // Lazy deletion sayesinde hala bulunabilir
    }
}
