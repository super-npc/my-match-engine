package disruptor.simple;

import cn.hutool.v7.core.thread.ThreadUtil;
import com.lmax.disruptor.*;
import com.lmax.disruptor.dsl.Disruptor;
import com.lmax.disruptor.util.DaemonThreadFactory;
import org.junit.jupiter.api.Test;

/**
 * RingBuffer 就是 Disruptor 的 “无锁跑道”：生产者按序号顺序写，消费者按序号顺序读，没有锁、没有 GC、没有伪共享，因此单线程能达 数千万/秒 的发布消费速度
 */
public class QuickStartTest {

    @Test
    public void test_() {
        int bufferSize = 1024;                       // 必须是 2 的幂
        Disruptor<LongEvent> disruptor =
                new Disruptor<>(new LongEventFactory(),
                        bufferSize,
                        DaemonThreadFactory.INSTANCE);

        disruptor.handleEventsWith(new LongEventHandler());
        disruptor.start();

        RingBuffer<LongEvent> ringBuffer = disruptor.getRingBuffer();

        // 发布 10 条数据
        for (long i = 0; i < 10; i++) {
            long seq = ringBuffer.next();
            try {
                LongEvent e = ringBuffer.get(seq);
                e.setValue(i);
            } finally {
                ringBuffer.publish(seq);   // 保证一定发布
            }
        }

        ThreadUtil.sleep(1000);
        disruptor.shutdown();
    }
}