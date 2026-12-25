package M8;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1134u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10778c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1131t f10779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f10780b;

    /* JADX INFO: renamed from: M8.u$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1134u(C1131t c1131t, Integer num) {
        this.f10779a = c1131t;
        this.f10780b = num;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "DiscountDisplayInfoAndroid");
        C1131t c1131t = this.f10779a;
        return Na.O.l(pairA, Ma.v.a("discountAmount", c1131t != null ? c1131t.a() : null), Ma.v.a("percentageDiscount", this.f10780b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134u)) {
            return false;
        }
        C1134u c1134u = (C1134u) obj;
        return p026bb.n.c(this.f10779a, c1134u.f10779a) && p026bb.n.c(this.f10780b, c1134u.f10780b);
    }

    public int hashCode() {
        C1131t c1131t = this.f10779a;
        int iHashCode = (c1131t == null ? 0 : c1131t.hashCode()) * 31;
        Integer num = this.f10780b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "DiscountDisplayInfoAndroid(discountAmount=" + this.f10779a + ", percentageDiscount=" + this.f10780b + ")";
    }
}
