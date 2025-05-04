package com.nageoffer.onethread.nacos.cloud.example.test;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.*;

/**
 * 线程池运行时测试用例
 * <p>
 * 作者：马丁
 * 加项目群：早加入就是优势！500人内部项目群，分享的知识总有你需要的 <a href="https://t.zsxq.com/cw7b9" />
 * 开发时间：2025-05-05
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RuntimeThreadPoolTest {

    private final ThreadPoolExecutor onethreadProducer;
    private final ThreadPoolExecutor onethreadConsumer;

    private static final int MAX_TASK = 1000;

    // 使用更安全的线程池构造
    private final ExecutorService simulationExecutor = new ThreadPoolExecutor(
            2, 2,
            0L, TimeUnit.MILLISECONDS,
            new LinkedBlockingQueue<>(),
            new ThreadFactory() {
                private int count = 0;

                public Thread newThread(Runnable r) {
                    return new Thread(r, "simulator-thread-" + count++);
                }
            }
    );

    @PostConstruct
    public void test() {
        simulationExecutor.submit(() -> simulateHighActiveThreadUsage());

        simulationExecutor.submit(() -> simulateQueueUsageHigh());
    }

    /**
     * 模拟活跃线程数占比高的情况
     */
    private void simulateHighActiveThreadUsage() {
        for (int i = 0; i < MAX_TASK; i++) {
            onethreadProducer.execute(() -> {
                try {
                    TimeUnit.SECONDS.sleep(30); // 模拟长时间执行
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }

    /**
     * 模拟阻塞队列占比高的情况
     */
    private void simulateQueueUsageHigh() {
        for (int i = 0; i < MAX_TASK; i++) {
            onethreadConsumer.execute(() -> {
                try {
                    TimeUnit.SECONDS.sleep(30); // 模拟一直阻塞
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }
}
