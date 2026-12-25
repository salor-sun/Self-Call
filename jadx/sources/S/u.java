package S;

import G.AbstractC0824h0;
import G.C0805b;
import G.C0878z1;

/* JADX INFO: loaded from: classes.dex */
public final class u extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0878z1 f15637b;

    public u(C0878z1 c0878z1) {
        this.f15637b = c0878z1;
    }

    @Override // S.a
    public int d(C0805b c0805b) {
        C0878z1 c0878z1 = this.f15637b;
        return c0878z1.D(c0878z1.z().b(c0805b));
    }

    @Override // S.a
    public AbstractC0824h0 g(C0805b c0805b) {
        return this.f15637b.z().O(this.f15637b.z().b(c0805b));
    }
}
