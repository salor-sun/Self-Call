package Ab;

import Na.X;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Qb.c f531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Qb.c f532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Qb.c f533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Qb.c f534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Qb.c f535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Qb.c f536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Qb.c f537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Qb.c f538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Qb.c f539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Qb.c f540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Qb.c f541k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Qb.c f542l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Qb.c f543m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Qb.c f544n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Qb.c f545o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Qb.c f546p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Set f547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set f548r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Set f549s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set f550t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Set f551u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set f552v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Set f553w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map f554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Qb.c f555y;

    static {
        Qb.c cVar = new Qb.c("org.jspecify.nullness.Nullable");
        f531a = cVar;
        Qb.c cVar2 = new Qb.c("org.jspecify.nullness.NullMarked");
        f532b = cVar2;
        Qb.c cVar3 = new Qb.c("org.jspecify.nullness.NullnessUnspecified");
        f533c = cVar3;
        Qb.c cVar4 = new Qb.c("org.jspecify.annotations.NonNull");
        f534d = cVar4;
        Qb.c cVar5 = new Qb.c("org.jspecify.annotations.Nullable");
        f535e = cVar5;
        Qb.c cVar6 = new Qb.c("org.jspecify.annotations.NullMarked");
        f536f = cVar6;
        Qb.c cVar7 = new Qb.c("org.jspecify.annotations.NullnessUnspecified");
        f537g = cVar7;
        Qb.c cVar8 = new Qb.c("org.jspecify.annotations.NullUnmarked");
        f538h = cVar8;
        f539i = new Qb.c("javax.annotation.meta.TypeQualifier");
        f540j = new Qb.c("javax.annotation.meta.TypeQualifierNickname");
        f541k = new Qb.c("javax.annotation.meta.TypeQualifierDefault");
        Qb.c cVar9 = new Qb.c("javax.annotation.Nonnull");
        f542l = cVar9;
        Qb.c cVar10 = new Qb.c("javax.annotation.Nullable");
        f543m = cVar10;
        Qb.c cVar11 = new Qb.c("javax.annotation.CheckForNull");
        f544n = cVar11;
        f545o = new Qb.c("javax.annotation.ParametersAreNonnullByDefault");
        f546p = new Qb.c("javax.annotation.ParametersAreNullableByDefault");
        f547q = X.g(cVar9, cVar11);
        Set setG = X.g(I.f519l, cVar4, new Qb.c("android.annotation.NonNull"), new Qb.c("androidx.annotation.NonNull"), new Qb.c("androidx.annotation.RecentlyNonNull"), new Qb.c("android.support.annotation.NonNull"), new Qb.c("com.android.annotations.NonNull"), new Qb.c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new Qb.c("org.checkerframework.checker.nullness.qual.NonNull"), new Qb.c("edu.umd.cs.findbugs.annotations.NonNull"), new Qb.c("io.reactivex.annotations.NonNull"), new Qb.c("io.reactivex.rxjava3.annotations.NonNull"), new Qb.c("org.eclipse.jdt.annotation.NonNull"), new Qb.c("lombok.NonNull"));
        f548r = setG;
        Set setG2 = X.g(I.f520m, cVar, cVar5, cVar10, cVar11, new Qb.c("android.annotation.Nullable"), new Qb.c("androidx.annotation.Nullable"), new Qb.c("androidx.annotation.RecentlyNullable"), new Qb.c("android.support.annotation.Nullable"), new Qb.c("com.android.annotations.Nullable"), new Qb.c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new Qb.c("org.checkerframework.checker.nullness.qual.Nullable"), new Qb.c("edu.umd.cs.findbugs.annotations.Nullable"), new Qb.c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new Qb.c("edu.umd.cs.findbugs.annotations.CheckForNull"), new Qb.c("io.reactivex.annotations.Nullable"), new Qb.c("io.reactivex.rxjava3.annotations.Nullable"), new Qb.c("org.eclipse.jdt.annotation.Nullable"));
        f549s = setG2;
        f550t = X.g(cVar3, cVar7);
        f551u = X.k(X.k(X.k(X.k(X.j(X.j(new LinkedHashSet(), setG), setG2), cVar9), cVar2), cVar6), cVar8);
        f552v = X.g(I.f522o, I.f523p);
        f553w = X.g(I.f521n, I.f524q);
        f554x = Na.O.l(Ma.v.a(I.f511d, ob.o.a.f40889H), Ma.v.a(I.f513f, ob.o.a.f40897L), Ma.v.a(I.f515h, ob.o.a.f40971y), Ma.v.a(I.f516i, ob.o.a.f40905P));
        f555y = new Qb.c("kotlin.annotations.jvm.UnderMigration");
    }

    public static final Set a() {
        return f547q;
    }

    public static final Set b() {
        return f550t;
    }

    public static final Qb.c c() {
        return f542l;
    }

    public static final Qb.c d() {
        return f545o;
    }

    public static final Qb.c e() {
        return f546p;
    }

    public static final Qb.c f() {
        return f539i;
    }

    public static final Qb.c g() {
        return f541k;
    }

    public static final Qb.c h() {
        return f540j;
    }

    public static final Qb.c i() {
        return f536f;
    }

    public static final Qb.c j() {
        return f538h;
    }

    public static final Qb.c k() {
        return f532b;
    }

    public static final Set l() {
        return f553w;
    }

    public static final Set m() {
        return f548r;
    }

    public static final Set n() {
        return f549s;
    }

    public static final Set o() {
        return f552v;
    }

    public static final Qb.c p() {
        return f555y;
    }
}
