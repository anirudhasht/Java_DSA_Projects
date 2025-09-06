
public class Main {
    public  static void selection(int [] var){
        int min_index=0;
        for(int i=0;i<var.length;i++){
            min_index=i;
            for(int j=i+1;j<var.length;j++){
                if(var[j]<var[min_index]){
                    min_index=j;
                }

            }
            int temp=var[i];
            var[i]=var[min_index];
            var[min_index]=temp;
        }

    }

    public static  void display(int [] arr){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        int [] array={8,7,6,5,4,3,2,1};
        selection(array);
        display(array);


        }
    }
