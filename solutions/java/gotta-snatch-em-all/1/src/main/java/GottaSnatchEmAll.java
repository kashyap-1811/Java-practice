import java.util.List;
import java.util.Set;
import java.util.HashSet;

class GottaSnatchEmAll {

    static Set<String> newCollection(List<String> cards) {
        Set<String> collection = new HashSet<>();

        for (var c : cards)
            collection.add(c);

        return collection;
    }

    static boolean addCard(String card, Set<String> collection) {
        if (collection.contains(card))
            return false;

        collection.add(card);
        return true;
    }

    static boolean canTrade(Set<String> myCollection, Set<String> theirCollection) {
        boolean trade1 = false;
        boolean trade2 = false;
        
        for (var c : myCollection) {
            if (!theirCollection.contains(c)) {
                trade1 = true;
                break;
            }
        }

        for (var c : theirCollection) {
            if (!myCollection.contains(c)) {
                trade2 = true;
                break;
            }
        }

        return trade1 && trade2;
    }

    static Set<String> commonCards(List<Set<String>> collections) {
        Set<String> common = new HashSet<>();

        Set<String> first = collections.get(0);

        for (var c : first) {
            boolean add = true;

            for (var s : collections) {
                if (!s.contains(c)) {
                    add = false;
                    break;
                }
            }

            if (add)
                common.add(c);
        }

        return common;
    }

    static Set<String> allCards(List<Set<String>> collections) {
        Set<String> all = new HashSet<>();

        for (var s : collections)
            for (var c : s) 
                all.add(c);

        return all;
    }
}
