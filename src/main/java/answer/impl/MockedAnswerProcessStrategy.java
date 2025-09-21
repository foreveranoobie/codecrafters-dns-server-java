package answer.impl;

import answer.AnswerProcessStrategy;
import entity.DnsAnswer;
import entity.DnsQuestion;
import helper.DnsRequestHelper;
import java.util.List;

public class MockedAnswerProcessStrategy extends AnswerProcessStrategy {

    public MockedAnswerProcessStrategy(DnsRequestHelper helper) {
        super(helper);
    }

    @Override
    public void answer(byte[] buf, byte[] responseBuf, int responseIndex,
        List<DnsQuestion> dnsQuestions) {
        for (DnsQuestion question : dnsQuestions) {
            DnsAnswer dnsAnswer = new DnsAnswer();
            dnsAnswer.setData("8.8.8.8");
            dnsAnswer.setLength((short) 4);
            dnsAnswer.setName(question.getNameElemByteEncoded());
            dnsAnswer.setType((short) 1);
            dnsAnswer.setClassElem((short) 1);
            dnsAnswer.setTtl(60);
            for (byte answerByte : dnsAnswer.getEncodedAnswer()) {
                responseBuf[responseIndex++] = answerByte;
            }
        }
    }
}
