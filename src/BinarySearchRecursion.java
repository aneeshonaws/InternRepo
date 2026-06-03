
public class BinarySearchRecursion
{
	static int binarySearch(int arr[], int startIndex, int r, int x)
    {
        // Restrict the boundary of right index
        // and the left index to prevent
        // overflow of indices
        if (r >= startIndex && startIndex <= arr.length - 1) {

            int mid = startIndex + (r - startIndex) / 2;

            // If the element is present
            // at the middle itself
            if (arr[mid] == x)
                return mid;

            // If element is smaller than mid, then it can
            // only be present in left subarray
            if (arr[mid] > x)
                return binarySearch(arr, startIndex, mid - 1, x);

            // Else the element can only be present
            // in right subarray
            return binarySearch(arr, mid + 1, r, x);
        }
    return -1;
    }
    	
	
public static void main(String[] args) 
{
    int arr[] = { 2, 3, 4, 10, 40 };
    int n = arr.length;
    int x = 40; // Check this
    int result = binarySearch(arr, 0, n - 1, x);
    if (result == -1)
        System.out.println("Element not present");
    else
        System.out.println("Element found at index "+ result);
}
}
