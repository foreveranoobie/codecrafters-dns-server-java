from scapy.all import DNS, DNSQR, IP, UDP, sr1

query = (
    IP(dst="127.0.0.1")
    / UDP(dport=2053)
    / DNS(id=1234, rd=1, qd=[DNSQR(qname="mail.google.com"), DNSQR(qname="drive.google.com"), DNSQR(qname="wikipedia.org")])
)

response = sr1(query)
print(response[DNS].an)