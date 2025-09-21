package entity;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

public class DnsQuestionUnitTest {
    @Test
    public void justTest(){
        ByteBuffer buffer = ByteBuffer.allocate(512);
        byte[] firstbuf = new byte[10];
        for(byte i = 0; i < 9; i++){
            firstbuf[i] = i;
        }
        buffer.put(firstbuf);
        byte[] secBuf = new byte[15];
        for(byte i = 2; i < 9; i++){
            secBuf[i] = i;
        }
        buffer.put(secBuf);
        System.out.println(secBuf);
    }

    @Test
    public void shouldReturnCorrectResponse_whenGetEncodedQuestion_givenGoogleHostname(){
        //given
        DnsQuestion dnsQuestion = new DnsQuestion();
        dnsQuestion.setNameElem("google.com");
        String expectedResultString = "\\x06google\\x03com\\x00";
        byte[] expectedResult = convertStringToByteArray512(expectedResultString);

        //when
        byte[] actualResult = dnsQuestion.getEncodedQuestion();

        //then
        assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void shouldReturnCorrectResponse_whenGetEncodedQuestion_givenCodecraftersHostname(){
        //given
        DnsQuestion dnsQuestion = new DnsQuestion();
        dnsQuestion.setNameElem("codecrafters.io");
        dnsQuestion.setTypeElem((short) 1);
        dnsQuestion.setClassElem((short) 1);
        byte[] expectedResult = new byte[21];
        expectedResult[0] = 12;
        int index = 1;
        for(byte sym : "codecrafters".getBytes(StandardCharsets.UTF_8)) {
            expectedResult[index++] = sym;
        }
        expectedResult[13] = 2;
        index = 14;
        for(byte sym : "io".getBytes(StandardCharsets.UTF_8)) {
            expectedResult[index++] = sym;
        }

        index++;
        index++;
        expectedResult[index++] = 1;
        index++;
        expectedResult[index++] = 1;

        //when
        byte[] actualResult = dnsQuestion.getEncodedQuestion();

        //then
        assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void shouldReturnCorrectResponse_whenGetEncodedQuestion_givenAppCodecraftersHostname(){
        //given
        DnsQuestion dnsQuestion = new DnsQuestion();
        dnsQuestion.setNameElem("app.codecrafters.io");
        String expectedResultString = "\\x03app\\x0ccodecrafters\\x02io\\x00";
        byte[] expectedResult = convertStringToByteArray512(expectedResultString);

        //when
        byte[] actualResult = dnsQuestion.getEncodedQuestion();

        //then
        assertArrayEquals(expectedResult, actualResult);
    }

    @Test
    public void shouldReturnCorrectResponse_whenGetEncodedQuestion_givenGoogleHostnameAndTypeTxtAndClassHs(){
        //given
        DnsQuestion dnsQuestion = new DnsQuestion();
        dnsQuestion.setClassElem((short) 4);
        dnsQuestion.setTypeElem((short) 16);
        dnsQuestion.setNameElem("google.com");
        String expectedResultString = String.format("\\x06google\\x03com\\x00%c00%c", 1, 4);
        byte[] expectedResult = convertStringToByteArray512(expectedResultString);

        //when
        byte[] actualResult = dnsQuestion.getEncodedQuestion();

        //then
        assertArrayEquals(expectedResult, actualResult);
    }

    private byte[] convertStringToByteArray512(String str){
        byte[] result = new byte[512];
        int index = 0;
        for (char sym : str.toCharArray()){
            result[index++] = (byte) sym;
        }
        return result;
    }
}
