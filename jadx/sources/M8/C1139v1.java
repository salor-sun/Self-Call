package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1139v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10809c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10810d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1130s1 f10811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1130s1 f10812b;

    /* JADX INFO: renamed from: M8.v1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1139v1(C1130s1 c1130s1, AbstractC1133t1 abstractC1133t1, C1130s1 c1130s2, AbstractC1133t1 abstractC1133t2) {
        this.f10811a = c1130s1;
        this.f10812b = c1130s2;
    }

    public final C1130s1 a() {
        return this.f10811a;
    }

    public final C1130s1 b() {
        return this.f10812b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1139v1)) {
            return false;
        }
        C1139v1 c1139v1 = (C1139v1) obj;
        return p026bb.n.c(this.f10811a, c1139v1.f10811a) && p026bb.n.c(null, null) && p026bb.n.c(this.f10812b, c1139v1.f10812b) && p026bb.n.c(null, null);
    }

    public int hashCode() {
        C1130s1 c1130s1 = this.f10811a;
        int iHashCode = (c1130s1 == null ? 0 : c1130s1.hashCode()) * 961;
        C1130s1 c1130s2 = this.f10812b;
        return (iHashCode + (c1130s2 != null ? c1130s2.hashCode() : 0)) * 31;
    }

    public String toString() {
        return "RequestPurchasePropsByPlatforms(android=" + this.f10811a + ", apple=" + ((Object) null) + ", google=" + this.f10812b + ", ios=" + ((Object) null) + ")";
    }

    public /* synthetic */ C1139v1(C1130s1 c1130s1, AbstractC1133t1 abstractC1133t1, C1130s1 c1130s2, AbstractC1133t1 abstractC1133t2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c1130s1, (i10 & 2) != 0 ? null : abstractC1133t1, (i10 & 4) != 0 ? null : c1130s2, (i10 & 8) != 0 ? null : abstractC1133t2);
    }
}
