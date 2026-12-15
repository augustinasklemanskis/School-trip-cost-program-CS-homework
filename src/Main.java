public class Main {

        public static void main(String[] args){

            System.out.println(countCapitals("ABC"));
            System.out.println(countCapitals("Alan Turing"));
            System.out.println(countCapitals("xyz"));

        }
        public static int countCapitals (String s){
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= 'A' && c <= 'Z') {
                    count++;
                }
            }
            return count;
        }
    }
