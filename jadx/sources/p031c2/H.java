package p031c2;

import D1.e0;
import G1.AbstractC0879a;
import L1.J;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J[] f27637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A[] f27638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f27639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f27640e;

    public H(J[] jArr, A[] aArr, e0 e0Var, Object obj) {
        AbstractC0879a.a(jArr.length == aArr.length);
        this.f27637b = jArr;
        this.f27638c = (A[]) aArr.clone();
        this.f27639d = e0Var;
        this.f27640e = obj;
        this.f27636a = jArr.length;
    }

    public boolean a(H h10) {
        if (h10 == null || h10.f27638c.length != this.f27638c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27638c.length; i10++) {
            if (!b(h10, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(H h10, int i10) {
        return h10 != null && Objects.equals(this.f27637b[i10], h10.f27637b[i10]) && Objects.equals(this.f27638c[i10], h10.f27638c[i10]);
    }

    public boolean c(int i10) {
        return this.f27637b[i10] != null;
    }
}
