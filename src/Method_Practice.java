public class Method_Practice {
    public static void main(String[] args) {
        //this is where we run our code and test our method
        findNumA("Hello, I'm Darshan");
        findNumA("Ear");
        findNumA("Arkansas");
    }

    //Create new methods
    public static void findNumA(String s) {
        //search my string anf check letter to drr if it id "a"
        int aCount = 0;
        for (int i = 0; i < s.length(); i ++) {
            String currentLetter = s.substring(i, i+1);
            if (currentLetter.equalsIgnoreCase("a")) {
                aCount++;
            }
        }
        System.out.println("Number of a's found: " + aCount);
    }
    //Reverser method - prints out reversed version of a string
    public static void reverser(String s) {

    }
}
