package p159l3;

import android.content.Context;
import java.util.Map;
import p026bb.n;
import p313w3.AbstractC3092c;
import p313w3.AbstractC3093d;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p012ab.a f38724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38725b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f38726c = true;

        public static /* synthetic */ a d(a aVar, Context context, double d10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                d10 = AbstractC3093d.a(context);
            }
            return aVar.c(context, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long e(double d10, Context context) {
            return (long) (d10 * AbstractC3093d.g(context));
        }

        public final d b() {
            j aVar;
            k iVar = this.f38726c ? new i() : new p159l3.b();
            if (this.f38725b) {
                p012ab.a aVar2 = this.f38724a;
                if (aVar2 == null) {
                    throw new IllegalStateException("maxSizeBytesFactory == null");
                }
                long jLongValue = ((Number) aVar2.invoke()).longValue();
                aVar = jLongValue > 0 ? new h(jLongValue, iVar) : new p159l3.a(iVar);
            } else {
                aVar = new p159l3.a(iVar);
            }
            return new g(aVar, iVar);
        }

        public final a c(final Context context, final double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalArgumentException("percent must be in the range [0.0, 1.0].");
            }
            this.f38724a = new p012ab.a() { // from class: l3.c
                @Override // p012ab.a
                public final Object invoke() {
                    return Long.valueOf(d.a.e(d10, context));
                }
            };
            return this;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f38728b;

        public b(String str, Map map) {
            this.f38727a = str;
            this.f38728b = AbstractC3092c.d(map);
        }

        public final Map a() {
            return this.f38728b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return n.c(this.f38727a, bVar.f38727a) && n.c(this.f38728b, bVar.f38728b);
        }

        public int hashCode() {
            return (this.f38727a.hashCode() * 31) + this.f38728b.hashCode();
        }

        public String toString() {
            return "Key(key=" + this.f38727a + ", extras=" + this.f38728b + ')';
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p061e3.n f38729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f38730b;

        public c(p061e3.n nVar, Map map) {
            this.f38729a = nVar;
            this.f38730b = AbstractC3092c.d(map);
        }

        public final Map a() {
            return this.f38730b;
        }

        public final p061e3.n b() {
            return this.f38729a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return n.c(this.f38729a, cVar.f38729a) && n.c(this.f38730b, cVar.f38730b);
        }

        public int hashCode() {
            return (this.f38729a.hashCode() * 31) + this.f38730b.hashCode();
        }

        public String toString() {
            return "Value(image=" + this.f38729a + ", extras=" + this.f38730b + ')';
        }
    }

    long a();

    c b(b bVar);

    void clear();

    void d(long j10);

    void e(b bVar, c cVar);
}
