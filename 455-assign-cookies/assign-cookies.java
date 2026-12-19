class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0;
        for(int size:s){
            if(child == g.length) break;
            if(size>=g[child]) child++;
        }
        return child;
    }
}