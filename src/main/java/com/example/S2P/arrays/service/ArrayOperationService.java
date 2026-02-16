package com.example.S2P.arrays.service;

import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;

@Service
public class ArrayOperationService
{
    public ArrayList<Integer> reverseArray(int[] arr)
    {
        int i = 0;
        int j = arr.length - 1;

        while (i < j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr)
        {
            list.add(num);
        }

        return list;
    }

    public ArrayList<Integer> countEvenNumbers(int[] arr)
    {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i =0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                list.add(arr[i]);
            }
        }
        return list;
    }
    public int searchElement(int[] arr,int target)
    {
        for (int i =0;i<arr.length;i++)
        {
            if (arr[i]==target)
            {
                return i;
            }
        }
        return -1;
    }

    public int duplicatesInArray(int[] arr,int num)
    {
        int count=0;
        for (int i =0;i<arr.length;i++)
        {
            if (arr[i]==num)
            {
                count++;
            }
        }
        return count;
    }
    public int fruitShop(int[] arr)
    {
        int sum=0;
        for (int i =0;i<arr.length;i++)
        {
            sum+=arr[i];
        }
        return sum;
    }


}
