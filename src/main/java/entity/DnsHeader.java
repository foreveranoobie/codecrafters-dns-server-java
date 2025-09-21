package entity;

public class DnsHeader {
    private short id;
    private byte qr;
    private byte opcode;
    private byte aa;
    private byte tc;
    private byte rd;
    private byte ra;
    private byte z;
    private byte rcode;
    private short qdcount;
    private short ancount;
    private short nscount;
    private short arcount;

    public short getId() {
        return id;
    }

    public void setId(short id) {
        this.id = id;
    }

    public byte getQr() {
        return qr;
    }

    public void setQr(byte qr) {
        this.qr = qr;
    }

    public byte getOpcode() {
        return opcode;
    }

    public void setOpcode(byte opcode) {
        this.opcode = opcode;
    }

    public byte getAa() {
        return aa;
    }

    public void setAa(byte aa) {
        this.aa = aa;
    }

    public byte getTc() {
        return tc;
    }

    public void setTc(byte tc) {
        this.tc = tc;
    }

    public byte getRd() {
        return rd;
    }

    public void setRd(byte rd) {
        this.rd = rd;
    }

    public byte getRa() {
        return ra;
    }

    public void setRa(byte ra) {
        this.ra = ra;
    }

    public byte getZ() {
        return z;
    }

    public void setZ(byte z) {
        this.z = z;
    }

    public byte getRcode() {
        return rcode;
    }

    public void setRcode(byte rcode) {
        this.rcode = rcode;
    }

    public short getQdcount() {
        return qdcount;
    }

    public void setQdcount(short qdcount) {
        this.qdcount = qdcount;
    }

    public short getAncount() {
        return ancount;
    }

    public void setAncount(short ancount) {
        this.ancount = ancount;
    }

    public short getNscount() {
        return nscount;
    }

    public void setNscount(short nscount) {
        this.nscount = nscount;
    }

    public short getArcount() {
        return arcount;
    }

    public void setArcount(short arcount) {
        this.arcount = arcount;
    }

    public byte[] mapToByteArray(){
        byte[] response = new byte[12];
        response[0] = (byte) (id >> 8);
        response[1] = (byte) id;
        byte thirdByte = (byte) (qr << 7);
        thirdByte |= (byte) (opcode << 3);
        thirdByte |= (byte) (aa << 2);
        thirdByte |= (byte) (tc << 1);
        thirdByte |= (byte) (rd & 1);
        response[2] = thirdByte;
        byte fourthByte = (byte) (ra << 7);
        fourthByte |= (byte) (z << 4);
        fourthByte |= rcode;
        response[3] = fourthByte;
        response[4] = (byte) (qdcount >> 8);
        response[5] = (byte) qdcount;
        response[6] = (byte) (ancount >> 8);
        response[7] = (byte) ancount;
        response[8] = (byte) (nscount >> 8);
        response[9] = (byte) nscount;
        response[10] = (byte) (arcount >> 8);
        response[11] = (byte) arcount;
        return response;
    }
}
