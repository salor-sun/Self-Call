package M8;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1107k1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f10661j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f10662k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1143x f10663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f10665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f10668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f10670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private G1 f10671i;

    /* JADX INFO: renamed from: M8.k1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1107k1(EnumC1143x enumC1143x, String str, Boolean bool, String str2, String str3, List list, String str4, Integer num) {
        p026bb.n.g(enumC1143x, "code");
        p026bb.n.g(str2, "message");
        this.f10663a = enumC1143x;
        this.f10664b = str;
        this.f10665c = bool;
        this.f10666d = str2;
        this.f10667e = str3;
        this.f10668f = list;
        this.f10669g = str4;
        this.f10670h = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107k1)) {
            return false;
        }
        C1107k1 c1107k1 = (C1107k1) obj;
        return this.f10663a == c1107k1.f10663a && p026bb.n.c(this.f10664b, c1107k1.f10664b) && p026bb.n.c(this.f10665c, c1107k1.f10665c) && p026bb.n.c(this.f10666d, c1107k1.f10666d) && p026bb.n.c(this.f10667e, c1107k1.f10667e) && p026bb.n.c(this.f10668f, c1107k1.f10668f) && p026bb.n.c(this.f10669g, c1107k1.f10669g) && p026bb.n.c(this.f10670h, c1107k1.f10670h);
    }

    public int hashCode() {
        int iHashCode = this.f10663a.hashCode() * 31;
        String str = this.f10664b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f10665c;
        int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.f10666d.hashCode()) * 31;
        String str2 = this.f10667e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f10668f;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f10669g;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f10670h;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PurchaseError(code=" + this.f10663a + ", debugMessage=" + this.f10664b + ", isEmptyProductList=" + this.f10665c + ", message=" + this.f10666d + ", productId=" + this.f10667e + ", productIds=" + this.f10668f + ", productType=" + this.f10669g + ", responseCode=" + this.f10670h + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1107k1(EnumC1143x enumC1143x, String str, Boolean bool, String str2, String str3, List list, String str4, Integer num, G1 g10) {
        this(enumC1143x, str, bool, str2, str3, list, str4, num);
        p026bb.n.g(enumC1143x, "code");
        p026bb.n.g(str2, "message");
        this.f10671i = g10;
    }
}
