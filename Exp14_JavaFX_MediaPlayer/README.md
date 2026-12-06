# Experiment 14

**Create a JavaFX application for a basic media player with play, pause, and stop functionalities.**

## Program
- [program/Exp14.java](program/Exp14.java)

## Test case outputs

### Test Case 1: Normal: valid media file loaded, click Play

![Test Case 1: Normal: valid media file loaded, click Play](screenshots/TC01.jpg)


### Test Case 2: Boundary (immediate stop): Play, then Stop at once

![Test Case 2: Boundary (immediate stop): Play, then Stop at once](screenshots/TC02.jpg)


### Test Case 3: Edge case (pause before play): Pause with no media loaded

![Test Case 3: Edge case (pause before play): Pause with no media loaded](screenshots/TC03.jpg)


### Test Case 4: Large file: 2-hour video plays, then seek to 1:49:14

![Test Case 4: Large file: 2-hour video plays, then seek to 1:49:14](screenshots/TC04a.jpg)

![Test Case 4: Large file: 2-hour video plays, then seek to 1:49:14](screenshots/TC04b.jpg)


### Test Case 5: Invalid file path: missing_krishanth.mp4

![Test Case 5: Invalid file path: missing_krishanth.mp4](screenshots/TC05.jpg)


### Test Case 6: Repeated toggling: Pause, Play, Pause

![Test Case 6: Repeated toggling: Pause, Play, Pause](screenshots/TC06a.jpg)

![Test Case 6: Repeated toggling: Pause, Play, Pause](screenshots/TC06b.jpg)

![Test Case 6: Repeated toggling: Pause, Play, Pause](screenshots/TC06c.jpg)


### Test Case 7: Stop then replay: Stop, then Play again

![Test Case 7: Stop then replay: Stop, then Play again](screenshots/TC07a.jpg)

![Test Case 7: Stop then replay: Stop, then Play again](screenshots/TC07b.jpg)


### Test Case 8: Unsupported format: not_media.txt

![Test Case 8: Unsupported format: not_media.txt](screenshots/TC08.jpg)


### Test Case 9: Seek via slider: click at 70% while playing

![Test Case 9: Seek via slider: click at 70% while playing](screenshots/TC09.jpg)


### Test Case 10: Status label sync: PLAYING, PAUSED, STOPPED (from the runs above)

![Test Case 10: Status label sync: PLAYING, PAUSED, STOPPED (from the runs above)](screenshots/TC10a.jpg)

![Test Case 10: Status label sync: PLAYING, PAUSED, STOPPED (from the runs above)](screenshots/TC10b.jpg)

![Test Case 10: Status label sync: PLAYING, PAUSED, STOPPED (from the runs above)](screenshots/TC10c.jpg)

