package D1;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: D1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0729k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0729k f3241h = new b().d(1).c(2).e(3).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0729k f3242i = new b().d(1).c(1).e(2).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3243j = G1.Y.G0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3244k = G1.Y.G0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3245l = G1.Y.G0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f3246m = G1.Y.G0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f3247n = G1.Y.G0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f3248o = G1.Y.G0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3255g;

    /* JADX INFO: renamed from: D1.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f3259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3261f;

        public C0729k a() {
            return new C0729k(this.f3256a, this.f3257b, this.f3258c, this.f3259d, this.f3260e, this.f3261f);
        }

        public b b(int i10) {
            this.f3261f = i10;
            return this;
        }

        public b c(int i10) {
            this.f3257b = i10;
            return this;
        }

        public b d(int i10) {
            this.f3256a = i10;
            return this;
        }

        public b e(int i10) {
            this.f3258c = i10;
            return this;
        }

        public b f(byte[] bArr) {
            this.f3259d = bArr;
            return this;
        }

        public b g(int i10) {
            this.f3260e = i10;
            return this;
        }

        public b() {
            this.f3256a = -1;
            this.f3257b = -1;
            this.f3258c = -1;
            this.f3260e = -1;
            this.f3261f = -1;
        }

        private b(C0729k c0729k) {
            this.f3256a = c0729k.f3249a;
            this.f3257b = c0729k.f3250b;
            this.f3258c = c0729k.f3251c;
            this.f3259d = c0729k.f3252d;
            this.f3260e = c0729k.f3253e;
            this.f3261f = c0729k.f3254f;
        }
    }

    private static String b(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    private static String c(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i10;
    }

    private static String d(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i10;
    }

    private static String e(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i10;
    }

    public static C0729k f(Bundle bundle) {
        return new C0729k(bundle.getInt(f3243j, -1), bundle.getInt(f3244k, -1), bundle.getInt(f3245l, -1), bundle.getByteArray(f3246m), bundle.getInt(f3247n, -1), bundle.getInt(f3248o, -1));
    }

    public static boolean i(C0729k c0729k) {
        if (c0729k == null) {
            return true;
        }
        int i10 = c0729k.f3249a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c0729k.f3250b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c0729k.f3251c;
        if ((i12 != -1 && i12 != 3) || c0729k.f3252d != null) {
            return false;
        }
        int i13 = c0729k.f3254f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c0729k.f3253e;
        return i14 == -1 || i14 == 8;
    }

    public static int k(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int l(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String m(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0729k.class == obj.getClass()) {
            C0729k c0729k = (C0729k) obj;
            if (this.f3249a == c0729k.f3249a && this.f3250b == c0729k.f3250b && this.f3251c == c0729k.f3251c && Arrays.equals(this.f3252d, c0729k.f3252d) && this.f3253e == c0729k.f3253e && this.f3254f == c0729k.f3254f) {
                return true;
            }
        }
        return false;
    }

    public boolean g() {
        return (this.f3253e == -1 || this.f3254f == -1) ? false : true;
    }

    public boolean h() {
        return (this.f3249a == -1 || this.f3250b == -1 || this.f3251c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f3255g == 0) {
            this.f3255g = ((((((((((527 + this.f3249a) * 31) + this.f3250b) * 31) + this.f3251c) * 31) + Arrays.hashCode(this.f3252d)) * 31) + this.f3253e) * 31) + this.f3254f;
        }
        return this.f3255g;
    }

    public boolean j() {
        return g() || h();
    }

    public Bundle n() {
        Bundle bundle = new Bundle();
        bundle.putInt(f3243j, this.f3249a);
        bundle.putInt(f3244k, this.f3250b);
        bundle.putInt(f3245l, this.f3251c);
        bundle.putByteArray(f3246m, this.f3252d);
        bundle.putInt(f3247n, this.f3253e);
        bundle.putInt(f3248o, this.f3254f);
        return bundle;
    }

    public String o() {
        String str;
        String strJ = h() ? G1.Y.J("%s/%s/%s", d(this.f3249a), c(this.f3250b), e(this.f3251c)) : "NA/NA/NA";
        if (g()) {
            str = this.f3253e + "/" + this.f3254f;
        } else {
            str = "NA/NA";
        }
        return strJ + "/" + str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(d(this.f3249a));
        sb2.append(", ");
        sb2.append(c(this.f3250b));
        sb2.append(", ");
        sb2.append(e(this.f3251c));
        sb2.append(", ");
        sb2.append(this.f3252d != null);
        sb2.append(", ");
        sb2.append(m(this.f3253e));
        sb2.append(", ");
        sb2.append(b(this.f3254f));
        sb2.append(")");
        return sb2.toString();
    }

    private C0729k(int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        this.f3249a = i10;
        this.f3250b = i11;
        this.f3251c = i12;
        this.f3252d = bArr;
        this.f3253e = i13;
        this.f3254f = i14;
    }
}
