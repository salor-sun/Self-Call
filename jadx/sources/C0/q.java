package C0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2364g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final q f2365h = new q(false, 0, false, 0, 0, null, null, 127, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E0.e f2371f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a() {
            return q.f2365h;
        }

        private a() {
        }
    }

    public /* synthetic */ q(boolean z10, int i10, boolean z11, int i11, int i12, y yVar, E0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12, yVar, eVar);
    }

    public final boolean b() {
        return this.f2368c;
    }

    public final int c() {
        return this.f2367b;
    }

    public final int d() {
        return this.f2370e;
    }

    public final int e() {
        return this.f2369d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f2366a != qVar.f2366a || !v.f(this.f2367b, qVar.f2367b) || this.f2368c != qVar.f2368c || !w.k(this.f2369d, qVar.f2369d) || !p.l(this.f2370e, qVar.f2370e)) {
            return false;
        }
        qVar.getClass();
        return p026bb.n.c(null, null) && p026bb.n.c(this.f2371f, qVar.f2371f);
    }

    public final y f() {
        return null;
    }

    public final boolean g() {
        return this.f2366a;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f2366a) * 31) + v.g(this.f2367b)) * 31) + Boolean.hashCode(this.f2368c)) * 31) + w.l(this.f2369d)) * 31) + p.m(this.f2370e)) * 961) + this.f2371f.hashCode();
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.f2366a + ", capitalization=" + ((Object) v.h(this.f2367b)) + ", autoCorrect=" + this.f2368c + ", keyboardType=" + ((Object) w.m(this.f2369d)) + ", imeAction=" + ((Object) p.n(this.f2370e)) + ", platformImeOptions=" + ((Object) null) + ", hintLocales=" + this.f2371f + ')';
    }

    private q(boolean z10, int i10, boolean z11, int i11, int i12, y yVar, E0.e eVar) {
        this.f2366a = z10;
        this.f2367b = i10;
        this.f2368c = z11;
        this.f2369d = i11;
        this.f2370e = i12;
        this.f2371f = eVar;
    }

    public /* synthetic */ q(boolean z10, int i10, boolean z11, int i11, int i12, y yVar, E0.e eVar, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? v.f2376a.b() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? w.f2382a.h() : i11, (i13 & 16) != 0 ? p.f2353b.a() : i12, (i13 & 32) != 0 ? null : yVar, (i13 & 64) != 0 ? E0.e.f4426s.b() : eVar, null);
    }
}
