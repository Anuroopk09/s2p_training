package com.example.S2P.arrays.service;

import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;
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

    public  int[][] addMatrix(int[][] A, int[][] B) {
        int rows =A.length;
        int columns = A[0].length;
        int[][] sumMatrix = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                sumMatrix[i][j] = A[i][j] + B[i][j];
            }
        }
        return sumMatrix;
    }

    public  int[][] subtractMatrix(int[][] C, int[][] D)
    {
        int rows =C.length;
        int columns = C[0].length;
        int[][] subtractMatrix = new int[rows][columns];

        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < columns; j++)
            {
                subtractMatrix[i][j] = C[i][j] - D[i][j];
            }
        }
        return subtractMatrix;
    }

    public int[][] multiplyMatrix(int[][] A,int[][] B)
    {
        int rows = A.length;
        int columns = A[0].length;
        int[][] multiplyMatrix = new int[rows][columns];

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<columns;j++)
            {
                multiplyMatrix[i][j] = 0;
                for(int k=0;k<A.length;k++)
                {
                    multiplyMatrix[i][j] = multiplyMatrix[i][j] + A[i][k]*B[k][j];
                }
            }
        }
        return multiplyMatrix;

    }
}
