public class MaxWealth {
    static void main(String[] args) {
        int[][] accounts = {
                {1,2,3,},
                {1,14,6},
                {8,6,4}
        };
        System.out.println(maximumWealth(accounts));
    }
    public static int maximumWealth(int[][] accounts) {
        int max = Integer.MIN_VALUE;
        for (int person = 0; person < accounts.length; person++) {
            int sum = 0;
            for (int accoount = 0; accoount < accounts[person].length; accoount++) {
                sum +=accounts[person][accoount];
            }
                if(max<sum){
                    max = sum;
                }
        }
        return max;
    }

}
