package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1131t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10775c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10777b;

    /* JADX INFO: renamed from: M8.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1131t(String str, String str2) {
        p026bb.n.g(str, "discountAmountMicros");
        p026bb.n.g(str2, "formattedDiscountAmount");
        this.f10776a = str;
        this.f10777b = str2;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "DiscountAmountAndroid"), Ma.v.a("discountAmountMicros", this.f10776a), Ma.v.a("formattedDiscountAmount", this.f10777b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131t)) {
            return false;
        }
        C1131t c1131t = (C1131t) obj;
        return p026bb.n.c(this.f10776a, c1131t.f10776a) && p026bb.n.c(this.f10777b, c1131t.f10777b);
    }

    public int hashCode() {
        return (this.f10776a.hashCode() * 31) + this.f10777b.hashCode();
    }

    public String toString() {
        return "DiscountAmountAndroid(discountAmountMicros=" + this.f10776a + ", formattedDiscountAmount=" + this.f10777b + ")";
    }
}
