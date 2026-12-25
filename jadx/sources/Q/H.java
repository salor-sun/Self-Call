package Q;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class H implements V, Map, p040cb.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private X f13130q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Set f13131r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Set f13132s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Collection f13133t;

    public static final class a extends X {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private J.f f13134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f13135d;

        public a(long j10, J.f fVar) {
            super(j10);
            this.f13134c = fVar;
        }

        @Override // Q.X
        public void c(X x10) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            a aVar = (a) x10;
            synchronized (I.f13136a) {
                this.f13134c = aVar.f13134c;
                this.f13135d = aVar.f13135d;
                Ma.D d10 = Ma.D.f10906a;
            }
        }

        @Override // Q.X
        public X d(long j10) {
            return new a(j10, this.f13134c);
        }

        public final J.f i() {
            return this.f13134c;
        }

        public final int j() {
            return this.f13135d;
        }

        public final void k(J.f fVar) {
            this.f13134c = fVar;
        }

        public final void l(int i10) {
            this.f13135d = i10;
        }
    }

    public H() {
        J.f fVarA = J.a.a();
        AbstractC1231l abstractC1231lM = AbstractC1241w.M();
        a aVar = new a(abstractC1231lM.i(), fVarA);
        if (!(abstractC1231lM instanceof C1221b)) {
            aVar.g(new a(r.c(1), fVarA));
        }
        this.f13130q = aVar;
        this.f13131r = new C1242x(this);
        this.f13132s = new C1243y(this);
        this.f13133t = new A(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(a aVar, int i10, J.f fVar) {
        boolean z10;
        synchronized (I.f13136a) {
            if (aVar.j() == i10) {
                aVar.k(fVar);
                z10 = true;
                aVar.l(aVar.j() + 1);
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    private final int c(a aVar, J.f fVar) {
        int iJ;
        synchronized (I.f13136a) {
            aVar.k(fVar);
            iJ = aVar.j();
            aVar.l(iJ + 1);
        }
        return iJ;
    }

    @Override // java.util.Map
    public void clear() {
        AbstractC1231l abstractC1231lC;
        X x10 = x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) AbstractC1241w.K((a) x10);
        aVar.i();
        J.f fVarA = J.a.a();
        if (fVarA != aVar.i()) {
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                c((a) AbstractC1241w.p0(aVar2, this, abstractC1231lC), fVarA);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m().i().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m().i().containsValue(obj);
    }

    public Set d() {
        return this.f13131r;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return d();
    }

    public Set g() {
        return this.f13132s;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return m().i().get(obj);
    }

    public final int i() {
        return m().j();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return m().i().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return g();
    }

    public final a m() {
        X x10 = x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (a) AbstractC1241w.e0((a) x10, this);
    }

    public int n() {
        return m().i().size();
    }

    public Collection o() {
        return this.f13133t;
    }

    public final boolean p(Object obj) {
        Object next;
        Iterator it = entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!p026bb.n.c(((Map.Entry) next).getValue(), obj));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        J.f fVarI;
        int iJ;
        Object objPut;
        AbstractC1231l abstractC1231lC;
        boolean zB;
        do {
            synchronized (I.f13136a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) AbstractC1241w.K((a) x10);
                fVarI = aVar.i();
                iJ = aVar.j();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(fVarI);
            J.f.a aVarBuilder = fVarI.builder();
            objPut = aVarBuilder.put(obj, obj2);
            J.f fVarBuild = aVarBuilder.build();
            if (p026bb.n.c(fVarBuild, fVarI)) {
                break;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zB = b((a) AbstractC1241w.p0(aVar2, this, abstractC1231lC), iJ, fVarBuild);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zB);
        return objPut;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        J.f fVarI;
        int iJ;
        AbstractC1231l abstractC1231lC;
        boolean zB;
        do {
            synchronized (I.f13136a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) AbstractC1241w.K((a) x10);
                fVarI = aVar.i();
                iJ = aVar.j();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(fVarI);
            J.f.a aVarBuilder = fVarI.builder();
            aVarBuilder.putAll(map);
            J.f fVarBuild = aVarBuilder.build();
            if (p026bb.n.c(fVarBuild, fVarI)) {
                return;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zB = b((a) AbstractC1241w.p0(aVar2, this, abstractC1231lC), iJ, fVarBuild);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zB);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        J.f fVarI;
        int iJ;
        Object objRemove;
        AbstractC1231l abstractC1231lC;
        boolean zB;
        do {
            synchronized (I.f13136a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) AbstractC1241w.K((a) x10);
                fVarI = aVar.i();
                iJ = aVar.j();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(fVarI);
            J.f.a aVarBuilder = fVarI.builder();
            objRemove = aVarBuilder.remove(obj);
            J.f fVarBuild = aVarBuilder.build();
            if (p026bb.n.c(fVarBuild, fVarI)) {
                break;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zB = b((a) AbstractC1241w.p0(aVar2, this, abstractC1231lC), iJ, fVarBuild);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zB);
        return objRemove;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return n();
    }

    public String toString() {
        X x10 = x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((a) AbstractC1241w.K((a) x10)).i() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return o();
    }

    @Override // Q.V
    public X x() {
        return this.f13130q;
    }

    @Override // Q.V
    public void z(X x10) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f13130q = (a) x10;
    }
}
