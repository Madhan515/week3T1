package Taskw3;

interface MediaPlayer {

    void play();

    void pause();

    void stop();
}

class AudioPlayer implements MediaPlayer {

    String status = "Stopped";

    @Override
    public void play() {
        status = "Playing";
        System.out.println("Audio is playing...");
        System.out.println("Audio Status: " + status);
    }

    @Override
    public void pause() {
        status = "Paused";
        System.out.println("Audio is paused.");
        System.out.println("Audio Status: " + status);
    }

    @Override
    public void stop() {
        status = "Stopped";
        System.out.println("Audio stopped.");
        System.out.println("Audio Status: " + status);
    }
}
class VideoPlayer implements MediaPlayer {

    String status = "Stopped";

    @Override
    public void play() {
        status = "Playing";
        System.out.println("Video is playing...");
        System.out.println("Video Status: " + status);
    }

    @Override
    public void pause() {
        status = "Paused";
        System.out.println("Video is paused.");
        System.out.println("Video Status: " + status);
    }

    @Override
    public void stop() {
        status = "Stopped";
        System.out.println("Video stopped.");
        System.out.println("Video Status: " + status);
    }
}
class OnlineStreamingPlayer implements MediaPlayer {

    String status = "Stopped";

    @Override
    public void play() {
        status = "Playing";
        System.out.println("Online streaming started...");
        System.out.println("Streaming Status: " + status);
    }

    @Override
    public void pause() {
        status = "Paused";
        System.out.println("Online streaming paused.");
        System.out.println("Streaming Status: " + status);
    }

    @Override
    public void stop() {
        status = "Stopped";
        System.out.println("Online streaming stopped.");
        System.out.println("Streaming Status: " + status);
    }
}
public class MediaPlayerApplication {

    public static void main(String[] args) {

        AudioPlayer audio = new AudioPlayer();
        VideoPlayer video = new VideoPlayer();
        OnlineStreamingPlayer online = new OnlineStreamingPlayer();

        System.out.println("----- AUDIO PLAYER -----");
        audio.play();
        audio.pause();
        audio.stop();

        System.out.println("\n----- VIDEO PLAYER -----");
        video.play();
        video.pause();
        video.stop();

        System.out.println("\n----- ONLINE STREAMING PLAYER -----");
        online.play();
        online.pause();
        online.stop();

        System.out.println("\n----- INTERFACE POLYMORPHISM -----");

        MediaPlayer player;

        player = new AudioPlayer();
        player.play();
        player.pause();
        player.stop();

        player = new VideoPlayer();
        player.play();
        player.pause();
        player.stop();

        player = new OnlineStreamingPlayer();
        player.play();
        player.pause();
        player.stop();
    }
}
