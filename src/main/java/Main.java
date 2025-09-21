import answer.AnswerProcessStrategy;
import answer.impl.MockedAnswerProcessStrategy;
import answer.impl.ResolverAnswerProcessStrategy;
import entity.DnsAnswer;
import entity.DnsHeader;
import entity.DnsQuestion;
import helper.DnsRequestHelper;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import service.DnsRequestProcessingService;

public class Main {

    public static void main(String[] args) {
        DnsRequestHelper helper = new DnsRequestHelper();
        // You can use print statements as follows for debugging, they'll be visible when running tests.
        System.out.println("Logs from your program will appear here!");
        DnsRequestProcessingService processingService = new DnsRequestProcessingService();
        String resolverAddrHost = null;
        String resolverAddrPort = null;
        if (args.length > 0) {
            resolverAddrHost = args[1].split(":")[0];
            resolverAddrPort = args[1].split(":")[1];
            System.err.printf("Received resolver %s:%s\n", resolverAddrHost, resolverAddrPort);
        }
        AnswerProcessStrategy answerProcessStrategy =
            resolverAddrHost == null && resolverAddrPort == null ?
                new MockedAnswerProcessStrategy(helper) : new ResolverAnswerProcessStrategy(helper,
                resolverAddrHost, resolverAddrPort);
        try (DatagramSocket serverSocket = new DatagramSocket(2053)) {
            while (true) {
                final byte[] buf = new byte[512];
                final DatagramPacket packet = new DatagramPacket(buf, buf.length);
                serverSocket.receive(packet);
                DnsHeader dnsHeader = processingService.getHeaderValuesFromRequest(buf);
                int questionsAmount = dnsHeader.getQdcount();
                final byte[] headerBuf = dnsHeader.mapToByteArray();
                int responseIndex = 0;
                final byte[] responseBuf = new byte[512];
                for (byte headerSym : headerBuf) {
                    responseBuf[responseIndex++] = headerSym;
                }
                List<DnsQuestion> dnsQuestions = new ArrayList<>(5);
                for (int i = 0; i < questionsAmount; i++) {
                    DnsQuestion question = processingService.getQuestionFromRequest(buf,
                        responseIndex);
                    for (byte questionSym : question.getEncodedQuestion()) {
                        responseBuf[responseIndex++] = questionSym;
                    }
                    dnsQuestions.add(question);
                }
                answerProcessStrategy.answer(buf, responseBuf, responseIndex, dnsQuestions);
                final DatagramPacket packetResponse = new DatagramPacket(responseBuf,
                    responseBuf.length, packet.getSocketAddress());
                serverSocket.send(packetResponse);
            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
    }
}