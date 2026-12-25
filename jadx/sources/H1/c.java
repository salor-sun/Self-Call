package H1;

import D1.H;
import G1.AbstractC0879a;
import G1.Y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6534d;

    public c(String str, byte[] bArr, int i10, int i11) {
        f(str, bArr, i11);
        this.f6531a = str;
        this.f6532b = bArr;
        this.f6533c = i10;
        this.f6534d = i11;
    }

    private static String e(List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("track types = ");
        p009a8.f.f(',').b(sb2, list);
        return sb2.toString();
    }

    private static void f(String str, byte[] bArr, int i10) {
        byte b10;
        str.getClass();
        boolean z10 = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i10 == 23 && bArr.length == 4) {
                    z10 = true;
                }
                AbstractC0879a.a(z10);
                break;
            case "auxiliary.tracks.interleaved":
                if (i10 == 75 && bArr.length == 1 && ((b10 = bArr[0]) == 0 || b10 == 1)) {
                    z10 = true;
                }
                AbstractC0879a.a(z10);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i10 == 78 && bArr.length == 8) {
                    z10 = true;
                }
                AbstractC0879a.a(z10);
                break;
            case "auxiliary.tracks.map":
                AbstractC0879a.a(i10 == 0);
                break;
        }
    }

    public List d() {
        AbstractC0879a.h(this.f6531a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b10 = this.f6532b[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b10; i10++) {
            arrayList.add(Integer.valueOf(this.f6532b[i10 + 2]));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f6531a.equals(cVar.f6531a) && Arrays.equals(this.f6532b, cVar.f6532b) && this.f6533c == cVar.f6533c && this.f6534d == cVar.f6534d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f6531a.hashCode()) * 31) + Arrays.hashCode(this.f6532b)) * 31) + this.f6533c) * 31) + this.f6534d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String strE;
        int i10 = this.f6534d;
        if (i10 != 0) {
            if (i10 == 1) {
                strE = Y.K(this.f6532b);
            } else if (i10 == 23) {
                strE = String.valueOf(Float.intBitsToFloat(p066e8.f.h(this.f6532b)));
            } else if (i10 == 67) {
                strE = String.valueOf(p066e8.f.h(this.f6532b));
            } else if (i10 == 75) {
                strE = String.valueOf(b.a(this.f6532b[0]));
            } else if (i10 != 78) {
                strE = Y.x1(this.f6532b);
            } else {
                strE = String.valueOf(new G1.H(this.f6532b).T());
            }
        } else if (this.f6531a.equals("auxiliary.tracks.map")) {
            strE = e(d());
        } else {
            strE = Y.x1(this.f6532b);
        }
        return "mdta: key=" + this.f6531a + ", value=" + strE;
    }
}
