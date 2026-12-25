package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class C1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9665b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9666a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1 a(Map map) {
            p026bb.n.g(map, "json");
            Object obj = map.get("jws");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return null;
            }
            return new C1(str);
        }

        private a() {
        }
    }

    public C1(String str) {
        p026bb.n.g(str, "jws");
        this.f9666a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1) && p026bb.n.c(this.f9666a, ((C1) obj).f9666a);
    }

    public int hashCode() {
        return this.f9666a.hashCode();
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitAppleProps(jws=" + this.f9666a + ")";
    }
}
