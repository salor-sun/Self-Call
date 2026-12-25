package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class T0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f10087g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10093f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public T0(int i10, String str, String str2, String str3, String str4, int i11) {
        p026bb.n.g(str, "billingPeriod");
        p026bb.n.g(str2, "formattedPrice");
        p026bb.n.g(str3, "priceAmountMicros");
        p026bb.n.g(str4, "priceCurrencyCode");
        this.f10088a = i10;
        this.f10089b = str;
        this.f10090c = str2;
        this.f10091d = str3;
        this.f10092e = str4;
        this.f10093f = i11;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "PricingPhaseAndroid"), Ma.v.a("billingCycleCount", Integer.valueOf(this.f10088a)), Ma.v.a("billingPeriod", this.f10089b), Ma.v.a("formattedPrice", this.f10090c), Ma.v.a("priceAmountMicros", this.f10091d), Ma.v.a("priceCurrencyCode", this.f10092e), Ma.v.a("recurrenceMode", Integer.valueOf(this.f10093f)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t10 = (T0) obj;
        return this.f10088a == t10.f10088a && p026bb.n.c(this.f10089b, t10.f10089b) && p026bb.n.c(this.f10090c, t10.f10090c) && p026bb.n.c(this.f10091d, t10.f10091d) && p026bb.n.c(this.f10092e, t10.f10092e) && this.f10093f == t10.f10093f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f10088a) * 31) + this.f10089b.hashCode()) * 31) + this.f10090c.hashCode()) * 31) + this.f10091d.hashCode()) * 31) + this.f10092e.hashCode()) * 31) + Integer.hashCode(this.f10093f);
    }

    public String toString() {
        return "PricingPhaseAndroid(billingCycleCount=" + this.f10088a + ", billingPeriod=" + this.f10089b + ", formattedPrice=" + this.f10090c + ", priceAmountMicros=" + this.f10091d + ", priceCurrencyCode=" + this.f10092e + ", recurrenceMode=" + this.f10093f + ")";
    }
}
