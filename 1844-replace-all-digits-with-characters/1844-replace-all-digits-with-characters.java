// class Solution {
//     public String replaceDigits(String s) {
//         char[] arr=s.toCharArray();
//         int n=arr.length;

//         for(int i=1; i<n; i+=2){
//             arr[i]= (char) (arr[i-1] + (arr[i] - '0'));
//         }
//         return new String(arr);
//     }
// }


class Solution{
    public String replaceDigits(String s){
        char[] arr=s.toCharArray();
        int n=arr.length;

        for(int i=1; i<n; i+=2){
            arr[i]= (char) (arr[i-1]+ (arr[i] - '0'));
        }
        return new String(arr);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna