import java.util.*;

public class MainString{
    public static void main(String[] args) {

        // int[] arr={12,54,67,53,68};
        // String a="Daisy";
        // System.out.println(a);

        // a="flower"; //not changing the string but creating a new object .String->immutable
        // System.out.println(a);

        // String a="leo";
        // String b="leo";
        // System.out.println(a==b);  //true

        //comparison
        // String a=new String("Dev");
        // String b=new String("Dev");
        // System.out.println(a==b);  //comparator  //false
        // System.out.println(a.equals(b) );//method
        // System.out.println(a.charAt(0));

        // System.out.println(56);
        // Integer num=new Integer(56);
        // System.out.println(num.toString());
        // System.out.println("Dev");
        // System.out.println(Arrays.toString(new int[]{2,3,4,5}));
        // String name=null;
        // System.out.println(name);

        //pretty printing
        // float a=435.1274f;
        // System.out.printf("formatted number is %.2f  ",a);
        // System.out.printf("Pie: %.3f  ",Math.PI);
        // System.out.printf("hello my name is %s and i am %s","Dev","cool");

        //operators
        // System.out.println('a'+'b');
        // System.out.println("a"+"b");
        // System.out.println((char)('a'+3));
        // System.out.println("a"+1);
        //this is same as few steps:"a"+"1"
        //integer will be converted to converted that will call toString()

        // System.out.println("Dev"+new ArrayList<>());
        // System.out.println("Dev"+new Integer(56));
        // String ans=new Integer(56)+""+new ArrayList<>();
        // System.out.println(ans);

        //performance
    //     
    // string builder
    // StringBuilder builder=new StringBuilder();
    // for(int i=0;i<26;i++){
    //     char ch=(char)('a'+i);
    //     builder.append(ch);
    // }
    // System.out.println(builder.toString());
    // builder.deleteCharAt(0);  
    // System.out.println(builder);

    // String name="Dev Khurana";
    // System.out.println(Arrays.toString(name.toCharArray()));
    // System.out.println(name.toLowerCase());
    // System.out.println(name);
    // System.out.println(name.indexOf('h'));
    // System.out.println("   Dev  ".strip());
    // System.out.println(Arrays.toString(name.split(" ")));

    String str=" ";
    System.out.println(isPalindrome(str));

    }
    static boolean isPalindrome(String str){
        str=str.toLowerCase();
        for(int i=0;i<str.length()/2;i++){
            char start=str.chatAt(i);
            char end=str.CharAt(str.length()-1-i);

            if(start!=end){
                return false;
            }
        }
        return true;
    }
}
