package String;

public class Substring {
    public static void main(String[] args) {
        String s = "abcd";
        for(int i = 0 ; i < 4; i++){
            for(int j = i+1 ; j < 5 ;j ++){
                System.out.println(s.substring(i,j));
            }
        }

}
}
