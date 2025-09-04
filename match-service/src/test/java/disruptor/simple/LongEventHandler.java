package disruptor.simple;

import com.lmax.disruptor.EventHandler;

// 消费者（打印）
public class LongEventHandler implements EventHandler<LongEvent> {
    @Override
    public void onEvent(LongEvent event, long sequence, boolean endOfBatch) {
        System.out.println("Event: " + event.getValue() + ", sequence=" + sequence);
    }
}