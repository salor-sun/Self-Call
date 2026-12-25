package p270t2;

import D1.G;
import D1.H;
import D1.I;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f43200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f43201h;

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f43194a = i10;
        this.f43195b = str;
        this.f43196c = str2;
        this.f43197d = i11;
        this.f43198e = i12;
        this.f43199f = i13;
        this.f43200g = i14;
        this.f43201h = bArr;
    }

    public static a d(G1.H h10) {
        int iV = h10.v();
        String strU = I.u(h10.K(h10.v(), StandardCharsets.US_ASCII));
        String strJ = h10.J(h10.v());
        int iV2 = h10.v();
        int iV3 = h10.v();
        int iV4 = h10.v();
        int iV5 = h10.v();
        int iV6 = h10.v();
        byte[] bArr = new byte[iV6];
        h10.q(bArr, 0, iV6);
        return new a(iV, strU, strJ, iV2, iV3, iV4, iV5, bArr);
    }

    @Override // D1.H.a
    public void b(G.b bVar) {
        bVar.K(this.f43201h, this.f43194a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f43194a == aVar.f43194a && this.f43195b.equals(aVar.f43195b) && this.f43196c.equals(aVar.f43196c) && this.f43197d == aVar.f43197d && this.f43198e == aVar.f43198e && this.f43199f == aVar.f43199f && this.f43200g == aVar.f43200g && Arrays.equals(this.f43201h, aVar.f43201h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f43194a) * 31) + this.f43195b.hashCode()) * 31) + this.f43196c.hashCode()) * 31) + this.f43197d) * 31) + this.f43198e) * 31) + this.f43199f) * 31) + this.f43200g) * 31) + Arrays.hashCode(this.f43201h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f43195b + ", description=" + this.f43196c;
    }
}
