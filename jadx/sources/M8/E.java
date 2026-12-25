package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f9670d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1074i f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1065f f9672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9673c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public E(EnumC1074i enumC1074i, EnumC1065f enumC1065f, String str) {
        p026bb.n.g(enumC1074i, "billingProgram");
        p026bb.n.g(enumC1065f, "playBillingChoiceImageLayout");
        this.f9671a = enumC1074i;
        this.f9672b = enumC1065f;
        this.f9673c = str;
    }

    public final EnumC1074i a() {
        return this.f9671a;
    }

    public final EnumC1065f b() {
        return this.f9672b;
    }

    public final String c() {
        return this.f9673c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f9671a == e10.f9671a && this.f9672b == e10.f9672b && p026bb.n.c(this.f9673c, e10.f9673c);
    }

    public int hashCode() {
        int iHashCode = ((this.f9671a.hashCode() * 31) + this.f9672b.hashCode()) * 31;
        String str = this.f9673c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GetBillingChoiceInfoParamsAndroid(billingProgram=" + this.f9671a + ", playBillingChoiceImageLayout=" + this.f9672b + ", userLocale=" + this.f9673c + ")";
    }
}
