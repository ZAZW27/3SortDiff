package main.node;

public class linkedList {

    public node first;

    public linkedList() {
        this.first = null;
    }

    public void insert(int data) {

        node newNode = new node(data);

        if (this.first == null) {
            first = new node(data);

        } else {
            node temp = this.first;
            while (temp.getnext() != null) {
                temp = temp.getnext();
            }
            temp.setnext(newNode);
        }
    }

    public boolean remove(int data) {
        if (this.first == null) {
            return false;
        }

        if (this.first.getdata() == data) {
            this.first = this.first.getnext();
            return true;
        }

        node temp = this.first;
        node prev = null;

        while (temp.getnext() != null) {
            prev = temp;
            temp = temp.getnext();
        }

        if (prev == null) {
            return false;
        }

        prev.setnext(temp.getnext());
        return true;
    }

    public void display() {
        System.out.print("[");
        node temp = this.first;
        while (temp != null) {
            System.out.print(temp.getdata() + ", ");
            temp = temp.getnext();
        }
        System.out.print("]");
    }
}
