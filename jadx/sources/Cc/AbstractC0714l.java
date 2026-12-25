package Cc;

/* JADX INFO: renamed from: Cc.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0714l {
    public static final void a(int i10) {
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i10).toString());
    }

    public static final p336xc.J b(p336xc.J j10, String str) {
        return str != null ? new v(j10, str) : j10;
    }
}
