package Model.Workers;

import Model.Products.Vaccine;

/***
 * rozhranie pre metódy pracovníkov
 */
public interface WorkerMethods {
    /***
     * definícia metódy work
     * @param w pracovník
     * @param v vakcína
     * @param time čas procesu
     * @return vypočítaný čas výroby po odpracovaní daného pracovníka
     * @throws InterruptedException
     */
    int work(Worker w, Vaccine v, int time) throws InterruptedException;
}
