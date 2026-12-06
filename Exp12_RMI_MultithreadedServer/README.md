# Experiment 12

**Implement a multi-threaded server using Java RMI to handle concurrent client requests.**

## Program
- [program/Hello.java](program/Hello.java)
- [program/Server.java](program/Server.java)
- [program/Client.java](program/Client.java)

## Test case outputs

### Test Case 1: Normal: 5 clients, 2000 ms task each (server console, then client console)

![Test Case 1: Normal: 5 clients, 2000 ms task each (server console, then client console)](screenshots/TC01a.jpg)

![Test Case 1: Normal: 5 clients, 2000 ms task each (server console, then client console)](screenshots/TC01b.jpg)


### Test Case 2: Boundary: single client (1000 ms)

![Test Case 2: Boundary: single client (1000 ms)](screenshots/TC02.jpg)


### Test Case 3: Edge case: no clients

![Test Case 3: Edge case: no clients](screenshots/TC03.jpg)


### Test Case 4: Large load: 50 clients, 1000 ms each (client console, then server console)

![Test Case 4: Large load: 50 clients, 1000 ms each (client console, then server console)](screenshots/TC04a.jpg)

![Test Case 4: Large load: 50 clients, 1000 ms each (client console, then server console)](screenshots/TC04b.jpg)


### Test Case 5: Client started before server

![Test Case 5: Client started before server](screenshots/TC05.jpg)


### Test Case 6: Rebind on restart: server terminated and restarted, then 2 clients

![Test Case 6: Rebind on restart: server terminated and restarted, then 2 clients](screenshots/TC06a.jpg)

![Test Case 6: Rebind on restart: server terminated and restarted, then 2 clients](screenshots/TC06b.jpg)


### Test Case 7: Long-running task: 1 client, 10000 ms

![Test Case 7: Long-running task: 1 client, 10000 ms](screenshots/TC07.jpg)


### Test Case 8: Same client ID: 3 clients as "Krishanth-A"

![Test Case 8: Same client ID: 3 clients as "Krishanth-A"](screenshots/TC08.jpg)


### Test Case 9: Registry port already bound (second server instance)

![Test Case 9: Registry port already bound (second server instance)](screenshots/TC09.jpg)


### Test Case 10: Mixed task durations: 500 to 3000 ms

![Test Case 10: Mixed task durations: 500 to 3000 ms](screenshots/TC10.jpg)

