package answer;

import entity.DnsQuestion;
import helper.DnsRequestHelper;
import java.util.List;

public abstract class AnswerProcessStrategy {

    private DnsRequestHelper helper;

    public AnswerProcessStrategy(DnsRequestHelper helper){
        this.helper = helper;
    }

    public abstract void answer(byte[] buf, byte[] responseBuf, int responseIndex,
        List<DnsQuestion> dnsQuestions);

    protected DnsRequestHelper getHelper() {
        return helper;
    }
}
