package p102h2;

import D1.C0739v;
import D1.H;
import G1.G;
import G1.Y;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f37050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f37053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f37054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f37055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H f37056l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f37057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f37058b;

        public a(long[] jArr, long[] jArr2) {
            this.f37057a = jArr;
            this.f37058b = jArr2;
        }
    }

    public y(byte[] bArr, int i10) {
        G g10 = new G(bArr);
        g10.p(i10 * 8);
        this.f37045a = g10.h(16);
        this.f37046b = g10.h(16);
        this.f37047c = g10.h(24);
        this.f37048d = g10.h(24);
        int iH = g10.h(20);
        this.f37049e = iH;
        this.f37050f = j(iH);
        this.f37051g = g10.h(3) + 1;
        int iH2 = g10.h(5) + 1;
        this.f37052h = iH2;
        this.f37053i = e(iH2);
        this.f37054j = g10.j(36);
        this.f37055k = null;
        this.f37056l = null;
    }

    private static int e(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    private static int j(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public y a(List list) {
        return new y(this.f37045a, this.f37046b, this.f37047c, this.f37048d, this.f37049e, this.f37051g, this.f37052h, this.f37054j, this.f37055k, h(new H(list)));
    }

    public y b(a aVar) {
        return new y(this.f37045a, this.f37046b, this.f37047c, this.f37048d, this.f37049e, this.f37051g, this.f37052h, this.f37054j, aVar, this.f37056l);
    }

    public y c(List list) {
        return new y(this.f37045a, this.f37046b, this.f37047c, this.f37048d, this.f37049e, this.f37051g, this.f37052h, this.f37054j, this.f37055k, h(S.d(list)));
    }

    public long d() {
        long j10;
        long j11;
        int i10 = this.f37048d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f37047c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f37045a;
            j10 = ((((i11 != this.f37046b || i11 <= 0) ? 4096L : i11) * ((long) this.f37051g)) * ((long) this.f37052h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public long f() {
        long j10 = this.f37054j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f37049e);
    }

    public C0739v g(byte[] bArr, H h10) {
        bArr[4] = -128;
        int i10 = this.f37048d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new C0739v.b().y0("audio/flac").o0(i10).T(this.f37051g).z0(this.f37049e).s0(Y.m0(this.f37052h)).k0(Collections.singletonList(bArr)).r0(h(h10)).P();
    }

    public H h(H h10) {
        H h11 = this.f37056l;
        return h11 == null ? h10 : h11.b(h10);
    }

    public long i(long j10) {
        return Y.s((j10 * ((long) this.f37049e)) / 1000000, 0L, this.f37054j - 1);
    }

    private y(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, H h10) {
        this.f37045a = i10;
        this.f37046b = i11;
        this.f37047c = i12;
        this.f37048d = i13;
        this.f37049e = i14;
        this.f37050f = j(i14);
        this.f37051g = i15;
        this.f37052h = i16;
        this.f37053i = e(i16);
        this.f37054j = j10;
        this.f37055k = aVar;
        this.f37056l = h10;
    }
}
