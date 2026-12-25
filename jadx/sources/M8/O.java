package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class O {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9837f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1074i f9838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC1145y f9840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EnumC1147z f9841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9842e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public O(EnumC1074i enumC1074i, String str, EnumC1145y enumC1145y, EnumC1147z enumC1147z, String str2) {
        p026bb.n.g(enumC1074i, "billingProgram");
        p026bb.n.g(enumC1145y, "launchMode");
        p026bb.n.g(enumC1147z, "linkType");
        p026bb.n.g(str2, "linkUri");
        this.f9838a = enumC1074i;
        this.f9839b = str;
        this.f9840c = enumC1145y;
        this.f9841d = enumC1147z;
        this.f9842e = str2;
    }

    public final EnumC1074i a() {
        return this.f9838a;
    }

    public final String b() {
        return this.f9839b;
    }

    public final EnumC1145y c() {
        return this.f9840c;
    }

    public final EnumC1147z d() {
        return this.f9841d;
    }

    public final String e() {
        return this.f9842e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        return this.f9838a == o10.f9838a && p026bb.n.c(this.f9839b, o10.f9839b) && this.f9840c == o10.f9840c && this.f9841d == o10.f9841d && p026bb.n.c(this.f9842e, o10.f9842e);
    }

    public int hashCode() {
        int iHashCode = this.f9838a.hashCode() * 31;
        String str = this.f9839b;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f9840c.hashCode()) * 31) + this.f9841d.hashCode()) * 31) + this.f9842e.hashCode();
    }

    public String toString() {
        return "LaunchExternalLinkParamsAndroid(billingProgram=" + this.f9838a + ", externalTransactionToken=" + this.f9839b + ", launchMode=" + this.f9840c + ", linkType=" + this.f9841d + ", linkUri=" + this.f9842e + ")";
    }
}
