package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class A1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9654c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9655d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y1 f9656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y1 f9657b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public A1(y1 y1Var, z1 z1Var, y1 y1Var2, z1 z1Var2) {
        this.f9656a = y1Var;
        this.f9657b = y1Var2;
    }

    public final y1 a() {
        return this.f9656a;
    }

    public final y1 b() {
        return this.f9657b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A1)) {
            return false;
        }
        A1 a10 = (A1) obj;
        return p026bb.n.c(this.f9656a, a10.f9656a) && p026bb.n.c(null, null) && p026bb.n.c(this.f9657b, a10.f9657b) && p026bb.n.c(null, null);
    }

    public int hashCode() {
        y1 y1Var = this.f9656a;
        int iHashCode = (y1Var == null ? 0 : y1Var.hashCode()) * 961;
        y1 y1Var2 = this.f9657b;
        return (iHashCode + (y1Var2 != null ? y1Var2.hashCode() : 0)) * 31;
    }

    public String toString() {
        return "RequestSubscriptionPropsByPlatforms(android=" + this.f9656a + ", apple=" + ((Object) null) + ", google=" + this.f9657b + ", ios=" + ((Object) null) + ")";
    }

    public /* synthetic */ A1(y1 y1Var, z1 z1Var, y1 y1Var2, z1 z1Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : y1Var, (i10 & 2) != 0 ? null : z1Var, (i10 & 4) != 0 ? null : y1Var2, (i10 & 8) != 0 ? null : z1Var2);
    }
}
