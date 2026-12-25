package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1128s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10761d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC1070g1 f10764c;

    /* JADX INFO: renamed from: M8.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1128s(String str, String str2, EnumC1070g1 enumC1070g1) {
        p026bb.n.g(str, "id");
        p026bb.n.g(enumC1070g1, "type");
        this.f10762a = str;
        this.f10763b = str2;
        this.f10764c = enumC1070g1;
    }

    public final String a() {
        return this.f10762a;
    }

    public final Map b() {
        return Na.O.l(Ma.v.a("__typename", "DeveloperProvidedBillingProductAndroid"), Ma.v.a("id", this.f10762a), Ma.v.a("offerToken", this.f10763b), Ma.v.a("type", this.f10764c.f()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1128s)) {
            return false;
        }
        C1128s c1128s = (C1128s) obj;
        return p026bb.n.c(this.f10762a, c1128s.f10762a) && p026bb.n.c(this.f10763b, c1128s.f10763b) && this.f10764c == c1128s.f10764c;
    }

    public int hashCode() {
        int iHashCode = this.f10762a.hashCode() * 31;
        String str = this.f10763b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f10764c.hashCode();
    }

    public String toString() {
        return "DeveloperProvidedBillingProductAndroid(id=" + this.f10762a + ", offerToken=" + this.f10763b + ", type=" + this.f10764c + ")";
    }
}
