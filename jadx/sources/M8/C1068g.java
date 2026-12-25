package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1068g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10259c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10261b;

    /* JADX INFO: renamed from: M8.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1068g(String str, String str2) {
        p026bb.n.g(str, "playBillingChoiceImageUrl");
        this.f10260a = str;
        this.f10261b = str2;
    }

    public final String a() {
        return this.f10260a;
    }

    public final Map b() {
        return Na.O.l(Ma.v.a("__typename", "BillingChoiceInfoAndroid"), Ma.v.a("playBillingChoiceImageUrl", this.f10260a), Ma.v.a("playBillingLoyaltyInfo", this.f10261b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1068g)) {
            return false;
        }
        C1068g c1068g = (C1068g) obj;
        return p026bb.n.c(this.f10260a, c1068g.f10260a) && p026bb.n.c(this.f10261b, c1068g.f10261b);
    }

    public int hashCode() {
        int iHashCode = this.f10260a.hashCode() * 31;
        String str = this.f10261b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BillingChoiceInfoAndroid(playBillingChoiceImageUrl=" + this.f10260a + ", playBillingLoyaltyInfo=" + this.f10261b + ")";
    }
}
