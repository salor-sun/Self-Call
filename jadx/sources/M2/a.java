package M2;

import E2.d;
import E2.r;
import G1.AbstractC0899v;
import G1.G;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f9523a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f9524b = new H();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f9526d;

    private static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int[] f9530d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9531e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9532f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Rect f9533g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f9527a = new int[4];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f9534h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9535i = -1;

        /* JADX INFO: renamed from: M2.a$b$a, reason: collision with other inner class name */
        private static final class C0148a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9536a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f9537b;

            private C0148a() {
            }
        }

        private static int b(int[] iArr, int i10) {
            return (i10 < 0 || i10 >= iArr.length) ? iArr[0] : iArr[i10];
        }

        private static int c(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException unused) {
                return 0;
            }
        }

        private void d(int[] iArr, H h10, int i10) {
            while (h10.g() < i10 && h10.a() > 0) {
                switch (h10.M()) {
                    case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    case 1:
                    case 2:
                        break;
                    case 3:
                        if (!g(iArr, h10)) {
                            return;
                        }
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        if (!e(h10)) {
                            return;
                        }
                        break;
                    case 5:
                        if (!f(h10)) {
                            return;
                        }
                        break;
                    case 6:
                        if (!h(h10)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
        }

        private boolean e(H h10) {
            if (h10.a() < 2 || !this.f9529c) {
                return false;
            }
            int iM = h10.M();
            int iM2 = h10.M();
            int[] iArr = this.f9527a;
            iArr[3] = n(iArr[3], iM >> 4);
            int[] iArr2 = this.f9527a;
            iArr2[2] = n(iArr2[2], iM & 15);
            int[] iArr3 = this.f9527a;
            iArr3[1] = n(iArr3[1], iM2 >> 4);
            int[] iArr4 = this.f9527a;
            iArr4[0] = n(iArr4[0], iM2 & 15);
            return true;
        }

        private boolean f(H h10) {
            if (h10.a() < 6) {
                return false;
            }
            int iM = h10.M();
            int iM2 = h10.M();
            int i10 = (iM << 4) | (iM2 >> 4);
            int iM3 = ((iM2 & 15) << 8) | h10.M();
            int iM4 = h10.M();
            int iM5 = h10.M();
            this.f9533g = new Rect(i10, (iM4 << 4) | (iM5 >> 4), iM3 + 1, (h10.M() | ((iM5 & 15) << 8)) + 1);
            return true;
        }

        private boolean g(int[] iArr, H h10) {
            if (h10.a() < 2) {
                return false;
            }
            int iM = h10.M();
            int iM2 = h10.M();
            this.f9527a[3] = b(iArr, iM >> 4);
            this.f9527a[2] = b(iArr, iM & 15);
            this.f9527a[1] = b(iArr, iM2 >> 4);
            this.f9527a[0] = b(iArr, iM2 & 15);
            this.f9529c = true;
            return true;
        }

        private boolean h(H h10) {
            if (h10.a() < 4) {
                return false;
            }
            this.f9534h = h10.U();
            this.f9535i = h10.U();
            return true;
        }

        private void j(G g10, boolean z10, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i10 = !z10 ? 1 : 0;
            int i11 = i10 * iWidth;
            C0148a c0148a = new C0148a();
            while (true) {
                int i12 = 0;
                do {
                    k(g10, iWidth, c0148a);
                    int iMin = Math.min(c0148a.f9537b, iWidth - i12);
                    if (iMin > 0) {
                        int i13 = i11 + iMin;
                        Arrays.fill(iArr, i11, i13, this.f9527a[c0148a.f9536a]);
                        i12 += iMin;
                        i11 = i13;
                    }
                } while (i12 < iWidth);
                i10 += 2;
                if (i10 >= iHeight) {
                    return;
                }
                i11 = i10 * iWidth;
                g10.c();
            }
        }

        private static void k(G g10, int i10, C0148a c0148a) {
            int iH = 0;
            for (int i11 = 1; iH < i11 && i11 <= 64; i11 <<= 2) {
                if (g10.b() < 4) {
                    c0148a.f9536a = -1;
                    c0148a.f9537b = 0;
                    return;
                }
                iH = (iH << 4) | g10.h(4);
            }
            c0148a.f9536a = iH & 3;
            if (iH >= 4) {
                i10 = iH >> 2;
            }
            c0148a.f9537b = i10;
        }

        private static int n(int i10, int i11) {
            return (i10 & 16777215) | ((i11 * 17) << 24);
        }

        public F1.a a(H h10) {
            Rect rect;
            if (this.f9530d == null || !this.f9528b || !this.f9529c || (rect = this.f9533g) == null || this.f9534h == -1 || this.f9535i == -1 || rect.width() < 2 || this.f9533g.height() < 2) {
                return null;
            }
            Rect rect2 = this.f9533g;
            int[] iArr = new int[rect2.width() * rect2.height()];
            G g10 = new G();
            h10.b0(this.f9534h);
            g10.m(h10);
            j(g10, true, rect2, iArr);
            h10.b0(this.f9535i);
            g10.m(h10);
            j(g10, false, rect2, iArr);
            return new F1.a.b().f(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).k(rect2.left / this.f9531e).l(0).h(rect2.top / this.f9532f, 0).i(0).n(rect2.width() / this.f9531e).g(rect2.height() / this.f9532f).a();
        }

        public void i(String str) {
            for (String str2 : Y.t1(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrT1 = Y.t1(str2.substring(9), ",");
                    this.f9530d = new int[strArrT1.length];
                    for (int i10 = 0; i10 < strArrT1.length; i10++) {
                        this.f9530d[i10] = c(strArrT1[i10].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrT2 = Y.t1(str2.substring(6).trim(), "x");
                    if (strArrT2.length == 2) {
                        try {
                            this.f9531e = Integer.parseInt(strArrT2[0]);
                            this.f9532f = Integer.parseInt(strArrT2[1]);
                            this.f9528b = true;
                        } catch (RuntimeException e10) {
                            AbstractC0899v.j("VobsubParser", "Parsing IDX failed", e10);
                        }
                    }
                }
            }
        }

        public void l(H h10) {
            int[] iArr = this.f9530d;
            if (iArr == null || !this.f9528b) {
                return;
            }
            h10.c0(h10.U() - 2);
            d(iArr, h10, h10.U());
        }

        public void m() {
            this.f9529c = false;
            this.f9533g = null;
            this.f9534h = -1;
            this.f9535i = -1;
        }
    }

    public a(List list) {
        b bVar = new b();
        this.f9525c = bVar;
        bVar.i(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    private F1.a d() {
        if (this.f9526d == null) {
            this.f9526d = new Inflater();
        }
        if (Y.R0(this.f9523a, this.f9524b, this.f9526d)) {
            this.f9523a.Z(this.f9524b.f(), this.f9524b.j());
        }
        this.f9525c.m();
        int iA = this.f9523a.a();
        if (iA < 2 || this.f9523a.U() != iA) {
            return null;
        }
        this.f9525c.l(this.f9523a);
        return this.f9525c.a(this.f9523a);
    }

    @Override // E2.r
    public int b() {
        return 2;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        this.f9523a.Z(bArr, i11 + i10);
        this.f9523a.b0(i10);
        F1.a aVarD = d();
        interfaceC0891m.accept(new d(aVarD != null ? AbstractC1937u.G(aVarD) : AbstractC1937u.F(), -9223372036854775807L, 5000000L));
    }
}
