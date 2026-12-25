package Z1;

import D1.C0739v;
import android.net.Uri;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Z1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1610u implements C {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f19469q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n0 f19470r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final byte[] f19471s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AtomicBoolean f19472t = new AtomicBoolean();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicReference f19473u = new AtomicReference();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ArrayList f19474v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.google.common.util.concurrent.o f19475w;

    /* JADX INFO: renamed from: Z1.u$a */
    private final class a implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f19476q = 0;

        public a() {
        }

        public void a() {
            if (this.f19476q == 2) {
                this.f19476q = 1;
            }
        }

        @Override // Z1.c0
        public void b() throws IOException {
            Throwable th = (Throwable) C1610u.this.f19473u.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // Z1.c0
        public boolean g() {
            return C1610u.this.f19472t.get();
        }

        @Override // Z1.c0
        public int r(long j10) {
            return 0;
        }

        @Override // Z1.c0
        public int s(L1.F f10, K1.f fVar, int i10) {
            int i11 = this.f19476q;
            if (i11 == 2) {
                fVar.j(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                f10.f8466b = C1610u.this.f19470r.b(0).c(0);
                this.f19476q = 1;
                return -5;
            }
            if (!C1610u.this.f19472t.get()) {
                return -3;
            }
            int length = C1610u.this.f19471s.length;
            fVar.j(1);
            fVar.f8133v = 0L;
            if ((i10 & 4) == 0) {
                fVar.y(length);
                fVar.f8131t.put(C1610u.this.f19471s, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f19476q = 2;
            }
            return -4;
        }
    }

    public C1610u(Uri uri, String str, InterfaceC1609t interfaceC1609t) {
        this.f19469q = uri;
        this.f19470r = new n0(new D1.X(new C0739v.b().y0(str).P()));
        this.f19471s = uri.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        return !this.f19472t.get();
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return this.f19472t.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return !this.f19472t.get();
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return this.f19472t.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < aArr.length; i10++) {
            c0 c0Var = c0VarArr[i10];
            if (c0Var != null && (aArr[i10] == null || !zArr[i10])) {
                this.f19474v.remove(c0Var);
                c0VarArr[i10] = null;
            }
            if (c0VarArr[i10] == null && aArr[i10] != null) {
                a aVar = new a();
                this.f19474v.add(aVar);
                c0VarArr[i10] = aVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // Z1.C
    public long k(long j10) {
        for (int i10 = 0; i10 < this.f19474v.size(); i10++) {
            ((a) this.f19474v.get(i10)).a();
        }
        return j10;
    }

    @Override // Z1.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        aVar.n(this);
        new InterfaceC1609t.a(this.f19469q);
        throw null;
    }

    public void o() {
        com.google.common.util.concurrent.o oVar = this.f19475w;
        if (oVar != null) {
            oVar.cancel(false);
        }
    }

    @Override // Z1.C
    public n0 u() {
        return this.f19470r;
    }

    @Override // Z1.C
    public void q() {
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        return j10;
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
    }
}
