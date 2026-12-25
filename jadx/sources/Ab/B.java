package Ab;

import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Qb.c f477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Qb.c f478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Qb.c f479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Qb.c f480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Qb.c[] f482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final K f483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C f484h;

    static {
        Qb.c cVar = new Qb.c("org.jspecify.nullness");
        f477a = cVar;
        Qb.c cVar2 = new Qb.c("org.jspecify.annotations");
        f478b = cVar2;
        Qb.c cVar3 = new Qb.c("io.reactivex.rxjava3.annotations");
        f479c = cVar3;
        Qb.c cVar4 = new Qb.c("org.checkerframework.checker.nullness.compatqual");
        f480d = cVar4;
        String strA = cVar3.a();
        f481e = strA;
        f482f = new Qb.c[]{new Qb.c(strA + ".Nullable"), new Qb.c(strA + ".NonNull")};
        Qb.c cVar5 = new Qb.c("org.jetbrains.annotations");
        C.a aVar = C.f485d;
        Pair pairA = Ma.v.a(cVar5, aVar.a());
        Pair pairA2 = Ma.v.a(new Qb.c("androidx.annotation"), aVar.a());
        Pair pairA3 = Ma.v.a(new Qb.c("android.support.annotation"), aVar.a());
        Pair pairA4 = Ma.v.a(new Qb.c("android.annotation"), aVar.a());
        Pair pairA5 = Ma.v.a(new Qb.c("com.android.annotations"), aVar.a());
        Pair pairA6 = Ma.v.a(new Qb.c("org.eclipse.jdt.annotation"), aVar.a());
        Pair pairA7 = Ma.v.a(new Qb.c("org.checkerframework.checker.nullness.qual"), aVar.a());
        Pair pairA8 = Ma.v.a(cVar4, aVar.a());
        Pair pairA9 = Ma.v.a(new Qb.c("javax.annotation"), aVar.a());
        Pair pairA10 = Ma.v.a(new Qb.c("edu.umd.cs.findbugs.annotations"), aVar.a());
        Pair pairA11 = Ma.v.a(new Qb.c("io.reactivex.annotations"), aVar.a());
        Qb.c cVar6 = new Qb.c("androidx.annotation.RecentlyNullable");
        O o10 = O.WARN;
        Pair pairA12 = Ma.v.a(cVar6, new C(o10, null, null, 4, null));
        Pair pairA13 = Ma.v.a(new Qb.c("androidx.annotation.RecentlyNonNull"), new C(o10, null, null, 4, null));
        Pair pairA14 = Ma.v.a(new Qb.c("lombok"), aVar.a());
        Ma.h hVar = new Ma.h(2, 1);
        O o11 = O.STRICT;
        f483g = new M(Na.O.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, pairA14, Ma.v.a(cVar, new C(o10, hVar, o11)), Ma.v.a(cVar2, new C(o10, new Ma.h(2, 1), o11)), Ma.v.a(cVar3, new C(o10, new Ma.h(1, 8), o11))));
        f484h = new C(o10, null, null, 4, null);
    }

    public static final G a(Ma.h hVar) {
        p026bb.n.g(hVar, "configuredKotlinVersion");
        C c10 = f484h;
        O oC = (c10.d() == null || c10.d().compareTo(hVar) > 0) ? c10.c() : c10.b();
        return new G(oC, c(oC), null, 4, null);
    }

    public static /* synthetic */ G b(Ma.h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = Ma.h.f10916v;
        }
        return a(hVar);
    }

    public static final O c(O o10) {
        p026bb.n.g(o10, "globalReportLevel");
        if (o10 == O.WARN) {
            return null;
        }
        return o10;
    }

    public static final O d(Qb.c cVar) {
        p026bb.n.g(cVar, "annotationFqName");
        return h(cVar, K.f556a.a(), null, 4, null);
    }

    public static final Qb.c e() {
        return f478b;
    }

    public static final Qb.c[] f() {
        return f482f;
    }

    public static final O g(Qb.c cVar, K k10, Ma.h hVar) {
        p026bb.n.g(cVar, "annotation");
        p026bb.n.g(k10, "configuredReportLevels");
        p026bb.n.g(hVar, "configuredKotlinVersion");
        O o10 = (O) k10.a(cVar);
        if (o10 != null) {
            return o10;
        }
        C c10 = (C) f483g.a(cVar);
        if (c10 == null) {
            return O.IGNORE;
        }
        return (c10.d() == null || c10.d().compareTo(hVar) > 0) ? c10.c() : c10.b();
    }

    public static /* synthetic */ O h(Qb.c cVar, K k10, Ma.h hVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            hVar = new Ma.h(1, 7, 20);
        }
        return g(cVar, k10, hVar);
    }
}
