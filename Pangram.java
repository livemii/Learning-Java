public class Pangram {
    public static void main(String[] args) {

        String s = "do you like wqiedrfn";

        boolean[] mark = new boolean[26];
        boolean pangram = true;
        int index = 0;

        for(int i = 0; i < s.length(); i++){

            char cur = s.charAt(i);

            if(cur >= 'A' && cur <= 'Z') {
                index = cur - 'A';
            } else if (cur >= 'a' && cur <= 'z') {
                index = cur - 'a';
            }

            mark[index] = true;

        }

        for(int i = 0; i < mark.length; i++) {
            if(mark[i] == false) {
                pangram = false;
            }
        }

        if(pangram) {
        System.out.println("YAY! THE MESSAGE IS A PANGRAM!");
        } else {
             System.out.println("NO, SORRY! THE MESSAGE IS NOT A PANGRAM!");
        }

    }

}
