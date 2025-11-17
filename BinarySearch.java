class BinarySearch{
    void search(int arr[],int k){
     int l = 0;
     int h = arr.length - 1;
     
     while( l <= h ){
      int m = (l+h)/2;
      if(arr[m] == k){
        System.out.println(arr[m]+" appears at index :"+m);
        return;
      }
      else if(arr[m]<k){
        l = m+1;
      }
      else if(arr[m]>k){
        h = m-1;
      }
     }
    }
   public static void main(String[] args){
   int arr[] = {1,2,3,4,5};
   int k = 4;
   BinarySearch BS = new BinarySearch();
   BS.search(arr,k);

   }

}