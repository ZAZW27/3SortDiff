package main.node;

public class linkedlist {

    public node first;
    private int size; // Cache size untuk performa

    public linkedlist() {
        this.first = null;
        this.size = 0;
    }

    public void insert(int data) {
        node newNode = new node(data);

        if (this.first == null) {
            first = newNode; // FIX: gunakan newNode, bukan buat node baru lagi
        } else {
            node temp = this.first;
            while (temp.getnext() != null) {
                temp = temp.getnext();
            }
            temp.setnext(newNode);
        }
        size++; // Update size
    }

    public void insertAt(int index, int data) {
        node newNode = new node(data);

        if (index <= 0 || this.first == null) {
            // Insert at the beginning
            newNode.setnext(this.first);
            this.first = newNode;
            return;
        }

        node temp = this.first;
        int currentIndex = 0;

        while (temp.getnext() != null && currentIndex < index - 1) {
            temp = temp.getnext();
            currentIndex++;
        }

        newNode.setnext(temp.getnext());
        temp.setnext(newNode);
    }


    // Method baru: insert di depan (lebih cepat O(1))
    public void insertFirst(int data) {
        node newNode = new node(data);
        newNode.setnext(this.first);
        this.first = newNode;
        size++;
    }

    public boolean remove(int data) {
        if (this.first == null) {
            return false;
        }

        if (this.first.getdata() == data) {
            this.first = this.first.getnext();
            size--;
            return true;
        }

        node temp = this.first;
        // FIX: cek temp.getnext().getdata(), bukan loop sampai akhir
        while (temp.getnext() != null) {
            if (temp.getnext().getdata() == data) {
                temp.setnext(temp.getnext().getnext());
                size--;
                return true;
            }
            temp = temp.getnext();
        }

        return false; // Data tidak ditemukan
    }

    // Method baru: get size yang di-cache
    public int size() {
        return size;
    }

    // Method baru: get node by index (untuk optimasi sorting)
    public node getNodeAt(int index) {
        if (index < 0 || index >= size) {
            return null;
        }

        node temp = first;
        for (int i = 0; i < index; i++) {
            temp = temp.getnext();
        }
        return temp;
    }

    // Method baru: swap data antara dua node
    public void swapData(node node1, node node2) {
        if (node1 != null && node2 != null) {
            int temp = node1.getdata();
            node1.setdata(node2.getdata());
            node2.setdata(temp);
        }
    }

    public void display() {
        System.out.print("isi dari linkedlist : [");
        node temp = this.first;
        boolean isFirst = true;
        while (temp != null) {
            if (!isFirst) {
                System.out.print(", ");
            }
            System.out.print(temp.getdata());
            temp = temp.getnext();
            isFirst = false;
        }
        System.out.print("]");
    }
}