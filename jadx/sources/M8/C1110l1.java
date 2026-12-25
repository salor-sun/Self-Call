package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1110l1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10677d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f10678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f10679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f10680c;

    /* JADX INFO: renamed from: M8.l1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1110l1 a(Map map) {
            p026bb.n.g(map, "json");
            Object obj = map.get("alsoPublishToEventListenerIOS");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            Object obj2 = map.get("includeSuspendedAndroid");
            Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            Object obj3 = map.get("onlyIncludeActiveItemsIOS");
            return new C1110l1(bool, bool2, obj3 instanceof Boolean ? (Boolean) obj3 : null);
        }

        private a() {
        }
    }

    public C1110l1(Boolean bool, Boolean bool2, Boolean bool3) {
        this.f10678a = bool;
        this.f10679b = bool2;
        this.f10680c = bool3;
    }

    public final Boolean a() {
        return this.f10679b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110l1)) {
            return false;
        }
        C1110l1 c1110l1 = (C1110l1) obj;
        return p026bb.n.c(this.f10678a, c1110l1.f10678a) && p026bb.n.c(this.f10679b, c1110l1.f10679b) && p026bb.n.c(this.f10680c, c1110l1.f10680c);
    }

    public int hashCode() {
        Boolean bool = this.f10678a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f10679b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f10680c;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        return "PurchaseOptions(alsoPublishToEventListenerIOS=" + this.f10678a + ", includeSuspendedAndroid=" + this.f10679b + ", onlyIncludeActiveItemsIOS=" + this.f10680c + ")";
    }
}
