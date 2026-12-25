package M8;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1130s1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f10767g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10768h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1120p f10769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f10770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f10774f;

    /* JADX INFO: renamed from: M8.s1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1130s1(C1120p c1120p, Boolean bool, String str, String str2, String str3, List list) {
        p026bb.n.g(list, "skus");
        this.f10769a = c1120p;
        this.f10770b = bool;
        this.f10771c = str;
        this.f10772d = str2;
        this.f10773e = str3;
        this.f10774f = list;
    }

    public final C1120p a() {
        return this.f10769a;
    }

    public final String b() {
        return this.f10771c;
    }

    public final String c() {
        return this.f10772d;
    }

    public final String d() {
        return this.f10773e;
    }

    public final List e() {
        return this.f10774f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1130s1)) {
            return false;
        }
        C1130s1 c1130s1 = (C1130s1) obj;
        return p026bb.n.c(this.f10769a, c1130s1.f10769a) && p026bb.n.c(this.f10770b, c1130s1.f10770b) && p026bb.n.c(this.f10771c, c1130s1.f10771c) && p026bb.n.c(this.f10772d, c1130s1.f10772d) && p026bb.n.c(this.f10773e, c1130s1.f10773e) && p026bb.n.c(this.f10774f, c1130s1.f10774f);
    }

    public final Boolean f() {
        return this.f10770b;
    }

    public int hashCode() {
        C1120p c1120p = this.f10769a;
        int iHashCode = (c1120p == null ? 0 : c1120p.hashCode()) * 31;
        Boolean bool = this.f10770b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f10771c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f10772d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10773e;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f10774f.hashCode();
    }

    public String toString() {
        return "RequestPurchaseAndroidProps(developerBillingOption=" + this.f10769a + ", isOfferPersonalized=" + this.f10770b + ", obfuscatedAccountId=" + this.f10771c + ", obfuscatedProfileId=" + this.f10772d + ", offerToken=" + this.f10773e + ", skus=" + this.f10774f + ")";
    }
}
