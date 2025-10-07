public class codding {
    public static void main(String[] args) {

        String sentense = "I love codding ";
        char[] words = new char[sentense.length()];
        int array_length = 1; 

        for (int i = 0; i < sentense.length(); i++) {
            words[i] = sentense.charAt(i);
            if (words[i] == ' ') {
                array_length++;
            }
        }

        String[] words_array = new String[array_length];
        int temp_array = 0;
        String true_word = "";

        for (int i = 0; i < sentense.length(); i++) {
            if (words[i] == ' ') {
                words_array[temp_array] = true_word;
                temp_array++;
                true_word = ""; 
            } else {
                true_word = true_word + words[i];
            }
        }
    
        if (!true_word.isEmpty()) {
            words_array[temp_array] = true_word;
        }

        words_array[0] = "You"; 

        for (int i = words_array.length - 1; i >= 0; i--) {
            if (words_array[i] != null) {
                System.out.println(words_array[i]);
            }
        }
    }
}
