public class KlasaString {
    public static void main(String[] args) {
/*

        String proba = "Danas je srijeda, na predavanju sam!";
        System.out.println("Veličina: " + proba.length());
        System.out.println("Znak na indexu: " + proba.charAt(0));
        System.out.println("Gdje se nalazi znak: " + proba.indexOf('n'));
        System.out.println("Ends with: " + proba.endsWith("am!"));
*/

        String rijec = "Perica";
        String rijec1 = new String("Perica");
        System.out.println(rijec == rijec1);
        System.out.println(rijec.equals(rijec1));
        String txt = "Hello World";
        System.out.println(txt.toUpperCase());
        System.out.println(txt.toLowerCase());


    }
}
