package H3;

import Z3.k;
import Z3.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z3.h f6705a = new Z3.h(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p073f1.e f6706b = p005a4.a.d(10, new a());

    class a implements a4.a.d {
        a() {
        }

        @Override // a4.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private static final class b implements a4.a.f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final MessageDigest f6708q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p005a4.c f6709r = p005a4.c.a();

        b(MessageDigest messageDigest) {
            this.f6708q = messageDigest;
        }

        @Override // a4.a.f
        public p005a4.c f() {
            return this.f6709r;
        }
    }

    private String a(D3.f fVar) {
        b bVar = (b) k.d(this.f6706b.b());
        try {
            fVar.b(bVar.f6708q);
            return l.x(bVar.f6708q.digest());
        } finally {
            this.f6706b.a(bVar);
        }
    }

    public String b(D3.f fVar) {
        String strA;
        synchronized (this.f6705a) {
            strA = (String) this.f6705a.g(fVar);
        }
        if (strA == null) {
            strA = a(fVar);
        }
        synchronized (this.f6705a) {
            this.f6705a.k(fVar, strA);
        }
        return strA;
    }
}
