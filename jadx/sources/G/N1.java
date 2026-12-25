package G;

import Q.AbstractC1231l;
import Q.AbstractC1241w;
import Q.C1221b;

/* JADX INFO: loaded from: classes.dex */
public abstract class N1 extends Q.W implements InterfaceC0874y0, Q.B {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f5691r;

    private static final class a extends Q.X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f5692c;

        public a(long j10, long j11) {
            super(j10);
            this.f5692c = j11;
        }

        @Override // Q.X
        public void c(Q.X x10) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.f5692c = ((a) x10).f5692c;
        }

        @Override // Q.X
        public Q.X d(long j10) {
            return new a(j10, this.f5692c);
        }

        public final long i() {
            return this.f5692c;
        }

        public final void j(long j10) {
            this.f5692c = j10;
        }
    }

    public N1(long j10) {
        AbstractC1231l abstractC1231lM = AbstractC1241w.M();
        a aVar = new a(abstractC1231lM.i(), j10);
        if (!(abstractC1231lM instanceof C1221b)) {
            aVar.g(new a(Q.r.c(1), j10));
        }
        this.f5691r = aVar;
    }

    @Override // G.InterfaceC0874y0
    public long b() {
        return ((a) AbstractC1241w.e0(this.f5691r, this)).i();
    }

    @Override // Q.B
    public P1 c() {
        return Q1.k();
    }

    @Override // G.InterfaceC0874y0
    public void k(long j10) {
        AbstractC1231l abstractC1231lC;
        a aVar = (a) AbstractC1241w.K(this.f5691r);
        if (aVar.i() != j10) {
            a aVar2 = this.f5691r;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                ((a) AbstractC1241w.Z(aVar2, this, abstractC1231lC, aVar)).j(j10);
                Ma.D d10 = Ma.D.f10906a;
            }
            AbstractC1241w.X(abstractC1231lC, this);
        }
    }

    @Override // Q.V
    public Q.X s(Q.X x10, Q.X x11, Q.X x12) {
        p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        p026bb.n.e(x12, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((a) x11).i() == ((a) x12).i()) {
            return x11;
        }
        return null;
    }

    public String toString() {
        return "MutableLongState(value=" + ((a) AbstractC1241w.K(this.f5691r)).i() + ")@" + hashCode();
    }

    @Override // Q.V
    public Q.X x() {
        return this.f5691r;
    }

    @Override // Q.V
    public void z(Q.X x10) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f5691r = (a) x10;
    }
}
