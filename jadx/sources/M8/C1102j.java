package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1102j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10650e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1074i f10651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1071h f10652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f10654d;

    /* JADX INFO: renamed from: M8.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1102j(EnumC1074i enumC1074i, EnumC1071h enumC1071h, boolean z10, Boolean bool) {
        p026bb.n.g(enumC1074i, "billingProgram");
        this.f10651a = enumC1074i;
        this.f10652b = enumC1071h;
        this.f10653c = z10;
        this.f10654d = bool;
    }

    public final EnumC1074i a() {
        return this.f10651a;
    }

    public final EnumC1071h b() {
        return this.f10652b;
    }

    public final boolean c() {
        return this.f10653c;
    }

    public final Boolean d() {
        return this.f10654d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102j)) {
            return false;
        }
        C1102j c1102j = (C1102j) obj;
        return this.f10651a == c1102j.f10651a && this.f10652b == c1102j.f10652b && this.f10653c == c1102j.f10653c && p026bb.n.c(this.f10654d, c1102j.f10654d);
    }

    public int hashCode() {
        int iHashCode = this.f10651a.hashCode() * 31;
        EnumC1071h enumC1071h = this.f10652b;
        int iHashCode2 = (((iHashCode + (enumC1071h == null ? 0 : enumC1071h.hashCode())) * 31) + Boolean.hashCode(this.f10653c)) * 31;
        Boolean bool = this.f10654d;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BillingProgramAvailabilityResultAndroid(billingProgram=" + this.f10651a + ", choiceScreenType=" + this.f10652b + ", isAvailable=" + this.f10653c + ", isExternalLinkAvailable=" + this.f10654d + ")";
    }
}
