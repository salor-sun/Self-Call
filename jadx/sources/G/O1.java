package G;

import Q.AbstractC1231l;
import Q.AbstractC1241w;
import Q.C1221b;

/* JADX INFO: loaded from: classes.dex */
public abstract class O1 extends Q.W implements Q.B {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final P1 f5706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f5707s;

    private static final class a extends Q.X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f5708c;

        public a(long j10, Object obj) {
            super(j10);
            this.f5708c = obj;
        }

        @Override // Q.X
        public void c(Q.X x10) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.f5708c = ((a) x10).f5708c;
        }

        @Override // Q.X
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d(long j10) {
            return new a(AbstractC1241w.M().i(), this.f5708c);
        }

        public final Object j() {
            return this.f5708c;
        }

        public final void k(Object obj) {
            this.f5708c = obj;
        }
    }

    public O1(Object obj, P1 p10) {
        this.f5706r = p10;
        AbstractC1231l abstractC1231lM = AbstractC1241w.M();
        a aVar = new a(abstractC1231lM.i(), obj);
        if (!(abstractC1231lM instanceof C1221b)) {
            aVar.g(new a(Q.r.c(1), obj));
        }
        this.f5707s = aVar;
    }

    @Override // Q.B
    public P1 c() {
        return this.f5706r;
    }

    @Override // G.InterfaceC0877z0, G.c2
    public Object getValue() {
        return ((a) AbstractC1241w.e0(this.f5707s, this)).j();
    }

    @Override // Q.V
    public Q.X s(Q.X x10, Q.X x11, Q.X x12) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) x10;
        p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) x11;
        p026bb.n.e(x12, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) x12;
        if (c().b(aVar2.j(), aVar3.j())) {
            return x11;
        }
        Object objA = c().a(aVar.j(), aVar2.j(), aVar3.j());
        if (objA == null) {
            return null;
        }
        a aVarD = aVar3.d(aVar3.f());
        aVarD.k(objA);
        return aVarD;
    }

    @Override // G.InterfaceC0877z0
    public void setValue(Object obj) {
        AbstractC1231l abstractC1231lC;
        a aVar = (a) AbstractC1241w.K(this.f5707s);
        if (c().b(aVar.j(), obj)) {
            return;
        }
        a aVar2 = this.f5707s;
        synchronized (AbstractC1241w.O()) {
            abstractC1231lC = AbstractC1231l.f13229e.c();
            ((a) AbstractC1241w.Z(aVar2, this, abstractC1231lC, aVar)).k(obj);
            Ma.D d10 = Ma.D.f10906a;
        }
        AbstractC1241w.X(abstractC1231lC, this);
    }

    public String toString() {
        return "MutableState(value=" + ((a) AbstractC1241w.K(this.f5707s)).j() + ")@" + hashCode();
    }

    @Override // Q.V
    public Q.X x() {
        return this.f5707s;
    }

    @Override // Q.V
    public void z(Q.X x10) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f5707s = (a) x10;
    }
}
