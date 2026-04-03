package main;

public class SymulacjaPK {
    public static void main ( String [] args ) {
        Buffer buf = new Buffer(5) ;

        Producer p1 = new Producer(buf, "P1") ;
       Producer p2 = new Producer(buf, "P2") ;
       Producer p3 = new Producer(buf, "P3") ;
        Consumer c1 = new Consumer(buf, "C1") ;
        Consumer c2 = new Consumer(buf, "C2") ;
       Consumer c3 = new Consumer(buf, "C3") ;

        p1.start() ;
       p2.start() ;
        p3.start() ;
        c1.start() ;
      c2.start() ;
      c3.start() ;
    }
}
