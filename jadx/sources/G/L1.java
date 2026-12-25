package G;

import Q.AbstractC1231l;
import Q.AbstractC1241w;
import Q.C1221b;

/* JADX INFO: loaded from: classes.dex */
public abstract class L1 extends Q.W implements InterfaceC0868w0, Q.B {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f5681r;

    private static final class a extends Q.X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f5682c;

        public a(long j10, float f10) {
            super(j10);
            this.f5682c = f10;
        }

        @Override // Q.X
        public void c(Q.X x10) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.f5682c = ((a) x10).f5682c;
        }

        @Override // Q.X
        public Q.X d(long j10) {
            return new a(j10, this.f5682c);
        }

        public final float i() {
            return this.f5682c;
        }

        public final void j(float f10) {
            this.f5682c = f10;
        }
    }

    public L1(float f10) {
        AbstractC1231l abstractC1231lM = AbstractC1241w.M();
        a aVar = new a(abstractC1231lM.i(), f10);
        if (!(abstractC1231lM instanceof C1221b)) {
            aVar.g(new a(Q.r.c(1), f10));
        }
        this.f5681r = aVar;
    }

    @Override // G.InterfaceC0868w0, G.InterfaceC0809c0
    public float a() {
        return ((a) AbstractC1241w.e0(this.f5681r, this)).i();
    }

    @Override // Q.B
    public P1 c() {
        return Q1.k();
    }

    @Override // G.InterfaceC0868w0
    public void j(float f10) {
        AbstractC1231l abstractC1231lC;
        a aVar = (a) AbstractC1241w.K(this.f5681r);
        if (aVar.i() == f10) {
            return;
        }
        a aVar2 = this.f5681r;
        synchronized (AbstractC1241w.O()) {
            abstractC1231lC = AbstractC1231l.f13229e.c();
            ((a) AbstractC1241w.Z(aVar2, this, abstractC1231lC, aVar)).j(f10);
            Ma.D d10 = Ma.D.f10906a;
        }
        AbstractC1241w.X(abstractC1231lC, this);
    }

    @Override // Q.V
    public Q.X s(Q.X x10, Q.X x11, Q.X x12) {
        p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        p026bb.n.e(x12, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) x11).i() == ((a) x12).i()) {
            return x11;
        }
        return null;
    }

    public String toString() {
        return "MutableFloatState(value=" + ((a) AbstractC1241w.K(this.f5681r)).i() + ")@" + hashCode();
    }

    @Override // Q.V
    public Q.X x() {
        return this.f5681r;
    }

    @Override // Q.V
    public void z(Q.X x10) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f5681r = (a) x10;
    }
}
