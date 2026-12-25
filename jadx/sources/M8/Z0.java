package M8;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface Z0 {

    public static final class a implements Z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final V0 f10164a;

        public a(V0 v10) {
            p026bb.n.g(v10, "value");
            this.f10164a = v10;
        }

        @Override // M8.Z0
        public Map a() {
            return this.f10164a.a();
        }

        public final V0 b() {
            return this.f10164a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && p026bb.n.c(this.f10164a, ((a) obj).f10164a);
        }

        public int hashCode() {
            return this.f10164a.hashCode();
        }

        public String toString() {
            return "ProductItem(value=" + this.f10164a + ")";
        }
    }

    public static final class b implements Z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC1061d1 f10165a;

        public b(InterfaceC1061d1 interfaceC1061d1) {
            p026bb.n.g(interfaceC1061d1, "value");
            this.f10165a = interfaceC1061d1;
        }

        @Override // M8.Z0
        public Map a() {
            return this.f10165a.a();
        }

        public final InterfaceC1061d1 b() {
            return this.f10165a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && p026bb.n.c(this.f10165a, ((b) obj).f10165a);
        }

        public int hashCode() {
            return this.f10165a.hashCode();
        }

        public String toString() {
            return "ProductSubscriptionItem(value=" + this.f10165a + ")";
        }
    }

    Map a();
}
