# hand-recognition

A small Java experiment with OpenCV through JavaCV. It reads your webcam and converts every frame to HSV. Then it keeps only the pixels inside a colour range and looks for the outlines of what's left. The resulting mask shows up live in a window, and the console prints how many shapes it found in each frame.

The colour range is hardcoded in `Main.java` as `lowerSkin` and `upperSkin` (HSV 40,50,50 to 80,255,255, which is a band of green). To track your hand, change those values to match your skin and your lighting.

## Run it

You need JDK 24 and Maven. JavaCV downloads the native OpenCV libraries for your platform, so the first build takes a while.

```
cd Hand-Recognition-Tool
mvn compile exec:java -Dexec.mainClass=org.example.Main
```

On macOS your terminal also needs camera access, which you can allow under System Settings, Privacy & Security, Camera.
