import java.util.LinkedList;
public class Linkedlist {
    //

    public static void main(String[] args) {
        LinkedList <String> students = new LinkedList<String> (); //Membuat dari arraylist ke linked list
        students.addFirst("ikmal");// kita bisa menambahkan ikmal paling depan
        students.add("azmil");
        students.add("azmi");
        students.add("hanif");
        students.addLast("reyy"); // kita bisa menambahkan reyy yang paling belakang

        System.out.println("Untuk mengambil data depan ");
        System.out.println(students.getFirst()); // untuk mengambil indeks pertama yaitu ikmal
        System.out.println("Untuk mengambil data belakang ");
        System.out.println(students.getLast()); // untuk mengambil indeks terakhir yaitu reyy
        System.out.println("Untuk mengambil data index 2 ");
        System.out.println(students.get(2)); // untuk mengambil indeks 2 yaitu azmi
        System.out.println("Jumlah data dari linkedlist ");
        System.out.println(students.size()); // jumlah data dari linkedlist yaitu 5

        System.out.println();
        System.out.println("Menampilkan semua data dari linkedlist ");
        for (String name:students){ // foreach in JAVA
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Menghapus data dari linkedlist ");
        students.remove(3); // menghapus hanif, dan reyy  akan menggantikan indeksnya

        System.out.println();
        System.out.println("Menampilkan semua data dari linkedlist ");
        for (String name:students){ // Foreach in JAVA
            System.out.println(name);
        }
    
        System.out.println();
        System.out.println("Mengganti data dari linkedlist ");
        students.set(3,"Ahmad"); // mengganti reyy menjadi Ahmad

        System.out.println();
        System.out.println("Menampilkan semua data dari linkedlist ");
        for (String name:students){ // foreach in JAVA
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Menghapus semua data dari linkedlist ");
        students.clear(); // membersihkan semua data di linkedlist
        System.out.println(students.size());

    }
}
// kapan mengunakan array list dan linked list
// ArrayList lebih baik di gunakan ketika  kita  membutuhkkan akses cepat ke elemen berdasarkan indeks,
// karena arrayList menggunakan array di belakang layar, sehingga akses ke elemen tertentu lebih cepat.
// Namun, jika kita sering menambahkan atau menghapus elemen di tenggah daftar, LinkedList lebih efisien karena hanya mengubah referensi pointer,
// sedangkan ArrayList harus memindahkan elemen-elemen lainnya.  