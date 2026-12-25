package Ma;

import p308vc.AbstractC3083a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F {
    public static final int a(int i10, int i11) {
        return p026bb.n.h(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j10, long j11) {
        return p026bb.n.i(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    public static final double c(long j10) {
        return ((j10 >>> 11) * ((double) 2048)) + (j10 & 2047);
    }

    public static final String d(long j10, int i10) {
        if (j10 >= 0) {
            String string = Long.toString(j10, AbstractC3083a.a(i10));
            p026bb.n.f(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb2 = new StringBuilder();
        String string2 = Long.toString(j12, AbstractC3083a.a(i10));
        p026bb.n.f(string2, "toString(...)");
        sb2.append(string2);
        String string3 = Long.toString(j13, AbstractC3083a.a(i10));
        p026bb.n.f(string3, "toString(...)");
        sb2.append(string3);
        return sb2.toString();
    }
}
