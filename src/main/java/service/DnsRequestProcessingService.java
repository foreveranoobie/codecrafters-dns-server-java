package service;

import entity.DnsAnswer;
import entity.DnsHeader;
import entity.DnsQuestion;
import java.util.LinkedList;

public class DnsRequestProcessingService {

    public DnsHeader getHeaderValuesFromRequest(byte[] request) {
        DnsHeader header = new DnsHeader();
        int requestCounterIndex = 0;
        //Parse ID - sent in request
        short id = (short) (request[requestCounterIndex++] << 8);
        id |= (short) (request[requestCounterIndex++] & 255);
        header.setId(id);
        //Parse QR - constant 1
        header.setQr((byte) 1);
        //Parse OPCODE - sent in request
        byte opcodeVal = (byte) (request[requestCounterIndex] >> 3 & 15);
        header.setOpcode(opcodeVal);
        // Parse AA - constant
        // Parse TC - constant
        // Parse RD - sent in request
        header.setRd((byte) (request[requestCounterIndex++] & 1));
        //RA - constant
        //Z - constant
        //RCODE - conditional
        if (opcodeVal != 0) {
            header.setRcode((byte) 4);
        }
        int qdCount = ((request[4] & 0xFF) << 8) | (request[5] & 0xFF);
        header.setQdcount((short) qdCount);
        header.setAncount((short) qdCount);
        //NSCOUNT - constant
        //ARCOUNT - constant
        return header;
    }

    public DnsQuestion getQuestionFromRequest(byte[] request, int index) {
        DnsQuestion dnsQuestion = new DnsQuestion();
        //Parse name
        StringBuilder nameString = new StringBuilder();
        int nameStartIndex = index;
        while (request[index] != 0) {
            if(request[index] == -64){
                int encIndex = request[++index];
                index++;
                while(request[encIndex] != 0) {
                    nameString.append((char) request[encIndex++]);
                }
            } else {
                nameString.append((char) request[index++]);
            }
        }
        dnsQuestion.setNameElem(nameString.toString());
        dnsQuestion.setClassElem((short) 1);
        dnsQuestion.setTypeElem((short) 1);
        return dnsQuestion;
    }
}
