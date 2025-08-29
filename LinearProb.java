import java.util.Scanner;

class HashT{
    int currentsize, maxsize;
    String[] keys;
    String[] vals;

    HashT(int capacity){
        currentsize=0;
        maxsize=capacity;
        keys=new String[maxsize];
        vals=new String[maxsize];
    }

    public void clear(){
        currentsize=0;
        keys=new String[maxsize];
        vals=new String[maxsize];
    }

    public int getsize(){
       return currentsize;
    }
    public boolean contains(String k){
        return get(k)!=null;
    }

    public void insert(String k, String v){
        int i=hash(k);
        do{
            if(keys[i]==null){
                keys[i]=k;
                vals[i]=v;
                currentsize++;
                return;
            }
            if(keys[i].equals(k)){
                vals[i]=v;
                return;
            }
            i=(i+1)%maxsize;
        }
        while (true);
    }

    public int hash(String k){
        return Integer.parseInt(k)%maxsize;
    }

    public String get(String k){
        int i=hash(k);
        while (keys[i]!=null){
            if (keys[i].equals(k))
                return vals[i];
            i=(i+1)%maxsize;
        }
        return null;
    }

    public void print(){
        System.out.println("Hash Table:");
        for (int i = 0; i < maxsize; i++) {
            if (keys[i] != null) {
                System.out.println(keys[i]+" "+vals[i]);
            }
            System.out.println();
        }
    }

}

public class LinearProb{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("---Hash Table Test---");
        System.out.println("Enter the size:");
        HashT l=new HashT(sc.nextInt());
        int ch;
        do{
            System.out.println("Operations:\n1.Insert\n2.Remove\n3.Get\n4.Clear\n5.Size");
            int choice=sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter the Key and Value:");
                    l.insert(sc.next(),sc.next());
                    break;

                case 2:
                    System.out.println("Enter the key:");
                    break;

                case 3:
                    System.out.println("Enter the key:");
                    System.out.println("Value = "+ l.get(sc.next()));
                    break;

                case 4:
                    l.clear();
                    System.out.println("Hash Table cleared!");
                    break;

                case 5:
                    System.out.println("Size = "+l.getsize());
                    break;

                default:
                    System.out.println("INVALID CHOICE...!");
            }
            System.out.println("WANT TO CONTINUE? YES=1 / NO=0");
            ch=sc.nextInt();
        }while (ch!=0);
    }
}