package jcstress;

import org.openjdk.jcstress.annotations.*;
import org.openjdk.jcstress.infra.results.II_Result;

@JCStressTest
@Outcome(id = "1, 1", expect = Expect.ACCEPTABLE, desc = "Failed to read from memory")
@Outcome(id = "1, 2", expect = Expect.ACCEPTABLE, desc = "Failed to read from memory")
@Outcome(id = "2, 1", expect = Expect.ACCEPTABLE, desc = "Failed to read from memory")
@Outcome(id = "2, 2", expect = Expect.ACCEPTABLE, desc = "Ok")
@State
@Description("Basic test to prove get and increment fails for non-volatile variables")
public class GetIncrementFails {
    private int i = 0;
    private int j = 0;

    @Actor
    void actor2(II_Result r) {
        r.r1 = ++i;
        r.r2 = ++j;
    }

    @Actor
    void actor1(II_Result r) {
        r.r1 = ++i;
        r.r2 = ++j;
    }
}
