package p003a2;

import D1.C0739v;
import G1.AbstractC0879a;
import I1.f;
import I1.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f19884j;

    public m(f fVar, n nVar, C0739v c0739v, int i10, Object obj, long j10, long j11, long j12) {
        super(fVar, nVar, 1, c0739v, i10, obj, j10, j11);
        AbstractC0879a.e(c0739v);
        this.f19884j = j12;
    }

    public long g() {
        long j10 = this.f19884j;
        if (j10 != -1) {
            return j10 + 1;
        }
        return -1L;
    }

    public abstract boolean h();
}
