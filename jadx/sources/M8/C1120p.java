package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1120p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10711e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1074i f10712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC1117o f10714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10715d;

    /* JADX INFO: renamed from: M8.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1120p a(Map map) {
            EnumC1074i enumC1074iA;
            p026bb.n.g(map, "json");
            Object obj = map.get("billingProgram");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (enumC1074iA = EnumC1074i.f10281r.a(str)) == null) {
                enumC1074iA = EnumC1074i.Unspecified;
            }
            Object obj2 = map.get("externalTransactionToken");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map.get("launchMode");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            EnumC1117o enumC1117oA = str3 != null ? EnumC1117o.f10698r.a(str3) : null;
            Object obj4 = map.get("linkUri");
            return new C1120p(enumC1074iA, str2, enumC1117oA, obj4 instanceof String ? (String) obj4 : null);
        }

        private a() {
        }
    }

    public C1120p(EnumC1074i enumC1074i, String str, EnumC1117o enumC1117o, String str2) {
        p026bb.n.g(enumC1074i, "billingProgram");
        this.f10712a = enumC1074i;
        this.f10713b = str;
        this.f10714c = enumC1117o;
        this.f10715d = str2;
    }

    public final EnumC1074i a() {
        return this.f10712a;
    }

    public final String b() {
        return this.f10713b;
    }

    public final EnumC1117o c() {
        return this.f10714c;
    }

    public final String d() {
        return this.f10715d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1120p)) {
            return false;
        }
        C1120p c1120p = (C1120p) obj;
        return this.f10712a == c1120p.f10712a && p026bb.n.c(this.f10713b, c1120p.f10713b) && this.f10714c == c1120p.f10714c && p026bb.n.c(this.f10715d, c1120p.f10715d);
    }

    public int hashCode() {
        int iHashCode = this.f10712a.hashCode() * 31;
        String str = this.f10713b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnumC1117o enumC1117o = this.f10714c;
        int iHashCode3 = (iHashCode2 + (enumC1117o == null ? 0 : enumC1117o.hashCode())) * 31;
        String str2 = this.f10715d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DeveloperBillingOptionParamsAndroid(billingProgram=" + this.f10712a + ", externalTransactionToken=" + this.f10713b + ", launchMode=" + this.f10714c + ", linkUri=" + this.f10715d + ")";
    }
}
