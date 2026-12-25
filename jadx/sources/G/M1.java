package G;

import Q.AbstractC1231l;
import Q.AbstractC1241w;
import Q.C1221b;

/* JADX INFO: loaded from: classes.dex */
public abstract class M1 extends Q.W implements InterfaceC0871x0, Q.B {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f5689r;

    private static final class a extends Q.X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5690c;

        public a(long j10, int i10) {
            super(j10);
            this.f5690c = i10;
        }

        @Override // Q.X
        public void c(Q.X x10) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.f5690c = ((a) x10).f5690c;
        }

        @Override // Q.X
        public Q.X d(long j10) {
            return new a(j10, this.f5690c);
        }

        public final int i() {
            return this.f5690c;
        }

        public final void j(int i10) {
            this.f5690c = i10;
        }
    }

    public M1(int i10) {
        AbstractC1231l abstractC1231lM = AbstractC1241w.M();
        a aVar = new a(abstractC1231lM.i(), i10);
        if (!(abstractC1231lM instanceof C1221b)) {
            aVar.g(new a(Q.r.c(1), i10));
        }
        this.f5689r = aVar;
    }

    @Override // Q.B
    public P1 c() {
        return Q1.k();
    }

    @Override // G.InterfaceC0871x0
    public int d() {
        return ((a) AbstractC1241w.e0(this.f5689r, this)).i();
    }

    @Override // G.InterfaceC0871x0
    public void f(int i10) {
        AbstractC1231l abstractC1231lC;
        a aVar = (a) AbstractC1241w.K(this.f5689r);
        if (aVar.i() != i10) {
            a aVar2 = this.f5689r;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                ((a) AbstractC1241w.Z(aVar2, this, abstractC1231lC, aVar)).j(i10);
                Ma.D d10 = Ma.D.f10906a;
            }
            AbstractC1241w.X(abstractC1231lC, this);
        }
    }

    @Override // Q.V
    public Q.X s(Q.X x10, Q.X x11, Q.X x12) {
        p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        p026bb.n.e(x12, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) x11).i() == ((a) x12).i()) {
            return x11;
        }
        return null;
    }

    public String toString() {
        return "MutableIntState(value=" + ((a) AbstractC1241w.K(this.f5689r)).i() + ")@" + hashCode();
    }

    @Override // Q.V
    public Q.X x() {
        return this.f5689r;
    }

    @Override // Q.V
    public void z(Q.X x10) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f5689r = (a) x10;
    }
}
