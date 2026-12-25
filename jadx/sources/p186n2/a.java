package p186n2;

import D1.C0739v;
import G1.H;
import java.util.Collections;
import p102h2.AbstractC2457a;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f39647e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39650d;

    public a(O o10) {
        super(o10);
    }

    @Override // p186n2.e
    protected boolean b(H h10) throws e.a {
        if (this.f39648b) {
            h10.c0(1);
        } else {
            int iM = h10.M();
            int i10 = (iM >> 4) & 15;
            this.f39650d = i10;
            if (i10 == 2) {
                this.f39671a.e(new C0739v.b().W("video/x-flv").y0("audio/mpeg").T(1).z0(f39647e[(iM >> 2) & 3]).P());
                this.f39649c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f39671a.e(new C0739v.b().W("video/x-flv").y0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").T(1).z0(8000).P());
                this.f39649c = true;
            } else if (i10 != 10) {
                throw new e.a("Audio format not supported: " + this.f39650d);
            }
            this.f39648b = true;
        }
        return true;
    }

    @Override // p186n2.e
    protected boolean c(H h10, long j10) {
        if (this.f39650d == 2) {
            int iA = h10.a();
            this.f39671a.c(h10, iA);
            this.f39671a.a(j10, 1, iA, 0, null);
            return true;
        }
        int iM = h10.M();
        if (iM != 0 || this.f39649c) {
            if (this.f39650d == 10 && iM != 1) {
                return false;
            }
            int iA2 = h10.a();
            this.f39671a.c(h10, iA2);
            this.f39671a.a(j10, 1, iA2, 0, null);
            return true;
        }
        int iA3 = h10.a();
        byte[] bArr = new byte[iA3];
        h10.q(bArr, 0, iA3);
        AbstractC2457a.b bVarF = AbstractC2457a.f(bArr);
        this.f39671a.e(new C0739v.b().W("video/x-flv").y0("audio/mp4a-latm").U(bVarF.f36917c).T(bVarF.f36916b).z0(bVarF.f36915a).k0(Collections.singletonList(bArr)).P());
        this.f39649c = true;
        return false;
    }
}
