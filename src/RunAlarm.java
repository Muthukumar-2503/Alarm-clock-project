import javax.sound.sampled.*;
import java.io.File;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class RunAlarm implements Runnable {
    private final LocalDateTime lt;
    private final String fp;
    Scanner sc;

    public RunAlarm(LocalDateTime lt, String fp, Scanner sc) {
        this.lt = lt;
        this.fp = fp;
        this.sc= sc;
    }

    @Override
    public void run() {
        while (LocalDateTime.now().isBefore(lt)) {
            try {
                int hour = LocalTime.now().getHour();
                int minutes = LocalTime.now().getMinute();
                int seconds = LocalTime.now().getSecond();
                Thread.sleep(1000);
                System.out.printf("\r%02d:%02d:%02d", hour, minutes, seconds);

            } catch (InterruptedException e) {
                System.out.println("Something got interrupted");
            }
        }
        System.out.println("\nAlarm noises");
        playsound(fp,sc);
        }
    private void playsound(String fp,Scanner sc){
        File f = new File(fp);
        try(AudioInputStream au = AudioSystem.getAudioInputStream(f)){
            Clip c1 = AudioSystem.getClip();
            c1.open(au);
            c1.loop(c1.LOOP_CONTINUOUSLY);
            c1.start();
            System.out.println("Please press 'ENTER' in your system to stop the Alarm!");
            sc.nextLine();
            c1.stop();
            sc.close();

        }
        catch(UnsupportedAudioFileException e){
            System.out.println("unsupported audio format");
        }
        catch(LineUnavailableException e){
            System.out.println("Audio is unavailable");
        }
        catch(Exception e){
            e.printStackTrace();
        }


    }
}