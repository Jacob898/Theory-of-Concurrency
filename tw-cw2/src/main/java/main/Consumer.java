package main;

import java.util.concurrent.TimeUnit;

public class Consumer extends Thread{
    private Buffer _buf ;
    private String name;

    public Consumer ( Buffer buf, String name ) {
        this._buf = buf ;
        this.name = name;
    }

    public void run () {
        for (int i = 0; i < 10; ++ i ) {
            _buf.get(name);

            try{
                TimeUnit.MILLISECONDS.sleep( 700);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
