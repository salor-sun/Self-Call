package M8;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class V1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10111c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E1 f10112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1119o1 f10113b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final V1 a(Map map) {
            EnumC1119o1 enumC1119o1A;
            p026bb.n.g(map, "json");
            Object obj = map.get("iapkit");
            Map map2 = obj instanceof Map ? (Map) obj : null;
            E1 e1A = map2 != null ? E1.f9679f.a(map2) : null;
            Object obj2 = map.get("provider");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null || (enumC1119o1A = EnumC1119o1.f10706r.a(str)) == null) {
                enumC1119o1A = EnumC1119o1.Iapkit;
            }
            return new V1(e1A, enumC1119o1A);
        }

        private a() {
        }
    }

    public V1(E1 e10, EnumC1119o1 enumC1119o1) {
        p026bb.n.g(enumC1119o1, "provider");
        this.f10112a = e10;
        this.f10113b = enumC1119o1;
    }

    public final E1 a() {
        return this.f10112a;
    }

    public final EnumC1119o1 b() {
        return this.f10113b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V1)) {
            return false;
        }
        V1 v10 = (V1) obj;
        return p026bb.n.c(this.f10112a, v10.f10112a) && this.f10113b == v10.f10113b;
    }

    public int hashCode() {
        E1 e10 = this.f10112a;
        return ((e10 == null ? 0 : e10.hashCode()) * 31) + this.f10113b.hashCode();
    }

    public String toString() {
        return "VerifyPurchaseWithProviderProps(iapkit=" + this.f10112a + ", provider=" + this.f10113b + ")";
    }
}
