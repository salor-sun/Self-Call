package O8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f12337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f12338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f12339f;

    public n(String str, String str2, String str3, o oVar, String str4, long j10) {
        p026bb.n.g(str3, "message");
        p026bb.n.g(oVar, "status");
        this.f12334a = str;
        this.f12335b = str2;
        this.f12336c = str3;
        this.f12337d = oVar;
        this.f12338e = str4;
        this.f12339f = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return p026bb.n.c(this.f12334a, nVar.f12334a) && p026bb.n.c(this.f12335b, nVar.f12335b) && p026bb.n.c(this.f12336c, nVar.f12336c) && this.f12337d == nVar.f12337d && p026bb.n.c(this.f12338e, nVar.f12338e) && this.f12339f == nVar.f12339f;
    }

    public int hashCode() {
        String str = this.f12334a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f12335b;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f12336c.hashCode()) * 31) + this.f12337d.hashCode()) * 31;
        String str3 = this.f12338e;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.f12339f);
    }

    public String toString() {
        return "PurchaseResultData(productId=" + this.f12334a + ", transactionId=" + this.f12335b + ", message=" + this.f12336c + ", status=" + this.f12337d + ", code=" + this.f12338e + ", timestamp=" + this.f12339f + ")";
    }

    public /* synthetic */ n(String str, String str2, String str3, o oVar, String str4, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? o.Success : oVar, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? System.currentTimeMillis() : j10);
    }
}
