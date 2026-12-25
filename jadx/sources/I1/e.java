package I1;

import D1.J;
import G1.AbstractC0879a;
import G1.Y;
import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0927b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f7388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f7389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7391h;

    public e() {
        super(false);
    }

    @Override // I1.f
    public void close() {
        if (this.f7389f != null) {
            this.f7389f = null;
            q();
        }
        this.f7388e = null;
    }

    @Override // I1.f
    public Uri f() {
        n nVar = this.f7388e;
        if (nVar != null) {
            return nVar.f7408a;
        }
        return null;
    }

    @Override // I1.f
    public long g(n nVar) throws k, J {
        r(nVar);
        this.f7388e = nVar;
        Uri uriNormalizeScheme = nVar.f7408a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        AbstractC0879a.b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrT1 = Y.t1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrT1.length != 2) {
            throw J.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrT1[1];
        if (strArrT1[0].contains(";base64")) {
            try {
                this.f7389f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw J.b("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f7389f = Y.y0(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j10 = nVar.f7414g;
        byte[] bArr = this.f7389f;
        if (j10 > bArr.length) {
            this.f7389f = null;
            throw new k(2008);
        }
        int i10 = (int) j10;
        this.f7390g = i10;
        int length = bArr.length - i10;
        this.f7391h = length;
        long j11 = nVar.f7415h;
        if (j11 != -1) {
            this.f7391h = (int) Math.min(length, j11);
        }
        s(nVar);
        long j12 = nVar.f7415h;
        return j12 != -1 ? j12 : this.f7391h;
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f7391h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(Y.l(this.f7389f), this.f7390g, bArr, i10, iMin);
        this.f7390g += iMin;
        this.f7391h -= iMin;
        p(iMin);
        return iMin;
    }
}
