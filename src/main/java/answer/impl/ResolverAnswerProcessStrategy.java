package answer.impl;

import answer.AnswerProcessStrategy;
import entity.DnsQuestion;
import helper.DnsRequestHelper;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;

public class ResolverAnswerProcessStrategy extends AnswerProcessStrategy {

    private final String resolverAddrHost;
    private final String resolverAddrPort;

    public ResolverAnswerProcessStrategy(DnsRequestHelper helper, String resolverAddrHost,
        String resolverAddrPort) {
        super(helper);
        this.resolverAddrHost = resolverAddrHost;
        this.resolverAddrPort = resolverAddrPort;
    }

    @Override
    public void answer(byte[] buf, byte[] responseBuf, int responseIndex,
        List<DnsQuestion> dnsQuestions) {
        DnsRequestHelper helper = getHelper();
        try (DatagramSocket datagramSocket = new DatagramSocket()) {
            for (DnsQuestion question : dnsQuestions) {
                byte[] questionArray = question.getEncodedQuestion();
                byte[] resolveBuffer = helper.fillBufferForDnsResolveRequest(buf, 12);
                //Write the second question
                System.arraycopy(questionArray, 0, resolveBuffer, 12,
                    questionArray.length);
                //Set to zero all values after question section - might be leftovers from the previous
                //resolver request
                Arrays.fill(resolveBuffer, questionArray.length + 12, 512,
                    (byte) 0);
                DatagramPacket resolvePacket = new DatagramPacket(
                    resolveBuffer, resolveBuffer.length,
                    InetAddress.ofLiteral(resolverAddrHost), Integer.parseInt(resolverAddrPort)
                );
                datagramSocket.send(resolvePacket);
                resolvePacket = new DatagramPacket(resolveBuffer, resolveBuffer.length);
                datagramSocket.receive(resolvePacket);
                int startOfAnswerSection = 12 + questionArray.length;
                int answerSectionLength = helper.getAnswerSectionLength(
                    question,
                    resolveBuffer,
                    startOfAnswerSection);
                responseIndex = helper.writeAnswerSectionToResponseBuffer(responseBuf,
                    resolveBuffer, responseIndex, startOfAnswerSection,
                    answerSectionLength, question.getNameElemByteEncoded());
            }
        } catch (IOException e){
            System.out.println("IOException when resolving DNS requests: " + e.getMessage());
        }
    }
}
