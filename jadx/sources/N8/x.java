package N8;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11592b;

    public x(String str, String str2) {
        this.f11591a = str;
        this.f11592b = str2;
    }

    public final String a() {
        return this.f11592b;
    }

    public final String b() {
        return this.f11591a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return p026bb.n.c(this.f11591a, xVar.f11591a) && p026bb.n.c(this.f11592b, xVar.f11592b);
    }

    public int hashCode() {
        String str = this.f11591a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f11592b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionBasePlanOffer(offerToken=" + this.f11591a + ", basePlanId=" + this.f11592b + ")";
    }
}
