# Experiment 10

**Create a simple Java program to establish a client-server connection using sockets.**

## Program
- [program/Server.java](program/Server.java)
- [program/Client.java](program/Client.java)

## Test case outputs

### Test Cases 1, 2, 4, 7, 8: Client sends "Hello Server, I am Krishanth (2117250020218)", connects, gets the reply, shows host/IP and closes (client console, then server console)

![Test Cases 1, 2, 4, 7, 8: Client sends "Hello Server, I am Krishanth (2117250020218)", connects, gets the reply, shows host/IP and closes (client console, then server console)](screenshots/TC1_2_4_7_8a.jpg)

![Test Cases 1, 2, 4, 7, 8: Client sends "Hello Server, I am Krishanth (2117250020218)", connects, gets the reply, shows host/IP and closes (client console, then server console)](screenshots/TC1_2_4_7_8b.jpg)


### Test Case 3: Client run with no server running

![Test Case 3: Client run with no server running](screenshots/TC03.jpg)


### Test Case 5: Unreachable host (krishanth-server.invalid)

![Test Case 5: Unreachable host (krishanth-server.invalid)](screenshots/TC05.jpg)


### Test Case 6: Second server instance on port 5000 (port conflict)

![Test Case 6: Second server instance on port 5000 (port conflict)](screenshots/TC06.jpg)


### Test Case 9: Client sends an empty message (client console, then server console showing "Received:" blank)

![Test Case 9: Client sends an empty message (client console, then server console showing "Received:" blank)](screenshots/TC09a.jpg)

![Test Case 9: Client sends an empty message (client console, then server console showing "Received:" blank)](screenshots/TC09b.jpg)


### Test Case 10: Multiple sequential clients (third client, then server console after serving all three)

![Test Case 10: Multiple sequential clients (third client, then server console after serving all three)](screenshots/TC10a.jpg)

![Test Case 10: Multiple sequential clients (third client, then server console after serving all three)](screenshots/TC10b.jpg)

