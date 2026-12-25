package Q;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: renamed from: Q.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1242x extends AbstractC1244z {
    public C1242x(H h10) {
        super(h10);
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) n((Map.Entry) obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) o(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (p026bb.J.n(obj)) {
            return p((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new Q(a(), ((J.d) a().m().i().entrySet()).iterator());
    }

    public Void n(Map.Entry entry) {
        I.b();
        throw new Ma.g();
    }

    public Void o(Collection collection) {
        I.b();
        throw new Ma.g();
    }

    public boolean p(Map.Entry entry) {
        return p026bb.n.c(a().get(entry.getKey()), entry.getValue());
    }

    public boolean q(Map.Entry entry) {
        return a().remove(entry.getKey()) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (p026bb.J.n(obj)) {
            return q((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (a().remove(((Map.Entry) it.next()).getKey()) != null || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        J.f fVarI;
        int iJ;
        AbstractC1231l abstractC1231lC;
        boolean zB;
        Collection<Map.Entry> collection2 = collection;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(collection2, 10)), 16));
        for (Map.Entry entry : collection2) {
            Pair pairA = Ma.v.a(entry.getKey(), entry.getValue());
            linkedHashMap.put(pairA.c(), pairA.d());
        }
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
            for (Map.Entry entry2 : hA.entrySet()) {
                if (!linkedHashMap.containsKey(entry2.getKey()) || !p026bb.n.c(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    aVarBuilder.remove(entry2.getKey());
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
