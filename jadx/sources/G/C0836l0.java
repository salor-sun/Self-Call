package G;

/* JADX INFO: renamed from: G.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0836l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5932b;

    public C0836l0(Object obj, Object obj2) {
        this.f5931a = obj;
        this.f5932b = obj2;
    }

    private final int a(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0836l0)) {
            return false;
        }
        C0836l0 c0836l0 = (C0836l0) obj;
        return p026bb.n.c(this.f5931a, c0836l0.f5931a) && p026bb.n.c(this.f5932b, c0836l0.f5932b);
    }

    public int hashCode() {
        return (a(this.f5931a) * 31) + a(this.f5932b);
    }

    public String toString() {
        return "JoinedKey(left=" + this.f5931a + ", right=" + this.f5932b + ')';
    }
}
