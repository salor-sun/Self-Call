package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class R1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9910f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f9912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9915e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public R1(String str, Boolean bool, String str2, String str3, String str4) {
        p026bb.n.g(str, "accessToken");
        p026bb.n.g(str2, "packageName");
        p026bb.n.g(str3, "purchaseToken");
        p026bb.n.g(str4, "sku");
        this.f9911a = str;
        this.f9912b = bool;
        this.f9913c = str2;
        this.f9914d = str3;
        this.f9915e = str4;
    }

    public final String a() {
        return this.f9911a;
    }

    public final String b() {
        return this.f9913c;
    }

    public final String c() {
        return this.f9914d;
    }

    public final String d() {
        return this.f9915e;
    }

    public final Boolean e() {
        return this.f9912b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R1)) {
            return false;
        }
        R1 r10 = (R1) obj;
        return p026bb.n.c(this.f9911a, r10.f9911a) && p026bb.n.c(this.f9912b, r10.f9912b) && p026bb.n.c(this.f9913c, r10.f9913c) && p026bb.n.c(this.f9914d, r10.f9914d) && p026bb.n.c(this.f9915e, r10.f9915e);
    }

    public int hashCode() {
        int iHashCode = this.f9911a.hashCode() * 31;
        Boolean bool = this.f9912b;
        return ((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.f9913c.hashCode()) * 31) + this.f9914d.hashCode()) * 31) + this.f9915e.hashCode();
    }

    public String toString() {
        return "VerifyPurchaseGoogleOptions(accessToken=" + this.f9911a + ", isSub=" + this.f9912b + ", packageName=" + this.f9913c + ", purchaseToken=" + this.f9914d + ", sku=" + this.f9915e + ")";
    }
}
