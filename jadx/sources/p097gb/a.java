package p097gb;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p083fb.a {
    @Override // p083fb.a
    public Random c() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        n.f(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
