
class Pair {
    int a;
    int b;

    public Pair(int c, int d) {
        this.a = c;
        this.b = d;
    }
}

class Solution {
    public int[] dailyTemperatures(int[] temparatures) {

        Stack<Pair> stk = new Stack<>();
        int n = temparatures.length - 1;

        int[] result = new int[n + 1];

        stk.push(new Pair(temparatures[n], n));
        result[n] = 0;
        n--;

        while (n >= 0) {

            while (!stk.isEmpty() &&
                   temparatures[n] >= stk.peek().a) {
                stk.pop();
            }

            if (stk.isEmpty()) {
                result[n] = 0;
            } else {
                result[n] = stk.peek().b - n;
            }

            stk.push(new Pair(temparatures[n], n));

            n--;
        }

        return result;
    }
}
