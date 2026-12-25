package Z1;

import G1.AbstractC0879a;
import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: Z1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1613x implements I1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I1.f f19482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f19484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f19485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19486e;

    /* JADX INFO: renamed from: Z1.x$a */
    public interface a {
        void a(G1.H h10);
    }

    public C1613x(I1.f fVar, int i10, a aVar) {
        AbstractC0879a.a(i10 > 0);
        this.f19482a = fVar;
        this.f19483b = i10;
        this.f19484c = aVar;
        this.f19485d = new byte[1];
        this.f19486e = i10;
    }

    private boolean p() {
        if (this.f19482a.read(this.f19485d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f19485d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f19482a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f19484c.a(new G1.H(bArr, i10));
        }
        return true;
    }

    @Override // I1.f
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // I1.f
    public Uri f() {
        return this.f19482a.f();
    }

    @Override // I1.f
    public long g(I1.n nVar) {
        throw new UnsupportedOperationException();
    }

    @Override // I1.f
    public Map h() {
        return this.f19482a.h();
    }

    @Override // I1.f
    public void i(I1.B b10) {
        AbstractC0879a.e(b10);
        this.f19482a.i(b10);
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f19486e == 0) {
            if (!p()) {
                return -1;
            }
            this.f19486e = this.f19483b;
        }
        int i12 = this.f19482a.read(bArr, i10, Math.min(this.f19486e, i11));
        if (i12 != -1) {
            this.f19486e -= i12;
        }
        return i12;
    }
}
