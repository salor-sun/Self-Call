package O8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f12277d;

    public a(String str, String str2, String str3, long j10) {
        p026bb.n.g(str, "code");
        p026bb.n.g(str2, "message");
        this.f12274a = str;
        this.f12275b = str2;
        this.f12276c = str3;
        this.f12277d = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return p026bb.n.c(this.f12274a, aVar.f12274a) && p026bb.n.c(this.f12275b, aVar.f12275b) && p026bb.n.c(this.f12276c, aVar.f12276c) && this.f12277d == aVar.f12277d;
    }

    public int hashCode() {
        int iHashCode = ((this.f12274a.hashCode() * 31) + this.f12275b.hashCode()) * 31;
        String str = this.f12276c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f12277d);
    }

    public String toString() {
        return "ErrorData(code=" + this.f12274a + ", message=" + this.f12275b + ", productId=" + this.f12276c + ", timestamp=" + this.f12277d + ")";
    }

    public /* synthetic */ a(String str, String str2, String str3, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? System.currentTimeMillis() : j10);
    }
}
