package Ab;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f485d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C f486e = new C(O.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ma.h f488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f489c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C a() {
            return C.f486e;
        }

        private a() {
        }
    }

    public C(O o10, Ma.h hVar, O o11) {
        p026bb.n.g(o10, "reportLevelBefore");
        p026bb.n.g(o11, "reportLevelAfter");
        this.f487a = o10;
        this.f488b = hVar;
        this.f489c = o11;
    }

    public final O b() {
        return this.f489c;
    }

    public final O c() {
        return this.f487a;
    }

    public final Ma.h d() {
        return this.f488b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return this.f487a == c10.f487a && p026bb.n.c(this.f488b, c10.f488b) && this.f489c == c10.f489c;
    }

    public int hashCode() {
        int iHashCode = this.f487a.hashCode() * 31;
        Ma.h hVar = this.f488b;
        return ((iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31) + this.f489c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f487a + ", sinceVersion=" + this.f488b + ", reportLevelAfter=" + this.f489c + ')';
    }

    public /* synthetic */ C(O o10, Ma.h hVar, O o11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o10, (i10 & 2) != 0 ? new Ma.h(1, 0) : hVar, (i10 & 4) != 0 ? o10 : o11);
    }
}
