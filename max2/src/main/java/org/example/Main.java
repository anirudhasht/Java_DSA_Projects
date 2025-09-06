package org.example;


import static java.util.Collections.swap;

public class Main {

    public void bubble(int [] nums){
        for(int i=0; i<nums.length-1; i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]>=nums[j+1]){

                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }

        }
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
    }

    public static void main(String[] args) {
        Main m=new Main();

        int [] nums={103,102,101,100,99,98,97,96};

        m.bubble(nums);





        }
    }
