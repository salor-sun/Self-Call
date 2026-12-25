package M8;

/* JADX INFO: renamed from: M8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1053b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f10189b;

    public C1053b(Object obj, Object obj2) {
        this.f10188a = obj;
        this.f10189b = obj2;
    }

    public final Object a() {
        return this.f10188a;
    }

    public final Object b() {
        return this.f10189b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1053b)) {
            return false;
        }
        C1053b c1053b = (C1053b) obj;
        return p026bb.n.c(this.f10188a, c1053b.f10188a) && p026bb.n.c(this.f10189b, c1053b.f10189b);
    }

    public int hashCode() {
        Object obj = this.f10188a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10189b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "AllProductQueryResults(inApp=" + this.f10188a + ", subscriptions=" + this.f10189b + ")";
    }
}
