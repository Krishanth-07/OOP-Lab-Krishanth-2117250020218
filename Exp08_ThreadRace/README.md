# Experiment 8

**Implement a multi-threaded program to simulate a race between two threads.**

## Program
- [program/RaceSimulation.java](program/RaceSimulation.java)

## Test case outputs

### Test Case 1: Normal race (200 ms, 200 ms, A starts)

![Test Case 1: Normal race (200 ms, 200 ms, A starts)](screenshots/TC01.jpg)


### Test Case 2: Runner A starts first (200 ms, 400 ms)

![Test Case 2: Runner A starts first (200 ms, 400 ms)](screenshots/TC02.jpg)


### Test Case 3: Runner B starts first (400 ms, 200 ms)

![Test Case 3: Runner B starts first (400 ms, 200 ms)](screenshots/TC03.jpg)


### Test Case 4: Equal delay (500 ms each)

![Test Case 4: Equal delay (500 ms each)](screenshots/TC04.jpg)


### Test Case 5: Different delays (A 200 ms, B 600 ms)

![Test Case 5: Different delays (A 200 ms, B 600 ms)](screenshots/TC05.jpg)


### Test Case 6: Long delay (1000 ms each)

![Test Case 6: Long delay (1000 ms each)](screenshots/TC06.jpg)


### Test Case 7: Verify completion (300 ms each)

![Test Case 7: Verify completion (300 ms each)](screenshots/TC07.jpg)


### Test Case 8: Multiple executions with the same delay (250 ms, two runs: winner changes)

![Test Case 8: Multiple executions with the same delay (250 ms, two runs: winner changes)](screenshots/TC08a.jpg)

![Test Case 8: Multiple executions with the same delay (250 ms, two runs: winner changes)](screenshots/TC08b.jpg)


### Test Case 9: Simultaneous finish (250 ms each)

![Test Case 9: Simultaneous finish (250 ms each)](screenshots/TC09.jpg)


### Test Case 10: Winner flag validation (100 ms each, B starts)

![Test Case 10: Winner flag validation (100 ms each, B starts)](screenshots/TC10.jpg)

