package helper;

import entity.DnsAnswer;
import entity.DnsQuestion;

public class DnsRequestHelper {

    public int writeAnswerSectionToResponseBuffer(byte[] responseBuffer, byte[] answerSection,
        int responseBufferOffsetIndex, int answerSectionOffsetIndex, int lengthOfAnswerSection,
        byte[] nameLabel) {
        //Write decoded name label if answer is encoded
        if (answerSection[answerSectionOffsetIndex] == -64) {
            for (int i = 0; i < nameLabel.length; i++) {
                responseBuffer[responseBufferOffsetIndex++] = nameLabel[i];
            }
            //Shift 2 bytes in answer section offset index
            answerSectionOffsetIndex += 2;
            //Reduce size of answer section as name is already written
            lengthOfAnswerSection -= 2;
            //Add null byte for response buffer offset
            responseBufferOffsetIndex++;
        }
        for (int i = 0; i < lengthOfAnswerSection; i++) {
            responseBuffer[responseBufferOffsetIndex++] = answerSection[i
                + answerSectionOffsetIndex];
        }
        return responseBufferOffsetIndex;
    }

    public int getAnswerSectionLength(DnsQuestion question, byte[] data, int startOfSection) {
        int nameLabelLength = question.getNameElemByteEncoded().length + 1;
        //If answer is encoded - name label length == 1
        if (data[startOfSection] == -64) {
            return 16;
        } else {
            return nameLabelLength + 14;
        }
    }

    public byte[] fillBufferForDnsResolveRequest(byte[] buf, int requestLen){
        byte[] resolveBuffer = new byte[512];
        if (requestLen >= 0)
            System.arraycopy(buf, 0, resolveBuffer, 0, requestLen);
        resolveBuffer[5] = 1;
        resolveBuffer[7] = 1;
        return resolveBuffer;
    }
}
