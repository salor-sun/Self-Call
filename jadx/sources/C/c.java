package C;

import B.B;
import I0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final long a(long j10, boolean z10, int i10, float f10) {
        return K0.b.f8068b.b(0, c(j10, z10, i10, f10), 0, K0.b.k(j10));
    }

    public static final int b(boolean z10, int i10, int i11) {
        if (z10 || !d(i10)) {
            return p111hb.g.e(i11, 1);
        }
        return 1;
    }

    public static final int c(long j10, boolean z10, int i10, float f10) {
        int iL = ((z10 || d(i10)) && K0.b.h(j10)) ? K0.b.l(j10) : Integer.MAX_VALUE;
        return K0.b.n(j10) == iL ? iL : p111hb.g.m(B.a(f10), K0.b.n(j10), iL);
    }

    public static final boolean d(int i10) {
        s.a aVar = s.f7354a;
        return s.g(i10, aVar.b()) || s.g(i10, aVar.d()) || s.g(i10, aVar.c());
    }
}
