class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int cur_wt = 0;

        int tot_cells = n * n;

        int result = ((tot_cells * w) <= maxWeight) ? tot_cells : maxWeight / w;
        
        return result;

    }
}