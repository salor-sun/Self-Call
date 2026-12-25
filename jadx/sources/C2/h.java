package C2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.H;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;
import p102h2.S;

/* JADX INFO: loaded from: classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f2439o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f2440p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2441n;

    h() {
    }

    private static boolean n(H h10, byte[] bArr) {
        if (h10.a() < bArr.length) {
            return false;
        }
        int iG = h10.g();
        byte[] bArr2 = new byte[bArr.length];
        h10.q(bArr2, 0, bArr.length);
        h10.b0(iG);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(H h10) {
        return n(h10, f2439o);
    }

    @Override // C2.i
    protected long f(H h10) {
        return c(p102h2.H.e(h10.f()));
    }

    @Override // C2.i
    protected boolean h(H h10, long j10, i.b bVar) {
        if (n(h10, f2439o)) {
            byte[] bArrCopyOf = Arrays.copyOf(h10.f(), h10.j());
            int iC = p102h2.H.c(bArrCopyOf);
            List listA = p102h2.H.a(bArrCopyOf);
            if (bVar.f2455a != null) {
                return true;
            }
            bVar.f2455a = new C0739v.b().W("audio/ogg").y0("audio/opus").T(iC).z0(48000).k0(listA).P();
            return true;
        }
        byte[] bArr = f2440p;
        if (!n(h10, bArr)) {
            AbstractC0879a.i(bVar.f2455a);
            return false;
        }
        AbstractC0879a.i(bVar.f2455a);
        if (this.f2441n) {
            return true;
        }
        this.f2441n = true;
        h10.c0(bArr.length);
        D1.H hD = S.d(AbstractC1937u.B(S.k(h10, false, false).f36897b));
        if (hD == null) {
            return true;
        }
        bVar.f2455a = bVar.f2455a.b().r0(hD.b(bVar.f2455a.f3354l)).P();
        return true;
    }

    @Override // C2.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f2441n = false;
        }
    }
}
