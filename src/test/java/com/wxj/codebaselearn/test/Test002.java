package com.wxj.codebaselearn.test;

import com.google.common.collect.Lists;
import com.wxj.codebaselearn.bean.Dog;
import org.junit.Test;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;

/**
 * @author wxj
 * @version 1.0
 * @description: TODO
 * @date 2021/12/21 0021 19:20
 */
public class Test002 {

    static ThreadLocal<Dog> threadLocal = new ThreadLocal<>();


    @Test
    public void test(){

//        java.util.ConcurrentModificationException

        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");

        for (String item: list) {
//            if ("1".equals(item)){
//                list.remove(item);
//            }

            if ("2".equals(item)){
                list.remove(item);
            }
        }

        list.stream().forEach(System.out::println);
    }

    @Test
    public void testListPartition(){
        List<String> strings = Arrays.asList("a", "b", "c", "d", "e");
        List<List<String>> partition = Lists.partition(strings, 5);
        System.out.println(partition.size());
    }

    @Test
    public void testCompletableFuture(){
        List<CompletableFuture<Void>> completableFutureList =
                new ArrayList<>();

        ThreadPoolExecutor executor = new ThreadPoolExecutor(5, 10, 100, TimeUnit.SECONDS, new LinkedBlockingQueue<>(10));

        // todo 主线程变量 发生变化后，线程


        for (int i = 0; i < 3; i++) {
            Dog dog = new Dog();
            dog.setName("小白" + i);
            dog.setAge(i * 10);
            Integer ageSize = 10 * i ;
//            try {
//                TimeUnit.SECONDS.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
            CompletableFuture<Void> voidCompletableFuture = CompletableFuture.runAsync(() -> {
                System.out.println(dog);
                System.out.println(ageSize);
                System.out.println("-----------------" + Thread.currentThread().getName());
                try {
                    TimeUnit.SECONDS.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            },executor);
            completableFutureList.add(voidCompletableFuture);
        }

        CompletableFuture<Void> voidCompletableFuture =
                CompletableFuture.allOf(completableFutureList.toArray(new CompletableFuture[completableFutureList.size() ]));
        voidCompletableFuture.join();
        System.out.println("abc");
    }

    @Test
    public void testMaxTime(){
        LocalDateTime time1 = LocalDateTime.now().minusDays(1L);
        LocalDateTime time2 = LocalDateTime.now().minusDays(2L);
        LocalDateTime time3 = LocalDateTime.now().minusDays(3L);

//        List<LocalDateTime> localDateTimes = Arrays.asList(time1,
//                time2, time3,null);

        List<LocalDateTime> localDateTimes = Arrays.asList(time1,
                time2, time3);
        LocalDateTime max = Collections.max(localDateTimes);
        LocalDateTime min = Collections.min(localDateTimes);
        System.out.println("max:" + max);
        System.out.println("min:" + min);
    }

    @Test
    public void testList(){
        List<String> strings = Arrays.asList("a", "b");
        String s = "";

        System.out.println(strings.contains(s));
    }

    @Test
    public void testAccountingDate(){
        LocalDateTime time = null;
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime time1 = LocalDateTime.now().minusDays(1);
        LocalDateTime time2 = LocalDateTime.now().minusDays(2);
//        Arrays.asList()
    }
}