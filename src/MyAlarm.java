import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MyAlarm {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String filepath = "C:/Users/MUTHUKUMAR/IdeaProjects/MyAlarm/src/Pillow_Talk-621104-mobiles24.wav";

        LocalTime time = null;
        DateTimeFormatter dt = DateTimeFormatter.ofPattern("HH:mm:ss");
        while (time == null) {
            try {
                System.out.print("Enter the time for Alarm to ring(HH:MM:SS) : ");
                String usertime = sc.nextLine();

                time = LocalTime.parse(usertime, dt);
                System.out.println("Alarm set for " + time);

            } catch (DateTimeParseException e) {
                System.out.println("Wrong format. Please use 'HH:MM:SS' format");
            }
        }
        LocalDateTime ldt = LocalDateTime.now();
        LocalDateTime ldtAlarm = LocalDateTime.of(LocalDate.now(),time);
        if(ldtAlarm.isBefore(ldt)){
            ldtAlarm = ldtAlarm.plusDays(1);
            System.out.println("Alarm set for tomorrow " + time);
        }

            RunAlarm ra = new RunAlarm(ldtAlarm,filepath,sc);
            Thread t1 = new Thread(ra);
            t1.start();





        /*File file = new File("Pillow_Talk-621104-mobiles24.wav");
        String path = file.getAbsolutePath();
        System.out.println(path);

         */








    }
}
