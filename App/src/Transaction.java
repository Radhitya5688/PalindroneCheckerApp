import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;

    Transaction(int id, int amount, String merchant) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
    }
}

class TwoSumTransactions {

    public static List<Integer> findTwoSum(List<Transaction> list, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (Transaction t : list) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                return Arrays.asList(map.get(complement), t.id);
            }

            map.put(t.amount, t.id);
        }

        return new ArrayList<>();
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "Store A"));
        transactions.add(new Transaction(2, 300, "Store B"));
        transactions.add(new Transaction(3, 200, "Store C"));

        System.out.println(findTwoSum(transactions, 500));
    }
}