package E2;

import android.util.SparseArray;
import p102h2.J;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class s implements p102h2.r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p102h2.r f4540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final r.a f4541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final SparseArray f4542s = new SparseArray();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f4543t;

    public s(p102h2.r rVar, r.a aVar) {
        this.f4540q = rVar;
        this.f4541r = aVar;
    }

    @Override // p102h2.r
    public O f(int i10, int i11) {
        if (i11 != 3) {
            this.f4543t = true;
            return this.f4540q.f(i10, i11);
        }
        u uVar = (u) this.f4542s.get(i10);
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(this.f4540q.f(i10, i11), this.f4541r);
        this.f4542s.put(i10, uVar2);
        return uVar2;
    }

    @Override // p102h2.r
    public void g(J j10) {
        this.f4540q.g(j10);
    }

    @Override // p102h2.r
    public void r() {
        this.f4540q.r();
        if (this.f4543t) {
            for (int i10 = 0; i10 < this.f4542s.size(); i10++) {
                ((u) this.f4542s.valueAt(i10)).k(true);
            }
        }
    }
}
