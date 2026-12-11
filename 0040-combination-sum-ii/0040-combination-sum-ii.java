class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        List<List<Integer>> result = new ArrayList<>();
        
        Arrays.sort(candidates);
        
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        
        return result;
    }
    
    private void backtrack(int[] candidates, int target, int index,
                           List<Integer> current, List<List<Integer>> result) {
        
        // Target achieved
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        
        for (int i = index; i < candidates.length; i++) {
            
            // Skip duplicates at the same recursion level
            if (i > index && candidates[i] == candidates[i - 1]) {
                continue;
            }
            
            // Since array is sorted, no need to explore further
            if (candidates[i] > target) {
                break;
            }
            
            // Pick the element
            current.add(candidates[i]);
            
            // Move to i + 1 because each element can be used only once
            backtrack(candidates, target - candidates[i], i + 1, current, result);
            
            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}