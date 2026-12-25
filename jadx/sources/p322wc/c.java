package p322wc;

import p026bb.n;
import p055db.a;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(long j10, int i10) {
        return a.j((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long e(long j10) {
        return a.j((j10 << 1) + 1);
    }

    private static final long f(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? e(g.n(j10, -4611686018427387903L, 4611686018427387903L)) : g(h(j10));
    }

    private static final long g(long j10) {
        return a.j(j10 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(long j10) {
        return j10 * ((long) 1000000);
    }

    public static final long i(double d10, d dVar) {
        n.g(dVar, "unit");
        double dA = e.a(d10, dVar, d.NANOSECONDS);
        if (Double.isNaN(dA)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jD = a.d(dA);
        return (-4611686018426999999L > jD || jD >= 4611686018427000000L) ? f(a.d(e.a(d10, dVar, d.MILLISECONDS))) : g(jD);
    }

    public static final long j(long j10, d dVar) {
        n.g(dVar, "unit");
        d dVar2 = d.NANOSECONDS;
        long jC = e.c(4611686018426999999L, dVar2, dVar);
        return ((-jC) > j10 || j10 > jC) ? e(g.n(e.b(j10, dVar, d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : g(e.c(j10, dVar, dVar2));
    }
}
