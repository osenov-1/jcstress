package jcstress;

import org.openjdk.jcstress.annotations.*;
import org.openjdk.jcstress.infra.results.II_Result;

@JCStressTest
@Outcome(id = "1, 1", expect = Expect.FORBIDDEN, desc = "Failed to read from memory")
@Outcome(id = "1, 2", expect = Expect.FORBIDDEN, desc = "Failed to read from memory")
@Outcome(id = "2, 1", expect = Expect.FORBIDDEN, desc = "Failed to read from memory")
@Outcome(id = "2, 2", expect = Expect.ACCEPTABLE, desc = "Ok")
@State
public class SynchronizedGetIncrement {
    private int i = 0;
    private int j = 0;

    @Actor
    void actor2() {
        synchronized (SynchronizedGetIncrement.class) {
            i++;
            j++;
        }
    }

    @Actor
    void actor1() {
        synchronized (SynchronizedGetIncrement.class) {
            i++;
            j++;
        }
    }

    @Arbiter
    void arbiter(II_Result r) {
        r.r1 = i;
        r.r2 = j;
    }
}
