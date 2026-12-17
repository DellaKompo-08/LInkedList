public class MyList {
    private Node head;

    public void insertAtHead(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtTail(int data){
        Node newNode = new Node(data);
        if(head==null) {
            head = newNode;
            return;
        }

        Node current = head;
        while(current.next !=null){
            current = current.next;
        }
        current.next = newNode;
    }

    public void delete(int data){
        if(head==null){
            System.out.println("Data Kosong");
            return;
        }

        if(head.data==data){
            head = head.next;
            System.out.println(data +" berhasil dihapus!!");
            return;
        }

        Node current = head;
        while(current.next !=null && current.next.data !=data){
            current = current.next;
        }
        if(current.next==null){
            System.out.println("Data tidak ditemukan!");
        }
        else{
            current.next = current.next.next;
            System.out.println(data + "Berhasil dihapus");
        }
    }

    public void display(){
        if(head==null){
            System.out.println("Data Kosong!!");
            return;
        }

        Node current = head;
        while(current!=null){
            System.out.print(current.data + "->");
            current = current.next;
        }
        System.out.println("Null");
    }

    public void clear(){
        head = null;
    }

    public String search(int data){
        if (head ==null){
            return ("Data Kosong");
        }

        Node current = head;
        while(current!=null){
            if(current.data == data){
                return (data + " ditemukan");
            }
            current = current.next;
        }

        return data + " tidak ditemukan";
    }
}
