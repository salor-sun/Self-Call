package Q;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class A extends AbstractC1244z {
    public A(H h10) {
        super(h10);
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) n(obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) o(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return a().containsValue(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!a().containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    public Void n(Object obj) {
        I.b();
        throw new Ma.g();
    }

    public Void o(Collection collection) {
        I.b();
        throw new Ma.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public U iterator() {
        return new U(a(), ((J.d) a().m().i().entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return a().p(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        J.f fVarI;
        int iJ;
        AbstractC1231l abstractC1231lC;
        boolean zB;
        Set setY0 = AbstractC1199u.Y0(collection);
        H hA = a();
        boolean z10 = false;
        do {
            synchronized (I.f13136a) {
                X x10 = hA.x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                H.a aVar = (H.a) AbstractC1241w.K((H.a) x10);
                fVarI = aVar.i();
                iJ = aVar.j();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(fVarI);
            J.f.a aVarBuilder = fVarI.builder();
            for (Map.Entry entry : hA.entrySet()) {
                if (setY0.contains(entry.getValue())) {
                    aVarBuilder.remove(entry.getKey());
                    z10 = true;
                }
            }
            Ma.D d11 = Ma.D.f10906a;
            J.f fVarBuild = aVarBuilder.build();
            if (p026bb.n.c(fVarBuild, fVarI)) {
                break;
            }
            X x11 = hA.x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            H.a aVar2 = (H.a) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zB = hA.b((H.a) AbstractC1241w.p0(aVar2, hA, abstractC1231lC), iJ, fVarBuild);
            }
            AbstractC1241w.X(abstractC1231lC, hA);
        } while (!zB);
        return z10;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        J.f fVarI;
        int iJ;
        AbstractC1231l abstractC1231lC;
        boolean zB;
        Set setY0 = AbstractC1199u.Y0(collection);
        H hA = a();
        boolean z10 = false;
        do {
            synchronized (I.f13136a) {
                X x10 = hA.x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                H.a aVar = (H.a) AbstractC1241w.K((H.a) x10);
                fVarI = aVar.i();
                iJ = aVar.j();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(fVarI);
            J.f.a aVarBuilder = fVarI.builder();
            for (Map.Entry entry : hA.entrySet()) {
                if (!setY0.contains(entry.getValue())) {
                    aVarBuilder.remove(entry.getKey());
                    z10 = true;
                }
            }
            Ma.D d11 = Ma.D.f10906a;
            J.f fVarBuild = aVarBuilder.build();
            if (p026bb.n.c(fVarBuild, fVarI)) {
                break;
            }
            X x11 = hA.x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            H.a aVar2 = (H.a) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zB = hA.b((H.a) AbstractC1241w.p0(aVar2, hA, abstractC1231lC), iJ, fVarBuild);
            }
            AbstractC1241w.X(abstractC1231lC, hA);
        } while (!zB);
        return z10;
    }
}
