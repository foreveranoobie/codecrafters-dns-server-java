package entity;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class DnsQuestion {

    private String nameElem;
    private byte[] nameElemByteEncoded;
    private short typeElem;
    private short classElem;

    public String getNameElem() {
        return nameElem;
    }

    public byte[] getNameElemByteEncoded(){
        if(nameElemByteEncoded == null){
            nameElemByteEncoded = new byte[nameElem.length()];
            int index = 0;
            for(char sym : nameElem.toCharArray()) {
                nameElemByteEncoded[index++] = (byte) sym;
            }
            return nameElemByteEncoded;
        } else {
            return nameElemByteEncoded;
        }
    }

    public void setNameElem(String nameElem) {
        this.nameElem = nameElem;
    }

    public short getTypeElem() {
        return typeElem;
    }

    public void setTypeElem(short typeElem) {
        this.typeElem = typeElem;
    }

    public short getClassElem() {
        return classElem;
    }

    public void setClassElem(short classElem) {
        this.classElem = classElem;
    }

    public byte[] getEncodedQuestion() {
        //Length size of name section + first label length byte +  null byte + type and class params (4 bytes)
        int bufSize = nameElem.length() + 5;
        byte[] response = new byte[bufSize];
        int respIndex = 0;
        for(char sym : nameElem.toCharArray()) {
            response[respIndex++] = (byte) sym;
        }
        //Leave null byte after name labels
        respIndex++;

        //Add type
        response[respIndex++] = (byte) (typeElem >> 8);
        response[respIndex++] = (byte) typeElem;
        //Add class
        response[respIndex++] = (byte) (classElem >> 8);
        response[respIndex++] = (byte) classElem;
        return response;
    }
}
