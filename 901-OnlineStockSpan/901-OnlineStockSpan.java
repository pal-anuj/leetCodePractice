// Last updated: 27/12/2026, 12:49:54
class StockSpanner {
    private List<Integer> ls;
    private Stack<Integer> st;

    public StockSpanner() {
        this.ls = new ArrayList<>();
        this.st = new Stack<>();
    }

    public int next(int price) {
        while (!st.isEmpty() && ls.get(st.peek()) <= price) {
            st.pop();
        }

        int res = st.isEmpty() ? ls.size() + 1 : ls.size() - st.peek();
        ls.add(price);        
        st.push(ls.size() - 1);
        System.out.println(st);
        return res;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */