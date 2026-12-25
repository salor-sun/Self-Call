package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1127r1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10758c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10760b;

    /* JADX INFO: renamed from: M8.r1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1127r1(String str, String str2) {
        p026bb.n.g(str2, "rentalPeriod");
        this.f10759a = str;
        this.f10760b = str2;
    }

    public final Map a() {
        return Na.O.l(Ma.v.a("__typename", "RentalDetailsAndroid"), Ma.v.a("rentalExpirationPeriod", this.f10759a), Ma.v.a("rentalPeriod", this.f10760b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127r1)) {
            return false;
        }
        C1127r1 c1127r1 = (C1127r1) obj;
        return p026bb.n.c(this.f10759a, c1127r1.f10759a) && p026bb.n.c(this.f10760b, c1127r1.f10760b);
    }

    public int hashCode() {
        String str = this.f10759a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.f10760b.hashCode();
    }

    public String toString() {
        return "RentalDetailsAndroid(rentalExpirationPeriod=" + this.f10759a + ", rentalPeriod=" + this.f10760b + ")";
    }
}
