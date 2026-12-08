package com.wxj.codebaselearn.algorithm;

/**
 * 最小化最大值
 */
public class SmallMaxValue {

    boolean check (long limit, int[] a, int k) {
        int cnt = 1;
        long sum = 0;
        for(int x : a) {
            if (x > limit) return false;
            if (sum + x > limit) {
                cnt++;
                sum = x;
            }else {
                sum += x;
            }
        }
        return  cnt <= k;
    }


//    long l = 1, r = 8;
//    while ( l < r) {
//    long mid = l + (r -l)/2;
//        if (check(mid)) {
//            r = mid; // mid 行，答案可能是 mid 或更左边
//        }else{
//            l = mid + 1; // mid 不行，答案一定在 mid 右边
//        }
//    }
//    return l;

//    long l = 1, r = 8;
//    while(l < r) {
//    long mid = l + (r -l + 1)/2;
//    if(check(mid)){
//        l = mid ; // mid 行，答案可能是 mid 或更右边
//    } else {
//        r = mid - 1; // mid 不行，答案一定在 mid 左边
//    }
//    }
//    return l;
}
