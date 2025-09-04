package disruptor.simple;

import com.lmax.disruptor.EventFactory;

//事件工厂（预分配对象）
public class LongEventFactory implements EventFactory<LongEvent> {
    @Override
    public LongEvent newInstance() {
        return new LongEvent();
    }
}