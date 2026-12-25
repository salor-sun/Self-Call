package Ab;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f638c;

    static {
        r rVar = new r();
        f636a = rVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f637b = linkedHashMap;
        Qb.i iVar = Qb.i.f13905a;
        rVar.c(iVar.l(), rVar.a("java.util.ArrayList", "java.util.LinkedList"));
        rVar.c(iVar.n(), rVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        rVar.c(iVar.m(), rVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        Qb.b.a aVar = Qb.b.f13822d;
        rVar.c(aVar.c(new Qb.c("java.util.function.Function")), rVar.a("java.util.function.UnaryOperator"));
        rVar.c(aVar.c(new Qb.c("java.util.function.BiFunction")), rVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(Ma.v.a(((Qb.b) entry.getKey()).a(), ((Qb.b) entry.getValue()).a()));
        }
        f638c = Na.O.r(arrayList);
    }

    private r() {
    }

    private final List a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Qb.b.f13822d.c(new Qb.c(str)));
        }
        return arrayList;
    }

    private final void c(Qb.b bVar, List list) {
        Map map = f637b;
        for (Object obj : list) {
            map.put(obj, bVar);
        }
    }

    public final Qb.c b(Qb.c cVar) {
        p026bb.n.g(cVar, "classFqName");
        return (Qb.c) f638c.get(cVar);
    }
}
