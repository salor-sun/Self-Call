package E2;

import D1.C0739v;
import D1.I;
import D1.InterfaceC0730l;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import java.io.EOFException;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
final class u implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f4547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f4548b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f4554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0739v f4555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4556j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f4549c = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4551e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4552f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f4553g = Y.f6145f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H f4550d = new H();

    public u(O o10, r.a aVar) {
        this.f4547a = o10;
        this.f4548b = aVar;
    }

    private void i(int i10) {
        int length = this.f4553g.length;
        int i11 = this.f4552f;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f4551e;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f4553g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f4551e, bArr2, 0, i12);
        this.f4551e = 0;
        this.f4552f = i12;
        this.f4553g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(d dVar, long j10, int i10) {
        AbstractC0879a.i(this.f4555i);
        byte[] bArrA = this.f4549c.a(dVar.f4509a, dVar.f4511c);
        this.f4550d.Y(bArrA);
        this.f4547a.c(this.f4550d, bArrA.length);
        long j11 = dVar.f4510b;
        if (j11 == -9223372036854775807L) {
            AbstractC0879a.g(this.f4555i.f3362t == Long.MAX_VALUE);
        } else {
            long j12 = this.f4555i.f3362t;
            j10 = j12 == Long.MAX_VALUE ? j10 + j11 : j11 + j12;
        }
        this.f4547a.a(j10, i10 | 1, bArrA.length, 0, null);
    }

    @Override // p102h2.O
    public void a(final long j10, final int i10, int i11, int i12, O.a aVar) {
        if (this.f4554h == null) {
            this.f4547a.a(j10, i10, i11, i12, aVar);
            return;
        }
        AbstractC0879a.b(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f4552f - i12) - i11;
        try {
            this.f4554h.c(this.f4553g, i13, i11, r.b.b(), new InterfaceC0891m() { // from class: E2.t
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    this.f4544a.j((d) obj, j10, i10);
                }
            });
        } catch (RuntimeException e10) {
            if (!this.f4556j) {
                throw e10;
            }
            AbstractC0899v.j("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e10);
        }
        int i14 = i13 + i11;
        this.f4551e = i14;
        if (i14 == this.f4552f) {
            this.f4551e = 0;
            this.f4552f = 0;
        }
    }

    @Override // p102h2.O
    public int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11) throws EOFException {
        if (this.f4554h == null) {
            return this.f4547a.d(interfaceC0730l, i10, z10, i11);
        }
        i(i10);
        int i12 = interfaceC0730l.read(this.f4553g, this.f4552f, i10);
        if (i12 != -1) {
            this.f4552f += i12;
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p102h2.O
    public void e(C0739v c0739v) {
        AbstractC0879a.e(c0739v.f3357o);
        AbstractC0879a.a(I.k(c0739v.f3357o) == 3);
        if (!c0739v.equals(this.f4555i)) {
            this.f4555i = c0739v;
            this.f4554h = this.f4548b.b(c0739v) ? this.f4548b.c(c0739v) : null;
        }
        if (this.f4554h == null) {
            this.f4547a.e(c0739v);
        } else {
            this.f4547a.e(c0739v.b().y0("application/x-media3-cues").U(c0739v.f3357o).C0(Long.MAX_VALUE).Y(this.f4548b.d(c0739v)).P());
        }
    }

    @Override // p102h2.O
    public void g(H h10, int i10, int i11) {
        if (this.f4554h == null) {
            this.f4547a.g(h10, i10, i11);
            return;
        }
        i(i10);
        h10.q(this.f4553g, this.f4552f, i10);
        this.f4552f += i10;
    }

    public void k(boolean z10) {
        this.f4556j = z10;
    }
}
