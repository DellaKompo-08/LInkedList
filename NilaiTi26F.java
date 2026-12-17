public class NilaiTi26F {
    public static void main(String[] args) {
        MyList nilai = new MyList();

        nilai.insertAtTail(100);
        nilai.insertAtTail(60);
        nilai.insertAtHead(95);
        nilai.display();
        nilai.insertAtHead(80);
        nilai.delete(70);
        nilai.delete(95);
        nilai.display();
        System.out.println(nilai.search(95));
        System.out.println(nilai.search(100));
        nilai.clear();
        nilai.display();
    }

}
