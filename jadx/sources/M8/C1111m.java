package M8;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1111m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10681d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1 f10684c;

    /* JADX INFO: renamed from: M8.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1111m(String str, int i10, G1 g10) {
        this.f10682a = str;
        this.f10683b = i10;
        this.f10684c = g10;
    }

    public final Map a() {
        Pair pairA = Ma.v.a("__typename", "BillingResultAndroid");
        Pair pairA2 = Ma.v.a("debugMessage", this.f10682a);
        Pair pairA3 = Ma.v.a("responseCode", Integer.valueOf(this.f10683b));
        G1 g10 = this.f10684c;
        return Na.O.l(pairA, pairA2, pairA3, Ma.v.a("subResponseCode", g10 != null ? g10.f() : null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1111m)) {
            return false;
        }
        C1111m c1111m = (C1111m) obj;
        return p026bb.n.c(this.f10682a, c1111m.f10682a) && this.f10683b == c1111m.f10683b && this.f10684c == c1111m.f10684c;
    }

    public int hashCode() {
        String str = this.f10682a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f10683b)) * 31;
        G1 g10 = this.f10684c;
        return iHashCode + (g10 != null ? g10.hashCode() : 0);
    }

    public String toString() {
        return "BillingResultAndroid(debugMessage=" + this.f10682a + ", responseCode=" + this.f10683b + ", subResponseCode=" + this.f10684c + ")";
    }
}
