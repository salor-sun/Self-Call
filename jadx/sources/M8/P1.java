package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class P1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9867c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9869b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public P1(String str, String str2) {
        p026bb.n.g(str, "endTimeMillis");
        p026bb.n.g(str2, "startTimeMillis");
        this.f9868a = str;
        this.f9869b = str2;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "ValidTimeWindowAndroid"), Ma.v.a("endTimeMillis", this.f9868a), Ma.v.a("startTimeMillis", this.f9869b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P1)) {
            return false;
        }
        P1 p10 = (P1) obj;
        return p026bb.n.c(this.f9868a, p10.f9868a) && p026bb.n.c(this.f9869b, p10.f9869b);
    }

    public int hashCode() {
        return (this.f9868a.hashCode() * 31) + this.f9869b.hashCode();
    }

    public String toString() {
        return "ValidTimeWindowAndroid(endTimeMillis=" + this.f9868a + ", startTimeMillis=" + this.f9869b + ")";
    }
}
