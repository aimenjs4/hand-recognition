package org.example;
import org.bytedeco.javacv.*;
import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_imgproc.*;
import static org.bytedeco.opencv.global.opencv_core.*;
import static org.bytedeco.opencv.global.opencv_imgproc.*;
import org.bytedeco.opencv.opencv_core.Mat;
import javax.swing.*;


public class Main {


    public static void main(String[] args) throws FrameGrabber.Exception, InterruptedException {


        Mat lowerSkin = new Mat(1, 1, CV_8UC3, new Scalar(40, 50, 50, 0));
        Mat upperSkin = new Mat(1, 1, CV_8UC3, new Scalar(80, 255, 255, 0));


        FrameGrabber grabber = new OpenCVFrameGrabber(0);
        grabber.start();

        CanvasFrame canvasFrame = new CanvasFrame("Web Cam");
        canvasFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        OpenCVFrameConverter.ToIplImage converter = new OpenCVFrameConverter.ToIplImage();

        //Converting into Mat

        OpenCVFrameConverter.ToMat converter2 = new OpenCVFrameConverter.ToMat();
        Frame frame = grabber.grab();




        // While Loop for Camera
        while (canvasFrame.isVisible() && (frame = grabber.grab()) != null) {

            Mat mat = converter2.convert(frame);
            Mat hsvMat = new Mat();
            cvtColor(mat, hsvMat, COLOR_BGR2HSV);



            Mat mask = new Mat();
            inRange (hsvMat, lowerSkin, upperSkin, mask);
            MatVector contours = new MatVector();
            Mat hierarchy = new Mat();
            findContours(mask, contours, hierarchy, RETR_EXTERNAL, CHAIN_APPROX_SIMPLE);


            System.out.println("Found " + contours.size() + " Shapes");

            Frame maskFrame = converter2.convert(mask);
            canvasFrame.showImage(maskFrame);




            Thread.sleep(30);

        }








    }
}
