import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;

/** Консольная версия лабораторной работы 1: три режима Timer / TimerTask. */
public class TimerConsole {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static PrintWriter file;

    private static synchronized void log(String message) {
        String line = LocalTime.now().format(TIME) + "  " + message;
        System.out.println(line);
        file.println(line);
        file.flush();
    }

    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length > 0 ? args[0] : "timers.log");
        file = new PrintWriter(Files.newBufferedWriter(path, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND));
        log("Запуск таймеров");

        // 1. Реакция через заданный промежуток времени (один раз через 5 с)
        Timer delayed = new Timer("delayed");
        delayed.schedule(new TimerTask() {
            @Override public void run() {
                log("Таймер 1: прошло 5 секунд");
                delayed.cancel();
            }
        }, 5000);

        // 2. Реакция в течение заданного времени (обратный отсчёт 10 с)
        Timer countdown = new Timer("countdown");
        countdown.scheduleAtFixedRate(new TimerTask() {
            private int left = 10;
            @Override public void run() {
                if (left >= 0) {
                    log("Таймер 2: осталось " + left-- + " с");
                } else {
                    log("Таймер 2: отсчёт завершён");
                    countdown.cancel();
                }
            }
        }, 0, 1000);

        // 3. Реакция с заданным периодом (каждые 2 с); останавливается после 6 срабатываний
        Timer periodic = new Timer("periodic");
        periodic.scheduleAtFixedRate(new TimerTask() {
            private int count;
            @Override public void run() {
                log("Таймер 3: срабатывание " + ++count);
                if (count == 6) {
                    periodic.cancel();
                }
            }
        }, 0, 2000);
        // программа завершается сама, когда отменены все три таймера
    }
}
