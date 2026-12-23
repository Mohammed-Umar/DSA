class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int cur_wt = 0;

        int tot_cells = n * n;

        if((tot_cells * w) <= maxWeight) {
            return tot_cells;
        }
        
        else {
            return maxWeight / w;
        }


    }
}