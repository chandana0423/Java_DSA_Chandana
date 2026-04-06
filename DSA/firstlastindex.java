package DSA;
import java.util.Arrays;
public class firstlastindex {
public static void main(String[] args)
{
	int[] nums= {5,7,7,8,8,10};
	int target=8;
	Arrays.sort(nums);
	System.out.println(Arrays.toString(indexfind(nums,target)));
}
public static int[] searchrange(int nums[],intarget)
{
	int first=findbound(nums[],target,isfirst);
	int second=findbound(nums[],target,issecond);
			
}
public static int[] findbound(int[] nums,int target,boolean isfirst)
{
	int left=0;
	int right=nums.length-1;
	int index=-1;
	while(left<right)
	{
      int mid=(left+right)/2;
      if(nums[mid]==target) {
    	  if(isfirst)
    		  right=mid-1;
    	  else
    		  left=mid+1;
      }
      else if(nums[mid]>target)
      {
    	  right=mid-1;
      }
      else {
    	  left=mid+1;
      }
}
	return index;1
}
