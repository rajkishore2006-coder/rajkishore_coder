class Solution {
    public String multiply(String num1, String num2) {

        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }

        int n = num1.length();
        int m = num2.length();

        int arr[] = new int[n + m];

        for(int i = n - 1; i >= 0; i--){
            for(int j = m - 1; j >= 0; j--){

                int a = num1.charAt(i) - '0';
                int b = num2.charAt(j) - '0';

                int mul = a * b;

                int sum = mul + arr[i + j + 1];

                arr[i + j + 1] = sum % 10;
                arr[i + j] += sum / 10;
            }
        }

        StringBuilder ans = new StringBuilder();

        for(int num : arr){
            if(ans.length() == 0 && num == 0){
                continue;
            }
            ans.append(num);
        }

        return ans.toString();
    }
}

        
    
