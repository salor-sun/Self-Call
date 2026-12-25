package Ab;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: renamed from: Ab.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0637j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0637j f625a = new C0637j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f630f;

    static {
        Qb.d dVar = ob.o.a.f40959s;
        Pair pairA = Ma.v.a(AbstractC0638k.d(dVar, "name"), p209ob.o.f40861m);
        Pair pairA2 = Ma.v.a(AbstractC0638k.d(dVar, "ordinal"), Qb.f.l("ordinal"));
        Pair pairA3 = Ma.v.a(AbstractC0638k.c(ob.o.a.f40920X, "size"), Qb.f.l("size"));
        Qb.c cVar = ob.o.a.f40926b0;
        Map mapL = Na.O.l(pairA, pairA2, pairA3, Ma.v.a(AbstractC0638k.c(cVar, "size"), Qb.f.l("size")), Ma.v.a(AbstractC0638k.d(ob.o.a.f40935g, "length"), Qb.f.l("length")), Ma.v.a(AbstractC0638k.c(cVar, "keys"), Qb.f.l("keySet")), Ma.v.a(AbstractC0638k.c(cVar, "values"), Qb.f.l("values")), Ma.v.a(AbstractC0638k.c(cVar, "entries"), Qb.f.l("entrySet")), Ma.v.a(AbstractC0638k.c(ob.o.a.f40906P0, "size"), Qb.f.l("length")), Ma.v.a(AbstractC0638k.c(ob.o.a.f40908Q0, "size"), Qb.f.l("length")), Ma.v.a(AbstractC0638k.c(ob.o.a.f40910R0, "size"), Qb.f.l("length")));
        f626b = mapL;
        Set<Map.Entry> setEntrySet = mapL.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(AbstractC1199u.w(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((Qb.c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            Qb.f fVar = (Qb.f) pair.d();
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((Qb.f) pair.c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(Na.O.e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), AbstractC1199u.c0((Iterable) entry2.getValue()));
        }
        f627c = linkedHashMap2;
        Map map = f626b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            Qb.b bVarN = p237qb.c.f42196a.n(((Qb.c) entry3.getKey()).d().i());
            p026bb.n.d(bVarN);
            linkedHashSet.add(bVarN.a().b((Qb.f) entry3.getValue()));
        }
        f628d = linkedHashSet;
        Set setKeySet = f626b.keySet();
        f629e = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Qb.c) it.next()).f());
        }
        f630f = AbstractC1199u.Y0(arrayList3);
    }

    private C0637j() {
    }

    public final Map a() {
        return f626b;
    }

    public final List b(Qb.f fVar) {
        p026bb.n.g(fVar, "name1");
        List list = (List) f627c.get(fVar);
        return list == null ? AbstractC1199u.l() : list;
    }

    public final Set c() {
        return f629e;
    }

    public final Set d() {
        return f630f;
    }
}
