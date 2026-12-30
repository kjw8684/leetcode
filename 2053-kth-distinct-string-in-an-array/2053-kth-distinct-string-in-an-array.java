class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> first = new HashSet<>();
        Set<String> duplicate = new HashSet<>();
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            if(!duplicate.contains(arr[i]) && !first.contains(arr[i])) {
                first.add(arr[i]);
            }
            else if(first.contains(arr[i])) {
                first.remove(arr[i]);
                duplicate.add(arr[i]);
            }
        }

        int count = 0;

        for(int i = 0; i < len; i++) {
            if(first.contains(arr[i])) {
                count++;
                if(count == k) {
                    return arr[i];
                }
            }
        }

        return "";
    }
}