package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1108l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10672c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1074i f10673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10674b;

    /* JADX INFO: renamed from: M8.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1108l(EnumC1074i enumC1074i, String str) {
        p026bb.n.g(enumC1074i, "billingProgram");
        p026bb.n.g(str, "externalTransactionToken");
        this.f10673a = enumC1074i;
        this.f10674b = str;
    }

    public final String a() {
        return this.f10674b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108l)) {
            return false;
        }
        C1108l c1108l = (C1108l) obj;
        return this.f10673a == c1108l.f10673a && p026bb.n.c(this.f10674b, c1108l.f10674b);
    }

    public int hashCode() {
        return (this.f10673a.hashCode() * 31) + this.f10674b.hashCode();
    }

    public String toString() {
        return "BillingProgramReportingDetailsAndroid(billingProgram=" + this.f10673a + ", externalTransactionToken=" + this.f10674b + ")";
    }
}
