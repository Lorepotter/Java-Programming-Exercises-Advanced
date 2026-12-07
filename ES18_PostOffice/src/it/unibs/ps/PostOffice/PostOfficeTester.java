package it.unibs.ps.PostOffice;

public class PostOfficeTester {
    public static void main(String[] args) {
        Resource r = new Resource();
        PostMan postMan = new PostMan(r, 0);
        Robot robot = new Robot(r);
        postMan.start();
        robot.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        postMan.interrupt();
        robot.interrupt();
    }
}
