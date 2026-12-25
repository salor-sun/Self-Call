package p237qb;

import Na.AbstractC1199u;
import Qb.b;
import Qb.e;
import Qb.h;
import Qb.i;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p026bb.n;
import p209ob.d;
import p209ob.l;
import p209ob.o;
import p223pb.f;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f42196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f42197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f42198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f42200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f42201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Qb.c f42202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f42203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f42204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final b f42205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashMap f42206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap f42207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HashMap f42208m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HashMap f42209n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap f42210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashMap f42211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final List f42212q;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f42213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f42214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f42215c;

        public a(b bVar, b bVar2, b bVar3) {
            n.g(bVar, "javaClass");
            n.g(bVar2, "kotlinReadOnly");
            n.g(bVar3, "kotlinMutable");
            this.f42213a = bVar;
            this.f42214b = bVar2;
            this.f42215c = bVar3;
        }

        public final b a() {
            return this.f42213a;
        }

        public final b b() {
            return this.f42214b;
        }

        public final b c() {
            return this.f42215c;
        }

        public final b d() {
            return this.f42213a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.c(this.f42213a, aVar.f42213a) && n.c(this.f42214b, aVar.f42214b) && n.c(this.f42215c, aVar.f42215c);
        }

        public int hashCode() {
            return (((this.f42213a.hashCode() * 31) + this.f42214b.hashCode()) * 31) + this.f42215c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f42213a + ", kotlinReadOnly=" + this.f42214b + ", kotlinMutable=" + this.f42215c + ')';
        }
    }

    static {
        c cVar = new c();
        f42196a = cVar;
        StringBuilder sb2 = new StringBuilder();
        f.a aVar = f.a.f41513f;
        sb2.append(aVar.b());
        sb2.append('.');
        sb2.append(aVar.a());
        f42197b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        f.b bVar = f.b.f41514f;
        sb3.append(bVar.b());
        sb3.append('.');
        sb3.append(bVar.a());
        f42198c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        f.d dVar = f.d.f41516f;
        sb4.append(dVar.b());
        sb4.append('.');
        sb4.append(dVar.a());
        f42199d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        f.c cVar2 = f.c.f41515f;
        sb5.append(cVar2.b());
        sb5.append('.');
        sb5.append(cVar2.a());
        f42200e = sb5.toString();
        b.a aVar2 = b.f13822d;
        b bVarC = aVar2.c(new Qb.c("kotlin.jvm.functions.FunctionN"));
        f42201f = bVarC;
        f42202g = bVarC.a();
        i iVar = i.f13905a;
        f42203h = iVar.k();
        f42204i = iVar.j();
        f42205j = cVar.g(Class.class);
        f42206k = new HashMap();
        f42207l = new HashMap();
        f42208m = new HashMap();
        f42209n = new HashMap();
        f42210o = new HashMap();
        f42211p = new HashMap();
        b bVarC2 = aVar2.c(o.a.f40919W);
        a aVar3 = new a(cVar.g(Iterable.class), bVarC2, new b(bVarC2.f(), e.g(o.a.f40932e0, bVarC2.f()), false));
        b bVarC3 = aVar2.c(o.a.f40917V);
        a aVar4 = new a(cVar.g(Iterator.class), bVarC3, new b(bVarC3.f(), e.g(o.a.f40930d0, bVarC3.f()), false));
        b bVarC4 = aVar2.c(o.a.f40920X);
        a aVar5 = new a(cVar.g(Collection.class), bVarC4, new b(bVarC4.f(), e.g(o.a.f40934f0, bVarC4.f()), false));
        b bVarC5 = aVar2.c(o.a.f40921Y);
        a aVar6 = new a(cVar.g(List.class), bVarC5, new b(bVarC5.f(), e.g(o.a.f40936g0, bVarC5.f()), false));
        b bVarC6 = aVar2.c(o.a.f40924a0);
        a aVar7 = new a(cVar.g(Set.class), bVarC6, new b(bVarC6.f(), e.g(o.a.f40940i0, bVarC6.f()), false));
        b bVarC7 = aVar2.c(o.a.f40922Z);
        a aVar8 = new a(cVar.g(ListIterator.class), bVarC7, new b(bVarC7.f(), e.g(o.a.f40938h0, bVarC7.f()), false));
        Qb.c cVar3 = o.a.f40926b0;
        b bVarC8 = aVar2.c(cVar3);
        a aVar9 = new a(cVar.g(Map.class), bVarC8, new b(bVarC8.f(), e.g(o.a.f40942j0, bVarC8.f()), false));
        b bVarD = aVar2.c(cVar3).d(o.a.f40928c0.f());
        List listO = AbstractC1199u.o(aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(cVar.g(Map.Entry.class), bVarD, new b(bVarD.f(), e.g(o.a.f40944k0, bVarD.f()), false)));
        f42212q = listO;
        cVar.f(Object.class, o.a.f40925b);
        cVar.f(String.class, o.a.f40937h);
        cVar.f(CharSequence.class, o.a.f40935g);
        cVar.e(Throwable.class, o.a.f40963u);
        cVar.f(Cloneable.class, o.a.f40929d);
        cVar.f(Number.class, o.a.f40957r);
        cVar.e(Comparable.class, o.a.f40965v);
        cVar.f(Enum.class, o.a.f40959s);
        cVar.e(Annotation.class, o.a.f40887G);
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            f42196a.d((a) it.next());
        }
        for (Zb.e eVar : Zb.e.values()) {
            c cVar4 = f42196a;
            b.a aVar10 = b.f13822d;
            Qb.c cVarM = eVar.m();
            n.f(cVarM, "getWrapperFqName(...)");
            b bVarC9 = aVar10.c(cVarM);
            l lVarL = eVar.l();
            n.f(lVarL, "getPrimitiveType(...)");
            cVar4.a(bVarC9, aVar10.c(o.c(lVarL)));
        }
        for (b bVar2 : d.f40787a.a()) {
            f42196a.a(b.f13822d.c(new Qb.c("kotlin.jvm.internal." + bVar2.h().f() + "CompanionObject")), bVar2.d(h.f13846d));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            c cVar5 = f42196a;
            cVar5.a(b.f13822d.c(new Qb.c("kotlin.jvm.functions.Function" + i10)), o.a(i10));
            cVar5.c(new Qb.c(f42198c + i10), f42203h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            f.c cVar6 = f.c.f41515f;
            f42196a.c(new Qb.c((cVar6.b() + '.' + cVar6.a()) + i11), f42203h);
        }
        c cVar7 = f42196a;
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicInt"), cVar7.g(AtomicInteger.class));
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicLong"), cVar7.g(AtomicLong.class));
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicBoolean"), cVar7.g(AtomicBoolean.class));
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicReference"), cVar7.g(AtomicReference.class));
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicIntArray"), cVar7.g(AtomicIntegerArray.class));
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicLongArray"), cVar7.g(AtomicLongArray.class));
        cVar7.c(new Qb.c("kotlin.concurrent.atomics.AtomicArray"), cVar7.g(AtomicReferenceArray.class));
        cVar7.c(o.a.f40927c.m(), cVar7.g(Void.class));
    }

    private c() {
    }

    private final void a(b bVar, b bVar2) {
        b(bVar, bVar2);
        c(bVar2.a(), bVar);
    }

    private final void b(b bVar, b bVar2) {
        f42206k.put(bVar.a().i(), bVar2);
    }

    private final void c(Qb.c cVar, b bVar) {
        f42207l.put(cVar.i(), bVar);
    }

    private final void d(a aVar) {
        b bVarA = aVar.a();
        b bVarB = aVar.b();
        b bVarC = aVar.c();
        a(bVarA, bVarB);
        c(bVarC.a(), bVarA);
        f42210o.put(bVarC, bVarB);
        f42211p.put(bVarB, bVarC);
        Qb.c cVarA = bVarB.a();
        Qb.c cVarA2 = bVarC.a();
        f42208m.put(bVarC.a().i(), cVarA);
        f42209n.put(cVarA.i(), cVarA2);
    }

    private final void e(Class cls, Qb.c cVar) {
        a(g(cls), b.f13822d.c(cVar));
    }

    private final void f(Class cls, Qb.d dVar) {
        e(cls, dVar.m());
    }

    private final b g(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            b.a aVar = b.f13822d;
            String canonicalName = cls.getCanonicalName();
            n.f(canonicalName, "getCanonicalName(...)");
            return aVar.c(new Qb.c(canonicalName));
        }
        b bVarG = g(declaringClass);
        Qb.f fVarL = Qb.f.l(cls.getSimpleName());
        n.f(fVarL, "identifier(...)");
        return bVarG.d(fVarL);
    }

    private final boolean j(Qb.d dVar, String str) {
        Integer numN;
        String strA = dVar.a();
        if (!q.N(strA, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strA.substring(str.length());
        n.f(strSubstring, "substring(...)");
        return (q.M0(strSubstring, '0', false, 2, null) || (numN = q.n(strSubstring)) == null || numN.intValue() < 23) ? false : true;
    }

    public final Qb.c h() {
        return f42202g;
    }

    public final List i() {
        return f42212q;
    }

    public final boolean k(Qb.d dVar) {
        return f42208m.containsKey(dVar);
    }

    public final boolean l(Qb.d dVar) {
        return f42209n.containsKey(dVar);
    }

    public final b m(Qb.c cVar) {
        n.g(cVar, "fqName");
        return (b) f42206k.get(cVar.i());
    }

    public final b n(Qb.d dVar) {
        n.g(dVar, "kotlinFqName");
        if (j(dVar, f42197b)) {
            return f42201f;
        }
        if (j(dVar, f42199d)) {
            return f42201f;
        }
        if (j(dVar, f42198c)) {
            return f42203h;
        }
        return j(dVar, f42200e) ? f42203h : (b) f42207l.get(dVar);
    }

    public final Qb.c o(Qb.d dVar) {
        return (Qb.c) f42208m.get(dVar);
    }

    public final Qb.c p(Qb.d dVar) {
        return (Qb.c) f42209n.get(dVar);
    }
}
