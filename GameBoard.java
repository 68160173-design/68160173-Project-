import java.util.*;

public class GameBoard {

    public static ArrayList<String> generateDeck(String[] items) {

        ArrayList<String> deck = new ArrayList<>();

        for(int i=0;i<8;i++){
            deck.add(items[i]);
            deck.add(items[i]);
        }

        Collections.shuffle(deck);

        return deck;
    }

}