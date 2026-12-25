package S1;

import Z1.L;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface m {

    public interface a {
        m a(R1.d dVar, p046d2.k kVar, l lVar, p046d2.e eVar);
    }

    public interface b {
        void b();

        boolean f(Uri uri, d2.k.c cVar, boolean z10);
    }

    public static final class c extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Uri f15877q;

        public c(Uri uri) {
            this.f15877q = uri;
        }
    }

    public static final class d extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Uri f15878q;

        public d(Uri uri) {
            this.f15878q = uri;
        }
    }

    public interface e {
        void a(f fVar);
    }

    void a(Uri uri);

    void b(Uri uri);

    void c(b bVar);

    long d();

    i e();

    void f(Uri uri);

    void g(Uri uri, L.a aVar, e eVar);

    boolean h(Uri uri);

    void i(b bVar);

    boolean j();

    boolean k(Uri uri, long j10);

    void l();

    f m(Uri uri, boolean z10);

    void stop();
}
