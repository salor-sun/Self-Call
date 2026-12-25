package T1;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.N;
import K1.f;
import L1.F;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.AbstractC1830h;
import androidx.media3.exoplayer.C1851s;
import androidx.media3.exoplayer.O0;
import androidx.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public class e extends AbstractC1830h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final T1.b.a f16634I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final f f16635J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final ArrayDeque f16636K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f16637L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f16638M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private a f16639N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f16640O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f16641P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f16642Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f16643R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private C0739v f16644S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private T1.b f16645T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private f f16646U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private ImageOutput f16647V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Bitmap f16648W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f16649X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private b f16650Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private b f16651Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f16652a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f16653b0;

    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f16654c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f16655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16656b;

        public a(long j10, long j11) {
            this.f16655a = j10;
            this.f16656b = j11;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f16658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f16659c;

        public b(int i10, long j10) {
            this.f16657a = i10;
            this.f16658b = j10;
        }

        public long a() {
            return this.f16658b;
        }

        public Bitmap b() {
            return this.f16659c;
        }

        public int c() {
            return this.f16657a;
        }

        public boolean d() {
            return this.f16659c != null;
        }

        public void e(Bitmap bitmap) {
            this.f16659c = bitmap;
        }
    }

    public e(T1.b.a aVar, ImageOutput imageOutput) {
        super(4);
        this.f16634I = aVar;
        this.f16647V = w0(imageOutput);
        this.f16635J = f.B();
        this.f16639N = a.f16654c;
        this.f16636K = new ArrayDeque();
        this.f16641P = -9223372036854775807L;
        this.f16640O = -9223372036854775807L;
        this.f16642Q = 0;
        this.f16643R = 1;
    }

    private boolean A0() throws C1851s {
        if (!B0()) {
            return false;
        }
        if (!this.f16653b0) {
            return true;
        }
        if (!s0((C0739v) AbstractC0879a.e(this.f16644S))) {
            throw S(new c("Provided decoder factory can't create decoder for format."), this.f16644S, 4005);
        }
        T1.b bVar = this.f16645T;
        if (bVar != null) {
            bVar.a();
        }
        this.f16645T = this.f16634I.a();
        this.f16653b0 = false;
        return true;
    }

    private void C0(long j10) {
        this.f16640O = j10;
        while (!this.f16636K.isEmpty() && j10 >= ((a) this.f16636K.peek()).f16655a) {
            this.f16639N = (a) this.f16636K.removeFirst();
        }
    }

    private void E0() {
        this.f16646U = null;
        this.f16642Q = 0;
        this.f16641P = -9223372036854775807L;
        T1.b bVar = this.f16645T;
        if (bVar != null) {
            bVar.a();
            this.f16645T = null;
        }
    }

    private void F0(ImageOutput imageOutput) {
        this.f16647V = w0(imageOutput);
    }

    private boolean G0() {
        boolean z10 = getState() == 2;
        int i10 = this.f16643R;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    private boolean s0(C0739v c0739v) {
        int iB = this.f16634I.b(c0739v);
        return iB == O0.t(4) || iB == O0.t(3);
    }

    private Bitmap t0(int i10) {
        AbstractC0879a.i(this.f16648W);
        int width = this.f16648W.getWidth() / ((C0739v) AbstractC0879a.i(this.f16644S)).f3339N;
        int height = this.f16648W.getHeight() / ((C0739v) AbstractC0879a.i(this.f16644S)).f3340O;
        int i11 = this.f16644S.f3339N;
        return Bitmap.createBitmap(this.f16648W, (i10 % i11) * width, (i10 / i11) * height, width, height);
    }

    private boolean u0(long j10, long j11) throws C1851s {
        if (this.f16648W != null && this.f16650Y == null) {
            return false;
        }
        if (this.f16643R == 0 && getState() != 2) {
            return false;
        }
        if (this.f16648W == null) {
            AbstractC0879a.i(this.f16645T);
            d dVarB = this.f16645T.b();
            if (dVarB == null) {
                return false;
            }
            if (((d) AbstractC0879a.i(dVarB)).o()) {
                if (this.f16642Q == 3) {
                    E0();
                    AbstractC0879a.i(this.f16644S);
                    A0();
                } else {
                    ((d) AbstractC0879a.i(dVarB)).x();
                    if (this.f16636K.isEmpty()) {
                        this.f16638M = true;
                    }
                }
                return false;
            }
            AbstractC0879a.j(dVarB.f16633u, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f16648W = dVarB.f16633u;
            ((d) AbstractC0879a.i(dVarB)).x();
        }
        if (!this.f16649X || this.f16648W == null || this.f16650Y == null) {
            return false;
        }
        AbstractC0879a.i(this.f16644S);
        C0739v c0739v = this.f16644S;
        int i10 = c0739v.f3339N;
        boolean z10 = ((i10 == 1 && c0739v.f3340O == 1) || i10 == -1 || c0739v.f3340O == -1) ? false : true;
        if (!this.f16650Y.d()) {
            b bVar = this.f16650Y;
            bVar.e(z10 ? t0(bVar.c()) : (Bitmap) AbstractC0879a.i(this.f16648W));
        }
        if (!D0(j10, j11, (Bitmap) AbstractC0879a.i(this.f16650Y.b()), this.f16650Y.a())) {
            return false;
        }
        C0(((b) AbstractC0879a.i(this.f16650Y)).a());
        this.f16643R = 3;
        if (!z10 || ((b) AbstractC0879a.i(this.f16650Y)).c() == (((C0739v) AbstractC0879a.i(this.f16644S)).f3340O * ((C0739v) AbstractC0879a.i(this.f16644S)).f3339N) - 1) {
            this.f16648W = null;
        }
        this.f16650Y = this.f16651Z;
        this.f16651Z = null;
        return true;
    }

    private boolean v0(long j10) {
        if (this.f16649X && this.f16650Y != null) {
            return false;
        }
        F fW = W();
        T1.b bVar = this.f16645T;
        if (bVar == null || this.f16642Q == 3 || this.f16637L) {
            return false;
        }
        if (this.f16646U == null) {
            f fVar = (f) bVar.g();
            this.f16646U = fVar;
            if (fVar == null) {
                return false;
            }
        }
        if (this.f16642Q == 2) {
            AbstractC0879a.i(this.f16646U);
            this.f16646U.w(4);
            ((T1.b) AbstractC0879a.i(this.f16645T)).e(this.f16646U);
            this.f16646U = null;
            this.f16642Q = 3;
            return false;
        }
        int iP0 = p0(fW, this.f16646U, 0);
        if (iP0 == -5) {
            this.f16644S = (C0739v) AbstractC0879a.i(fW.f8466b);
            this.f16653b0 = true;
            this.f16642Q = 2;
            return true;
        }
        if (iP0 != -4) {
            if (iP0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f16646U.z();
        ByteBuffer byteBuffer = this.f16646U.f8131t;
        boolean z10 = (byteBuffer != null && byteBuffer.remaining() > 0) || ((f) AbstractC0879a.i(this.f16646U)).o();
        if (z10) {
            ((f) AbstractC0879a.i(this.f16646U)).f8129r = this.f16644S;
            ((T1.b) AbstractC0879a.i(this.f16645T)).e((f) AbstractC0879a.i(this.f16646U));
            this.f16652a0 = 0;
        }
        z0(j10, (f) AbstractC0879a.i(this.f16646U));
        if (((f) AbstractC0879a.i(this.f16646U)).o()) {
            this.f16637L = true;
            this.f16646U = null;
            return false;
        }
        this.f16641P = Math.max(this.f16641P, ((f) AbstractC0879a.i(this.f16646U)).f8133v);
        if (z10) {
            this.f16646U = null;
        } else {
            ((f) AbstractC0879a.i(this.f16646U)).l();
        }
        return !this.f16649X;
    }

    private static ImageOutput w0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f25023a : imageOutput;
    }

    private boolean x0(b bVar) {
        return ((C0739v) AbstractC0879a.i(this.f16644S)).f3339N == -1 || this.f16644S.f3340O == -1 || bVar.c() == (((C0739v) AbstractC0879a.i(this.f16644S)).f3340O * this.f16644S.f3339N) - 1;
    }

    private void y0(int i10) {
        this.f16643R = Math.min(this.f16643R, i10);
    }

    private void z0(long j10, f fVar) {
        boolean z10 = true;
        if (fVar.o()) {
            this.f16649X = true;
            return;
        }
        b bVar = new b(this.f16652a0, fVar.f8133v);
        this.f16651Z = bVar;
        this.f16652a0++;
        if (!this.f16649X) {
            long jA = bVar.a();
            boolean z11 = jA - 30000 <= j10 && j10 <= 30000 + jA;
            b bVar2 = this.f16650Y;
            boolean z12 = bVar2 != null && bVar2.a() <= j10 && j10 < jA;
            boolean zX0 = x0((b) AbstractC0879a.i(this.f16651Z));
            if (!z11 && !z12 && !zX0) {
                z10 = false;
            }
            this.f16649X = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.f16650Y = this.f16651Z;
        this.f16651Z = null;
    }

    protected boolean B0() {
        return true;
    }

    protected boolean D0(long j10, long j11, Bitmap bitmap, long j12) {
        long j13 = j12 - j10;
        if (!G0() && j13 >= 30000) {
            return false;
        }
        this.f16647V.onImageAvailable(j12 - this.f16639N.f16656b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.O0
    public int b(C0739v c0739v) {
        return this.f16634I.b(c0739v);
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean c() {
        return this.f16638M;
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        this.f16644S = null;
        this.f16639N = a.f16654c;
        this.f16636K.clear();
        E0();
        this.f16647V.a();
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void f0(boolean z10, boolean z11) {
        this.f16643R = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean g() {
        int i10 = this.f16643R;
        if (i10 != 3) {
            return i10 == 0 && this.f16649X;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) {
        y0(1);
        this.f16638M = false;
        this.f16637L = false;
        this.f16648W = null;
        this.f16650Y = null;
        this.f16651Z = null;
        this.f16649X = false;
        this.f16646U = null;
        T1.b bVar = this.f16645T;
        if (bVar != null) {
            bVar.flush();
        }
        this.f16636K.clear();
    }

    @Override // androidx.media3.exoplayer.N0
    public void i(long j10, long j11) throws C1851s {
        if (this.f16638M) {
            return;
        }
        if (this.f16644S == null) {
            F fW = W();
            this.f16635J.l();
            int iP0 = p0(fW, this.f16635J, 2);
            if (iP0 != -5) {
                if (iP0 == -4) {
                    AbstractC0879a.g(this.f16635J.o());
                    this.f16637L = true;
                    this.f16638M = true;
                    return;
                }
                return;
            }
            this.f16644S = (C0739v) AbstractC0879a.i(fW.f8466b);
            this.f16653b0 = true;
        }
        if (this.f16645T != null || A0()) {
            try {
                N.a("drainAndFeedDecoder");
                while (u0(j10, j11)) {
                }
                while (v0(j10)) {
                }
                N.b();
            } catch (c e10) {
                throw S(e10, null, 4003);
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void i0() {
        E0();
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void k0() {
        E0();
        y0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC1830h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void n0(D1.C0739v[] r5, long r6, long r8, Z1.D.b r10) {
        /*
            r4 = this;
            super.n0(r5, r6, r8, r10)
            r5 = r4
            T1.e$a r6 = r5.f16639N
            long r6 = r6.f16656b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L37
            java.util.ArrayDeque r6 = r5.f16636K
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L2a
            long r6 = r5.f16641P
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L37
            long r2 = r5.f16640O
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L2a
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L2a
            goto L37
        L2a:
            java.util.ArrayDeque r6 = r5.f16636K
            T1.e$a r7 = new T1.e$a
            long r0 = r5.f16641P
            r7.<init>(r0, r8)
            r6.add(r7)
            return
        L37:
            T1.e$a r6 = new T1.e$a
            r6.<init>(r0, r8)
            r5.f16639N = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T1.e.n0(D1.v[], long, long, Z1.D$b):void");
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.L0.b
    public void v(int i10, Object obj) {
        if (i10 != 15) {
            super.v(i10, obj);
        } else {
            F0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }
}
