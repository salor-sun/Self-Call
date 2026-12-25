package p186n2;

import D1.J;
import G1.H;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f39671a;

    public static final class a extends J {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected e(O o10) {
        this.f39671a = o10;
    }

    public final boolean a(H h10, long j10) {
        return b(h10) && c(h10, j10);
    }

    protected abstract boolean b(H h10);

    protected abstract boolean c(H h10, long j10);
}
