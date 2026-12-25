package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1105k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10657c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1074i f10658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10659b;

    /* JADX INFO: renamed from: M8.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1105k(EnumC1074i enumC1074i, String str) {
        p026bb.n.g(enumC1074i, "billingProgram");
        p026bb.n.g(str, "externalTransactionToken");
        this.f10658a = enumC1074i;
        this.f10659b = str;
    }

    public final EnumC1074i a() {
        return this.f10658a;
    }

    public final String b() {
        return this.f10659b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105k)) {
            return false;
        }
        C1105k c1105k = (C1105k) obj;
        return this.f10658a == c1105k.f10658a && p026bb.n.c(this.f10659b, c1105k.f10659b);
    }

    public int hashCode() {
        return (this.f10658a.hashCode() * 31) + this.f10659b.hashCode();
    }

    public String toString() {
        return "BillingProgramInformationDialogParamsAndroid(billingProgram=" + this.f10658a + ", externalTransactionToken=" + this.f10659b + ")";
    }
}
