package jcstress;

import org.openjdk.jcstress.annotations.*;
import org.openjdk.jcstress.infra.results.II_Result;

@JCStressTest
@Outcome(id = "1, 1", expect = Expect.ACCEPTABLE, desc = "Ok")
@State
@Description("Prove writes to non-volatile are also written to memory when synchronized block write occurs. Happens before guarantee for synchronized.")
public class SynchronizedHappensBeforeGuarantee {
    private int i = 0;
    private int j = 0;

    @Actor
    void actor2() {
        i = 1;
        synchronized (SynchronizedHappensBeforeGuarantee.class) {
            j = 1; //this write will force i to memory
        }
    }

    @Actor
    void actor1() {
        //save a copy of the variables locally in the thread
        int copyJ;
        synchronized (SynchronizedHappensBeforeGuarantee.class) {
            copyJ = j; //this read will force read i from mem
        }
        int copyI = i;
        if (copyJ == 1 && copyI == 0) {
            i = 2;
        }
    }

    @Arbiter
    synchronized void arbiter(II_Result r) {
        r.r1 = i;
        r.r2 = j;
    }
}
