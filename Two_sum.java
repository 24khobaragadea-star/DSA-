import java.util.Arrays;

public class Two_sum {
    public static void main(String[] args) {
        int [] book ={1,4,5,3,2,6,8,7,9,4};
        int left=0;
        int right=book.length-1;
        int target=100;

        Arrays.sort(book);

        while(left<right){
            int sum=book[left]+book[right];
        
            if(sum==target){
                System.out.println("yes ");
                break;
            }
            else if (sum<target){
                left++;
            }
            else{
                right--;
            }
            }
            System.out.println("no");
                      
        

        }

    }
    

