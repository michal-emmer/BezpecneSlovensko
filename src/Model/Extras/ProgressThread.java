package Model.Extras;

/***
 * vlákno, ktoré sa vytvorí pre simuláciu času výskumu/testovania/výroby
 */
public class ProgressThread extends Thread {
    private final int time;
    /***
     * konštruktor dostane čas daného procesu výroby
     * @param time čas simulácie
     */
    public ProgressThread (int time) {
        this.time = time;
    }

    /***
     * metóda na spustenie vlákna
     */
    @Override
    public void run() {
        System.out.println("Remaining seconds:\n");
        // do konzoly v cykle simuluje zostávajúci čas procesu výskumu/testovania/výroby
        for (int i = time; i > 0; i--) {
            System.out.println(i + "\n");
            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Done!\n");
    }

}
