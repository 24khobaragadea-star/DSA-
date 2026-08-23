public class longest_subarray_with_sum_k{
    public static void main(String[] args) {
        
        int [] a={1,2,3,1,2,3,4,6,5,4};
        int left=0;
        long sum=0;
        int maxlen=0;
        int k=5;

        for (int right =0;right<a.length;right++){
            sum=sum+a[right];
        
            while(sum>k){
            sum=sum-a[left];
            left++;
        }
            if(sum==k){
            
            maxlen=Math.max(maxlen,right-left+1);
        }
    }
        
        System.out.println(maxlen);

    }
}




