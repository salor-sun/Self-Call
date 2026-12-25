package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class J1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9779c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f9780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9781b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public J1(K1 k10, int i10) {
        p026bb.n.g(k10, "unit");
        this.f9780a = k10;
        this.f9781b = i10;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "SubscriptionPeriod"), Ma.v.a("unit", this.f9780a.f()), Ma.v.a("value", Integer.valueOf(this.f9781b)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J1)) {
            return false;
        }
        J1 j10 = (J1) obj;
        return this.f9780a == j10.f9780a && this.f9781b == j10.f9781b;
    }

    public int hashCode() {
        return (this.f9780a.hashCode() * 31) + Integer.hashCode(this.f9781b);
    }

    public String toString() {
        return "SubscriptionPeriod(unit=" + this.f9780a + ", value=" + this.f9781b + ")";
    }
}
