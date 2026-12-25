package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class S0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9916c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9918b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public S0(String str, String str2) {
        p026bb.n.g(str, "preorderPresaleEndTimeMillis");
        p026bb.n.g(str2, "preorderReleaseTimeMillis");
        this.f9917a = str;
        this.f9918b = str2;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "PreorderDetailsAndroid"), Ma.v.a("preorderPresaleEndTimeMillis", this.f9917a), Ma.v.a("preorderReleaseTimeMillis", this.f9918b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S0)) {
            return false;
        }
        S0 s10 = (S0) obj;
        return p026bb.n.c(this.f9917a, s10.f9917a) && p026bb.n.c(this.f9918b, s10.f9918b);
    }

    public int hashCode() {
        return (this.f9917a.hashCode() * 31) + this.f9918b.hashCode();
    }

    public String toString() {
        return "PreorderDetailsAndroid(preorderPresaleEndTimeMillis=" + this.f9917a + ", preorderReleaseTimeMillis=" + this.f9918b + ")";
    }
}
