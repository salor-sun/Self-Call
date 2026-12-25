package Ab;

import Na.AbstractC1199u;
import Na.X;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f573a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set f580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.C0005a f581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map f582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Set f584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set f585m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f586n;

    public static final class a {

        /* JADX INFO: renamed from: Ab.U$a$a, reason: collision with other inner class name */
        public static final class C0005a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f587a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Qb.f f588b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f589c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f590d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String f591e;

            public C0005a(String str, Qb.f fVar, String str2, String str3) {
                p026bb.n.g(str, "classInternalName");
                p026bb.n.g(fVar, "name");
                p026bb.n.g(str2, "parameters");
                p026bb.n.g(str3, "returnType");
                this.f587a = str;
                this.f588b = fVar;
                this.f589c = str2;
                this.f590d = str3;
                this.f591e = Jb.F.f7918a.m(str, fVar + '(' + str2 + ')' + str3);
            }

            public static /* synthetic */ C0005a b(C0005a c0005a, String str, Qb.f fVar, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0005a.f587a;
                }
                if ((i10 & 2) != 0) {
                    fVar = c0005a.f588b;
                }
                if ((i10 & 4) != 0) {
                    str2 = c0005a.f589c;
                }
                if ((i10 & 8) != 0) {
                    str3 = c0005a.f590d;
                }
                return c0005a.a(str, fVar, str2, str3);
            }

            public final C0005a a(String str, Qb.f fVar, String str2, String str3) {
                p026bb.n.g(str, "classInternalName");
                p026bb.n.g(fVar, "name");
                p026bb.n.g(str2, "parameters");
                p026bb.n.g(str3, "returnType");
                return new C0005a(str, fVar, str2, str3);
            }

            public final Qb.f c() {
                return this.f588b;
            }

            public final String d() {
                return this.f591e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0005a)) {
                    return false;
                }
                C0005a c0005a = (C0005a) obj;
                return p026bb.n.c(this.f587a, c0005a.f587a) && p026bb.n.c(this.f588b, c0005a.f588b) && p026bb.n.c(this.f589c, c0005a.f589c) && p026bb.n.c(this.f590d, c0005a.f590d);
            }

            public int hashCode() {
                return (((((this.f587a.hashCode() * 31) + this.f588b.hashCode()) * 31) + this.f589c.hashCode()) * 31) + this.f590d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f587a + ", name=" + this.f588b + ", parameters=" + this.f589c + ", returnType=" + this.f590d + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C0005a m(String str, String str2, String str3, String str4) {
            Qb.f fVarL = Qb.f.l(str2);
            p026bb.n.f(fVarL, "identifier(...)");
            return new C0005a(str, fVarL, str3, str4);
        }

        public final Qb.f b(Qb.f fVar) {
            p026bb.n.g(fVar, "name");
            return (Qb.f) f().get(fVar);
        }

        public final List c() {
            return U.f575c;
        }

        public final Set d() {
            return U.f579g;
        }

        public final Set e() {
            return U.f580h;
        }

        public final Map f() {
            return U.f586n;
        }

        public final Set g() {
            return U.f585m;
        }

        public final C0005a h() {
            return U.f581i;
        }

        public final Map i() {
            return U.f578f;
        }

        public final Map j() {
            return U.f583k;
        }

        public final boolean k(Qb.f fVar) {
            p026bb.n.g(fVar, "<this>");
            return g().contains(fVar);
        }

        public final b l(String str) {
            p026bb.n.g(str, "builtinSignature");
            if (c().contains(str)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            return ((c) Na.O.j(i(), str)) == c.f599r ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        private a() {
        }
    }

    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f596w = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f597q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f598r;

        b(String str, boolean z10) {
            this.f597q = str;
            this.f598r = z10;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f599r = new c("NULL", 0, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final c f600s = new c("INDEX", 1, -1);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final c f601t = new c("FALSE", 2, Boolean.FALSE);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final c f602u = new a("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ c[] f603v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f604w;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f605q;

        static final class a extends c {
            /* JADX WARN: Illegal instructions before constructor call */
            a(String str, int i10) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i10, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        static {
            c[] cVarArrA = a();
            f603v = cVarArrA;
            f604w = Ta.a.a(cVarArrA);
        }

        public /* synthetic */ c(String str, int i10, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, obj);
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f599r, f600s, f601t, f602u};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f603v.clone();
        }

        private c(String str, int i10, Object obj) {
            super(str, i10);
            this.f605q = obj;
        }
    }

    static {
        Set<String> setG = X.g("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(setG, 10));
        for (String str : setG) {
            a aVar = f573a;
            String strH = Zb.e.BOOLEAN.h();
            p026bb.n.f(strH, "getDesc(...)");
            arrayList.add(aVar.m("java/util/Collection", str, "Ljava/util/Collection;", strH));
        }
        f574b = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0005a) it.next()).d());
        }
        f575c = arrayList2;
        List list = f574b;
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C0005a) it2.next()).c().f());
        }
        f576d = arrayList3;
        Jb.F f10 = Jb.F.f7918a;
        a aVar2 = f573a;
        String strI = f10.i("Collection");
        Zb.e eVar = Zb.e.BOOLEAN;
        String strH2 = eVar.h();
        p026bb.n.f(strH2, "getDesc(...)");
        a.C0005a c0005aM = aVar2.m(strI, "contains", "Ljava/lang/Object;", strH2);
        c cVar = c.f601t;
        Pair pairA = Ma.v.a(c0005aM, cVar);
        String strI2 = f10.i("Collection");
        String strH3 = eVar.h();
        p026bb.n.f(strH3, "getDesc(...)");
        Pair pairA2 = Ma.v.a(aVar2.m(strI2, "remove", "Ljava/lang/Object;", strH3), cVar);
        String strI3 = f10.i("Map");
        String strH4 = eVar.h();
        p026bb.n.f(strH4, "getDesc(...)");
        Pair pairA3 = Ma.v.a(aVar2.m(strI3, "containsKey", "Ljava/lang/Object;", strH4), cVar);
        String strI4 = f10.i("Map");
        String strH5 = eVar.h();
        p026bb.n.f(strH5, "getDesc(...)");
        Pair pairA4 = Ma.v.a(aVar2.m(strI4, "containsValue", "Ljava/lang/Object;", strH5), cVar);
        String strI5 = f10.i("Map");
        String strH6 = eVar.h();
        p026bb.n.f(strH6, "getDesc(...)");
        Pair pairA5 = Ma.v.a(aVar2.m(strI5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strH6), cVar);
        Pair pairA6 = Ma.v.a(aVar2.m(f10.i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.f602u);
        a.C0005a c0005aM2 = aVar2.m(f10.i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.f599r;
        Pair pairA7 = Ma.v.a(c0005aM2, cVar2);
        Pair pairA8 = Ma.v.a(aVar2.m(f10.i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strI6 = f10.i("List");
        Zb.e eVar2 = Zb.e.INT;
        String strH7 = eVar2.h();
        p026bb.n.f(strH7, "getDesc(...)");
        a.C0005a c0005aM3 = aVar2.m(strI6, "indexOf", "Ljava/lang/Object;", strH7);
        c cVar3 = c.f600s;
        Pair pairA9 = Ma.v.a(c0005aM3, cVar3);
        String strI7 = f10.i("List");
        String strH8 = eVar2.h();
        p026bb.n.f(strH8, "getDesc(...)");
        Map mapL = Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, Ma.v.a(aVar2.m(strI7, "lastIndexOf", "Ljava/lang/Object;", strH8), cVar3));
        f577e = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(Na.O.e(mapL.size()));
        for (Map.Entry entry : mapL.entrySet()) {
            linkedHashMap.put(((a.C0005a) entry.getKey()).d(), entry.getValue());
        }
        f578f = linkedHashMap;
        Set setJ = X.j(f577e.keySet(), f574b);
        ArrayList arrayList4 = new ArrayList(AbstractC1199u.w(setJ, 10));
        Iterator it3 = setJ.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((a.C0005a) it3.next()).c());
        }
        f579g = AbstractC1199u.Y0(arrayList4);
        ArrayList arrayList5 = new ArrayList(AbstractC1199u.w(setJ, 10));
        Iterator it4 = setJ.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((a.C0005a) it4.next()).d());
        }
        f580h = AbstractC1199u.Y0(arrayList5);
        a aVar3 = f573a;
        Zb.e eVar3 = Zb.e.INT;
        String strH9 = eVar3.h();
        p026bb.n.f(strH9, "getDesc(...)");
        a.C0005a c0005aM4 = aVar3.m("java/util/List", "removeAt", strH9, "Ljava/lang/Object;");
        f581i = c0005aM4;
        Jb.F f11 = Jb.F.f7918a;
        String strH10 = f11.h("Number");
        String strH11 = Zb.e.BYTE.h();
        p026bb.n.f(strH11, "getDesc(...)");
        Pair pairA10 = Ma.v.a(aVar3.m(strH10, "toByte", "", strH11), Qb.f.l("byteValue"));
        String strH12 = f11.h("Number");
        String strH13 = Zb.e.SHORT.h();
        p026bb.n.f(strH13, "getDesc(...)");
        Pair pairA11 = Ma.v.a(aVar3.m(strH12, "toShort", "", strH13), Qb.f.l("shortValue"));
        String strH14 = f11.h("Number");
        String strH15 = eVar3.h();
        p026bb.n.f(strH15, "getDesc(...)");
        Pair pairA12 = Ma.v.a(aVar3.m(strH14, "toInt", "", strH15), Qb.f.l("intValue"));
        String strH16 = f11.h("Number");
        String strH17 = Zb.e.LONG.h();
        p026bb.n.f(strH17, "getDesc(...)");
        Pair pairA13 = Ma.v.a(aVar3.m(strH16, "toLong", "", strH17), Qb.f.l("longValue"));
        String strH18 = f11.h("Number");
        String strH19 = Zb.e.FLOAT.h();
        p026bb.n.f(strH19, "getDesc(...)");
        Pair pairA14 = Ma.v.a(aVar3.m(strH18, "toFloat", "", strH19), Qb.f.l("floatValue"));
        String strH20 = f11.h("Number");
        String strH21 = Zb.e.DOUBLE.h();
        p026bb.n.f(strH21, "getDesc(...)");
        Pair pairA15 = Ma.v.a(aVar3.m(strH20, "toDouble", "", strH21), Qb.f.l("doubleValue"));
        Pair pairA16 = Ma.v.a(c0005aM4, Qb.f.l("remove"));
        String strH22 = f11.h("CharSequence");
        String strH23 = eVar3.h();
        p026bb.n.f(strH23, "getDesc(...)");
        String strH24 = Zb.e.CHAR.h();
        p026bb.n.f(strH24, "getDesc(...)");
        Map mapL2 = Na.O.l(pairA10, pairA11, pairA12, pairA13, pairA14, pairA15, pairA16, Ma.v.a(aVar3.m(strH22, "get", strH23, strH24), Qb.f.l("charAt")), Ma.v.a(aVar3.m(f11.j("AtomicInteger"), "load", "", "I"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicInteger"), "store", "I", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicInteger"), "exchange", "I", "I"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicInteger"), "fetchAndAdd", "I", "I"), Qb.f.l("getAndAdd")), Ma.v.a(aVar3.m(f11.j("AtomicInteger"), "addAndFetch", "I", "I"), Qb.f.l("addAndGet")), Ma.v.a(aVar3.m(f11.j("AtomicLong"), "load", "", "J"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicLong"), "store", "J", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicLong"), "exchange", "J", "J"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicLong"), "fetchAndAdd", "J", "J"), Qb.f.l("getAndAdd")), Ma.v.a(aVar3.m(f11.j("AtomicLong"), "addAndFetch", "J", "J"), Qb.f.l("addAndGet")), Ma.v.a(aVar3.m(f11.j("AtomicBoolean"), "load", "", "Z"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicBoolean"), "store", "Z", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicBoolean"), "exchange", "Z", "Z"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicReference"), "load", "", "Ljava/lang/Object;"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicReference"), "store", "Ljava/lang/Object;", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicIntegerArray"), "loadAt", "I", "I"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicIntegerArray"), "storeAt", "II", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicIntegerArray"), "exchangeAt", "II", "I"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), Qb.f.l("compareAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), Qb.f.l("getAndAdd")), Ma.v.a(aVar3.m(f11.j("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), Qb.f.l("addAndGet")), Ma.v.a(aVar3.m(f11.j("AtomicLongArray"), "loadAt", "I", "J"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicLongArray"), "storeAt", "IJ", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicLongArray"), "exchangeAt", "IJ", "J"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), Qb.f.l("compareAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), Qb.f.l("getAndAdd")), Ma.v.a(aVar3.m(f11.j("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), Qb.f.l("addAndGet")), Ma.v.a(aVar3.m(f11.j("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), Qb.f.l("get")), Ma.v.a(aVar3.m(f11.j("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), Qb.f.l("set")), Ma.v.a(aVar3.m(f11.j("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), Qb.f.l("getAndSet")), Ma.v.a(aVar3.m(f11.j("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), Qb.f.l("compareAndSet")));
        f582j = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(Na.O.e(mapL2.size()));
        for (Map.Entry entry2 : mapL2.entrySet()) {
            linkedHashMap2.put(((a.C0005a) entry2.getKey()).d(), entry2.getValue());
        }
        f583k = linkedHashMap2;
        Map map = f582j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            linkedHashSet.add(a.C0005a.b((a.C0005a) entry3.getKey(), null, (Qb.f) entry3.getValue(), null, null, 13, null).d());
        }
        f584l = linkedHashSet;
        Set setKeySet = f582j.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C0005a) it5.next()).c());
        }
        f585m = hashSet;
        Set<Map.Entry> setEntrySet = f582j.entrySet();
        ArrayList<Pair> arrayList6 = new ArrayList(AbstractC1199u.w(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList6.add(new Pair(((a.C0005a) entry4.getKey()).c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(arrayList6, 10)), 16));
        for (Pair pair : arrayList6) {
            linkedHashMap3.put((Qb.f) pair.d(), (Qb.f) pair.c());
        }
        f586n = linkedHashMap3;
    }
}
