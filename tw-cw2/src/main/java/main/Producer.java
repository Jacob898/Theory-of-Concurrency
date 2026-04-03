package main;

import java.util.concurrent.TimeUnit;

class Producer extends Thread {
    private Buffer _buf ;
    private String name;

    public Producer ( Buffer buf, String name ) {
        this._buf = buf ;
        this.name = name;
    }

    public void run () {
        for (int i = 0; i < 10; ++ i ) {
            int productNumber = UnikalneNumery.nowyID();
            _buf.put(productNumber, name);
        }

        try {
            TimeUnit.MILLISECONDS.sleep( 800);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
 }

