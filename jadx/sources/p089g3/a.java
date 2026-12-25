package p089g3;

import Wc.AbstractC1580o;
import Wc.Q;
import p111hb.g;
import p313w3.AbstractC3094e;
import p313w3.k;
import p313w3.l;
import p336xc.J;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    public static final class C0470a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Q f35751a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f35756f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractC1580o f35752b = l.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f35753c = 0.02d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f35754d = 10485760;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f35755e = 262144000;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private J f35757g = AbstractC3094e.a();

        public final a a() {
            long jN;
            Q q10 = this.f35751a;
            if (q10 == null) {
                throw new IllegalStateException("directory == null");
            }
            double d10 = this.f35753c;
            if (d10 > 0.0d) {
                try {
                    jN = g.n((long) (d10 * k.a(this.f35752b, q10)), this.f35754d, this.f35755e);
                } catch (Exception unused) {
                    jN = this.f35754d;
                }
            } else {
                jN = this.f35756f;
            }
            return new e(jN, q10, this.f35752b, this.f35757g);
        }

        public final C0470a b(Q q10) {
            this.f35751a = q10;
            return this;
        }
    }

    public interface b {
        void a();

        c b();

        Q c();

        Q getMetadata();
    }

    public interface c extends AutoCloseable {
        Q c();

        Q getMetadata();

        b z0();
    }

    b a(String str);

    c b(String str);

    AbstractC1580o getFileSystem();
}
