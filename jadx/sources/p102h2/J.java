package p102h2;

import G1.AbstractC0879a;

/* JADX INFO: loaded from: classes.dex */
public interface J {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f36865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f36866b;

        public a(K k10) {
            this(k10, k10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f36865a.equals(aVar.f36865a) && this.f36866b.equals(aVar.f36866b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f36865a.hashCode() * 31) + this.f36866b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            sb2.append(this.f36865a);
            if (this.f36865a.equals(this.f36866b)) {
                str = "";
            } else {
                str = ", " + this.f36866b;
            }
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public a(K k10, K k11) {
            this.f36865a = (K) AbstractC0879a.e(k10);
            this.f36866b = (K) AbstractC0879a.e(k11);
        }
    }

    public static class b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f36867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f36868b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // p102h2.J
        public a f(long j10) {
            return this.f36868b;
        }

        @Override // p102h2.J
        public boolean j() {
            return false;
        }

        @Override // p102h2.J
        public long m() {
            return this.f36867a;
        }

        public b(long j10, long j11) {
            this.f36867a = j10;
            this.f36868b = new a(j11 == 0 ? K.f36869c : new K(0L, j11));
        }
    }

    a f(long j10);

    boolean j();

    long m();
}
