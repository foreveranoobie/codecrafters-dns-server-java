# codecrafters-dns-server-java
Completed task from https://app.codecrafters.io/courses/dns-server/overview

# Dns request processor
Processes base DNS request consisting of Header, Question and Answer. Questions and Answers can be more than 1

# Running the processor
Start the application using Main class as an entry point.
Application has 2 modes:
1. Forwarding to resolver mode. When DNS request is received it is forwarded to DNS resolver which gives real IP address of requested resource.
To launch an app in a resolver mode add -Dresolver host:port to JVM arguments

2. Default mode. It mocks all answers with IP 8.8.8.8. No parameters or arguments are required

# Custom DNS query creator
There is a Python script in `dns request` folder. Using this script you can create own proper DNS encoded query which will be sent to the application. So that it makes it easy to test the application.

**Note** you need to install `scapy` library in order to successfully execute the script