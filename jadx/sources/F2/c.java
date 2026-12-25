package F2;

import E2.j;
import E2.o;
import E2.p;
import G1.AbstractC0879a;
import G1.AbstractC0888j;
import G1.AbstractC0899v;
import G1.G;
import G1.H;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final H f5107h = new H();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final G f5108i = new G();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5109j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f5110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f5111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b[] f5112m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f5113n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f5114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f5115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C0068c f5116q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5117r;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator f5118c = new Comparator() { // from class: F2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((c.a) obj2).f5120b, ((c.a) obj).f5120b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F1.a f5119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5120b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            F1.a.b bVarN = new F1.a.b().o(charSequence).p(alignment).h(f10, i10).i(i11).k(f11).l(i12).n(f12);
            if (z10) {
                bVarN.s(i13);
            }
            this.f5119a = bVarN.a();
            this.f5120b = i14;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final int[] f5121A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final boolean[] f5122B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final int[] f5123C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final int[] f5124D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final int[] f5125E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final int[] f5126F;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f5127v = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f5128w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f5129x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int[] f5130y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f5131z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5132a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f5133b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5136e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5137f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5138g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5139h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f5140i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f5141j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f5142k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f5143l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f5144m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f5145n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f5146o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5147p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f5148q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f5149r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f5150s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f5151t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f5152u;

        static {
            int iH = h(0, 0, 0, 0);
            f5128w = iH;
            int iH2 = h(0, 0, 0, 3);
            f5129x = iH2;
            f5130y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f5131z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f5121A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f5122B = new boolean[]{false, false, false, true, true, true, false};
            f5123C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            f5124D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f5125E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f5126F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i10, int i11, int i12) {
            return h(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int h(int i10, int i11, int i12, int i13) {
            int i14;
            AbstractC0879a.c(i10, 0, 4);
            AbstractC0879a.c(i11, 0, 4);
            AbstractC0879a.c(i12, 0, 4);
            AbstractC0879a.c(i13, 0, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public void a(char c10) {
            if (c10 != '\n') {
                this.f5133b.append(c10);
                return;
            }
            this.f5132a.add(d());
            this.f5133b.clear();
            if (this.f5146o != -1) {
                this.f5146o = 0;
            }
            if (this.f5147p != -1) {
                this.f5147p = 0;
            }
            if (this.f5148q != -1) {
                this.f5148q = 0;
            }
            if (this.f5150s != -1) {
                this.f5150s = 0;
            }
            while (true) {
                if (this.f5132a.size() < this.f5141j && this.f5132a.size() < 15) {
                    this.f5152u = this.f5132a.size();
                    return;
                }
                this.f5132a.remove(0);
            }
        }

        public void b() {
            int length = this.f5133b.length();
            if (length > 0) {
                this.f5133b.delete(length - 1, length);
            }
        }

        public a c() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.f5132a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f5132a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i11 = this.f5142k;
            int i12 = 2;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f5142k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.f5137f) {
                f10 = this.f5139h / 99.0f;
                f11 = this.f5138g / 99.0f;
            } else {
                f10 = this.f5139h / 209.0f;
                f11 = this.f5138g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i13 = this.f5140i;
            int i14 = i13 / 3 == 0 ? 0 : i13 / 3 == 1 ? 1 : 2;
            if (i13 % 3 == 0) {
                i12 = 0;
            } else if (i13 % 3 == 1) {
                i12 = 1;
            }
            return new a(spannableStringBuilder, alignment, f13, 0, i14, f12, i12, -3.4028235E38f, this.f5145n != f5128w, this.f5145n, this.f5136e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f5133b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f5146o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f5146o, length, 33);
                }
                if (this.f5147p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f5147p, length, 33);
                }
                if (this.f5148q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f5149r), this.f5148q, length, 33);
                }
                if (this.f5150s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f5151t), this.f5150s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f5132a.clear();
            this.f5133b.clear();
            this.f5146o = -1;
            this.f5147p = -1;
            this.f5148q = -1;
            this.f5150s = -1;
            this.f5152u = 0;
        }

        public void f(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f5134c = true;
            this.f5135d = z10;
            this.f5136e = i10;
            this.f5137f = z11;
            this.f5138g = i11;
            this.f5139h = i12;
            this.f5140i = i14;
            int i17 = i13 + 1;
            if (this.f5141j != i17) {
                this.f5141j = i17;
                while (true) {
                    if (this.f5132a.size() < this.f5141j && this.f5132a.size() < 15) {
                        break;
                    } else {
                        this.f5132a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f5143l != i15) {
                this.f5143l = i15;
                int i18 = i15 - 1;
                q(f5123C[i18], f5129x, f5122B[i18], 0, f5131z[i18], f5121A[i18], f5130y[i18]);
            }
            if (i16 == 0 || this.f5144m == i16) {
                return;
            }
            this.f5144m = i16;
            int i19 = i16 - 1;
            m(0, 1, 1, false, false, f5125E[i19], f5124D[i19]);
            n(f5127v, f5126F[i19], f5128w);
        }

        public boolean i() {
            return this.f5134c;
        }

        public boolean j() {
            if (i()) {
                return this.f5132a.isEmpty() && this.f5133b.length() == 0;
            }
            return true;
        }

        public boolean k() {
            return this.f5135d;
        }

        public void l() {
            e();
            this.f5134c = false;
            this.f5135d = false;
            this.f5136e = 4;
            this.f5137f = false;
            this.f5138g = 0;
            this.f5139h = 0;
            this.f5140i = 0;
            this.f5141j = 15;
            this.f5142k = 0;
            this.f5143l = 0;
            this.f5144m = 0;
            int i10 = f5128w;
            this.f5145n = i10;
            this.f5149r = f5127v;
            this.f5151t = i10;
        }

        public void m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f5146o != -1) {
                if (!z10) {
                    this.f5133b.setSpan(new StyleSpan(2), this.f5146o, this.f5133b.length(), 33);
                    this.f5146o = -1;
                }
            } else if (z10) {
                this.f5146o = this.f5133b.length();
            }
            if (this.f5147p == -1) {
                if (z11) {
                    this.f5147p = this.f5133b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f5133b.setSpan(new UnderlineSpan(), this.f5147p, this.f5133b.length(), 33);
                this.f5147p = -1;
            }
        }

        public void n(int i10, int i11, int i12) {
            if (this.f5148q != -1 && this.f5149r != i10) {
                this.f5133b.setSpan(new ForegroundColorSpan(this.f5149r), this.f5148q, this.f5133b.length(), 33);
            }
            if (i10 != f5127v) {
                this.f5148q = this.f5133b.length();
                this.f5149r = i10;
            }
            if (this.f5150s != -1 && this.f5151t != i11) {
                this.f5133b.setSpan(new BackgroundColorSpan(this.f5151t), this.f5150s, this.f5133b.length(), 33);
            }
            if (i11 != f5128w) {
                this.f5150s = this.f5133b.length();
                this.f5151t = i11;
            }
        }

        public void o(int i10, int i11) {
            if (this.f5152u != i10) {
                a('\n');
            }
            this.f5152u = i10;
        }

        public void p(boolean z10) {
            this.f5135d = z10;
        }

        public void q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f5145n = i10;
            this.f5142k = i15;
        }
    }

    /* JADX INFO: renamed from: F2.c$c, reason: collision with other inner class name */
    private static final class C0068c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f5155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5156d = 0;

        public C0068c(int i10, int i11) {
            this.f5153a = i10;
            this.f5154b = i11;
            this.f5155c = new byte[(i11 * 2) - 1];
        }
    }

    public c(int i10, List list) {
        this.f5111l = i10 == -1 ? 1 : i10;
        this.f5110k = list != null && AbstractC0888j.C(list);
        this.f5112m = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f5112m[i11] = new b();
        }
        this.f5113n = this.f5112m[0];
    }

    private void A(int i10) {
        if (i10 == 32) {
            this.f5113n.a(' ');
            return;
        }
        if (i10 == 33) {
            this.f5113n.a((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f5113n.a((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f5113n.a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f5113n.a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f5113n.a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f5113n.a((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f5113n.a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f5113n.a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f5113n.a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f5113n.a((char) 9608);
                break;
            case 49:
                this.f5113n.a((char) 8216);
                break;
            case 50:
                this.f5113n.a((char) 8217);
                break;
            case 51:
                this.f5113n.a((char) 8220);
                break;
            case 52:
                this.f5113n.a((char) 8221);
                break;
            case 53:
                this.f5113n.a((char) 8226);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f5113n.a((char) 8539);
                        break;
                    case 119:
                        this.f5113n.a((char) 8540);
                        break;
                    case 120:
                        this.f5113n.a((char) 8541);
                        break;
                    case 121:
                        this.f5113n.a((char) 8542);
                        break;
                    case 122:
                        this.f5113n.a((char) 9474);
                        break;
                    case 123:
                        this.f5113n.a((char) 9488);
                        break;
                    case 124:
                        this.f5113n.a((char) 9492);
                        break;
                    case 125:
                        this.f5113n.a((char) 9472);
                        break;
                    case 126:
                        this.f5113n.a((char) 9496);
                        break;
                    case 127:
                        this.f5113n.a((char) 9484);
                        break;
                    default:
                        AbstractC0899v.i("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
                }
                break;
        }
    }

    private void B(int i10) {
        if (i10 == 160) {
            this.f5113n.a((char) 13252);
            return;
        }
        AbstractC0899v.i("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f5113n.a('_');
    }

    private void C() {
        this.f5113n.m(this.f5108i.h(4), this.f5108i.h(2), this.f5108i.h(2), this.f5108i.g(), this.f5108i.g(), this.f5108i.h(3), this.f5108i.h(3));
    }

    private void D() {
        int iH = b.h(this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2));
        int iH2 = b.h(this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2));
        this.f5108i.r(2);
        this.f5113n.n(iH, iH2, b.g(this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2)));
    }

    private void E() {
        this.f5108i.r(4);
        int iH = this.f5108i.h(4);
        this.f5108i.r(2);
        this.f5113n.o(iH, this.f5108i.h(6));
    }

    private void F() {
        int iH = b.h(this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2));
        int iH2 = this.f5108i.h(2);
        int iG = b.g(this.f5108i.h(2), this.f5108i.h(2), this.f5108i.h(2));
        if (this.f5108i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f5108i.g();
        int iH3 = this.f5108i.h(2);
        int iH4 = this.f5108i.h(2);
        int iH5 = this.f5108i.h(2);
        this.f5108i.r(8);
        this.f5113n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    private void G() {
        C0068c c0068c = this.f5116q;
        if (c0068c.f5156d != (c0068c.f5154b * 2) - 1) {
            AbstractC0899v.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f5116q.f5154b * 2) - 1) + ", but current index is " + this.f5116q.f5156d + " (sequence number " + this.f5116q.f5153a + ");");
        }
        G g10 = this.f5108i;
        C0068c c0068c2 = this.f5116q;
        g10.o(c0068c2.f5155c, c0068c2.f5156d);
        boolean z10 = false;
        while (this.f5108i.b() > 0) {
            int iH = this.f5108i.h(3);
            int iH2 = this.f5108i.h(5);
            if (iH == 7) {
                this.f5108i.r(2);
                iH = this.f5108i.h(6);
                if (iH < 7) {
                    AbstractC0899v.i("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH == 0) {
                    break;
                }
                AbstractC0899v.i("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                break;
            }
            if (iH != this.f5111l) {
                this.f5108i.s(iH2);
            } else {
                int iE = this.f5108i.e() + (iH2 * 8);
                while (this.f5108i.e() < iE) {
                    int iH3 = this.f5108i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.f5108i.h(8);
                        if (iH4 <= 31) {
                            v(iH4);
                        } else {
                            if (iH4 <= 127) {
                                A(iH4);
                            } else if (iH4 <= 159) {
                                w(iH4);
                            } else if (iH4 <= 255) {
                                B(iH4);
                            } else {
                                AbstractC0899v.i("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z10 = true;
                        }
                    } else if (iH3 <= 31) {
                        t(iH3);
                    } else {
                        if (iH3 <= 127) {
                            y(iH3);
                        } else if (iH3 <= 159) {
                            u(iH3);
                        } else if (iH3 <= 255) {
                            z(iH3);
                        } else {
                            AbstractC0899v.i("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f5114o = s();
        }
    }

    private void H() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f5112m[i10].l();
        }
    }

    private void r() {
        if (this.f5116q == null) {
            return;
        }
        G();
        this.f5116q = null;
    }

    private List s() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f5112m[i10].j() && this.f5112m[i10].k() && (aVarC = this.f5112m[i10].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f5118c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f5119a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void t(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f5114o = s();
                return;
            }
            if (i10 == 8) {
                this.f5113n.b();
                return;
            }
            switch (i10) {
                case 12:
                    H();
                    break;
                case 13:
                    this.f5113n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        AbstractC0899v.i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f5108i.r(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        AbstractC0899v.i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f5108i.r(16);
                    } else {
                        AbstractC0899v.i("Cea708Decoder", "Invalid C0 command: " + i10);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void u(int i10) {
        int i11 = 1;
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 - 128;
                if (this.f5117r != i12) {
                    this.f5117r = i12;
                    this.f5113n = this.f5112m[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f5108i.g()) {
                        this.f5112m[8 - i11].e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f5108i.g()) {
                        this.f5112m[8 - i13].p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f5108i.g()) {
                        this.f5112m[8 - i11].p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f5108i.g()) {
                        b bVar = this.f5112m[8 - i14];
                        bVar.p(!bVar.k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f5108i.g()) {
                        this.f5112m[8 - i11].l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f5108i.r(8);
                break;
            case 142:
                break;
            case 143:
                H();
                break;
            case 144:
                if (this.f5113n.i()) {
                    C();
                } else {
                    this.f5108i.r(16);
                }
                break;
            case 145:
                if (this.f5113n.i()) {
                    D();
                } else {
                    this.f5108i.r(24);
                }
                break;
            case 146:
                if (this.f5113n.i()) {
                    E();
                } else {
                    this.f5108i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                AbstractC0899v.i("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f5113n.i()) {
                    F();
                } else {
                    this.f5108i.r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i15 = i10 - 152;
                x(i15);
                if (this.f5117r != i15) {
                    this.f5117r = i15;
                    this.f5113n = this.f5112m[i15];
                }
                break;
        }
    }

    private void v(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f5108i.r(8);
        } else if (i10 <= 23) {
            this.f5108i.r(16);
        } else if (i10 <= 31) {
            this.f5108i.r(24);
        }
    }

    private void w(int i10) {
        if (i10 <= 135) {
            this.f5108i.r(32);
            return;
        }
        if (i10 <= 143) {
            this.f5108i.r(40);
        } else if (i10 <= 159) {
            this.f5108i.r(2);
            this.f5108i.r(this.f5108i.h(6) * 8);
        }
    }

    private void x(int i10) {
        b bVar = this.f5112m[i10];
        this.f5108i.r(2);
        boolean zG = this.f5108i.g();
        this.f5108i.r(2);
        int iH = this.f5108i.h(3);
        boolean zG2 = this.f5108i.g();
        int iH2 = this.f5108i.h(7);
        int iH3 = this.f5108i.h(8);
        int iH4 = this.f5108i.h(4);
        int iH5 = this.f5108i.h(4);
        this.f5108i.r(2);
        this.f5108i.r(6);
        this.f5108i.r(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.f5108i.h(3), this.f5108i.h(3));
    }

    private void y(int i10) {
        if (i10 == 127) {
            this.f5113n.a((char) 9835);
        } else {
            this.f5113n.a((char) (i10 & 255));
        }
    }

    private void z(int i10) {
        this.f5113n.a((char) (i10 & 255));
    }

    @Override // F2.e, K1.d
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // F2.e, E2.k
    public /* bridge */ /* synthetic */ void c(long j10) {
        super.c(j10);
    }

    @Override // F2.e, K1.d
    public void flush() {
        super.flush();
        this.f5114o = null;
        this.f5115p = null;
        this.f5117r = 0;
        this.f5113n = this.f5112m[0];
        H();
        this.f5116q = null;
    }

    @Override // F2.e
    protected j h() {
        List list = this.f5114o;
        this.f5115p = list;
        return new f((List) AbstractC0879a.e(list));
    }

    @Override // F2.e
    protected void i(o oVar) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(oVar.f8131t);
        this.f5107h.Z(byteBuffer.array(), byteBuffer.limit());
        while (this.f5107h.a() >= 3) {
            int iM = this.f5107h.M();
            int i10 = iM & 3;
            boolean z10 = (iM & 4) == 4;
            byte bM = (byte) this.f5107h.M();
            byte bM2 = (byte) this.f5107h.M();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        r();
                        int i11 = (bM & 192) >> 6;
                        int i12 = this.f5109j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            H();
                            AbstractC0899v.i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f5109j + " current=" + i11);
                        }
                        this.f5109j = i11;
                        int i13 = bM & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        C0068c c0068c = new C0068c(i11, i13);
                        this.f5116q = c0068c;
                        byte[] bArr = c0068c.f5155c;
                        int i14 = c0068c.f5156d;
                        c0068c.f5156d = i14 + 1;
                        bArr[i14] = bM2;
                    } else {
                        AbstractC0879a.a(i10 == 2);
                        C0068c c0068c2 = this.f5116q;
                        if (c0068c2 == null) {
                            AbstractC0899v.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0068c2.f5155c;
                            int i15 = c0068c2.f5156d;
                            int i16 = i15 + 1;
                            c0068c2.f5156d = i16;
                            bArr2[i15] = bM;
                            c0068c2.f5156d = i15 + 2;
                            bArr2[i16] = bM2;
                        }
                    }
                    C0068c c0068c3 = this.f5116q;
                    if (c0068c3.f5156d == (c0068c3.f5154b * 2) - 1) {
                        r();
                    }
                }
            }
        }
    }

    @Override // F2.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o g() {
        return super.g();
    }

    @Override // F2.e
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ p b() {
        return super.b();
    }

    @Override // F2.e
    protected boolean n() {
        return this.f5114o != this.f5115p;
    }

    @Override // F2.e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void d(o oVar) {
        super.d(oVar);
    }
}
