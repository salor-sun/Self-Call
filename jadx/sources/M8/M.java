package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f9810d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1059d f9811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1071h f9812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC1074i f9813c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final M a(Map map) {
            EnumC1071h enumC1071hA;
            p026bb.n.g(map, "json");
            Object obj = map.get("alternativeBillingModeAndroid");
            String str = obj instanceof String ? (String) obj : null;
            EnumC1059d enumC1059dA = str != null ? EnumC1059d.f10212r.a(str) : null;
            Object obj2 = map.get("billingChoiceScreenTypeAndroid");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null || (enumC1071hA = EnumC1071h.f10270r.a(str2)) == null) {
                enumC1071hA = EnumC1071h.GoogleRendered;
            }
            Object obj3 = map.get("enableBillingProgramAndroid");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            return new M(enumC1059dA, enumC1071hA, str3 != null ? EnumC1074i.f10281r.a(str3) : null);
        }

        private a() {
        }
    }

    public M(EnumC1059d enumC1059d, EnumC1071h enumC1071h, EnumC1074i enumC1074i) {
        this.f9811a = enumC1059d;
        this.f9812b = enumC1071h;
        this.f9813c = enumC1074i;
    }

    public final EnumC1059d a() {
        return this.f9811a;
    }

    public final EnumC1071h b() {
        return this.f9812b;
    }

    public final EnumC1074i c() {
        return this.f9813c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m10 = (M) obj;
        return this.f9811a == m10.f9811a && this.f9812b == m10.f9812b && this.f9813c == m10.f9813c;
    }

    public int hashCode() {
        EnumC1059d enumC1059d = this.f9811a;
        int iHashCode = (enumC1059d == null ? 0 : enumC1059d.hashCode()) * 31;
        EnumC1071h enumC1071h = this.f9812b;
        int iHashCode2 = (iHashCode + (enumC1071h == null ? 0 : enumC1071h.hashCode())) * 31;
        EnumC1074i enumC1074i = this.f9813c;
        return iHashCode2 + (enumC1074i != null ? enumC1074i.hashCode() : 0);
    }

    public String toString() {
        return "InitConnectionConfig(alternativeBillingModeAndroid=" + this.f9811a + ", billingChoiceScreenTypeAndroid=" + this.f9812b + ", enableBillingProgramAndroid=" + this.f9813c + ")";
    }
}
