package entity;

import java.nio.charset.StandardCharsets;

public class DnsAnswer {

    private byte[] name;
    private short type;
    private short classElem;
    private int ttl;
    private short length;
    private String data;

    public void setName(byte[] name) {
        this.name = name;
    }

    public void setType(short type) {
        this.type = type;
    }

    public void setClassElem(short classElem) {
        this.classElem = classElem;
    }

    public void setTtl(int ttl) {
        this.ttl = ttl;
    }

    public void setLength(short length) {
        this.length = length;
    }

    public void setData(String data) {
        this.data = data;
    }

    public byte[] getEncodedAnswer() {
        int bufSize = name.length + 11 + length;
        byte[] response = new byte[bufSize];
        int respIndex = 0;
        for(byte nameByte : name){
            response[respIndex++] = nameByte;
        }
        //Leave null byte after name labels
        respIndex++;

        //Add type
        response[respIndex++] = (byte) (type >> 8);
        response[respIndex++] = (byte) type;
        //Add class
        response[respIndex++] = (byte) (classElem >> 8);
        response[respIndex++] = (byte) classElem;
        //Add TTL
        response[respIndex++] = (byte) (ttl >> 24);
        response[respIndex++] = (byte) (ttl >> 16);
        response[respIndex++] = (byte) (ttl >> 8);
        response[respIndex++] = (byte) ttl;
        //Add data length
        response[respIndex++] = (byte) (length >> 8);
        response[respIndex++] = (byte) length;
        //Add data
        for (String splatElem : data.split("\\.")) {
            //response[respIndex++] = (byte) splatElem.length();
            response[respIndex++] = Byte.parseByte(splatElem);
        }
        return response;
    }
}
