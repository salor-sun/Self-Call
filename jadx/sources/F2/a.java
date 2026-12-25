package F2;

import E2.j;
import E2.o;
import E2.p;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f5080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f5081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f5082l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f5085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f5086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f5089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5090t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f5091u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f5092v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5094x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f5095y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f5077z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f5070A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f5071B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int[] f5072C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f5073D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f5074E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f5075F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final boolean[] f5076G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final H f5078h = new H();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList f5083m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0066a f5084n = new C0066a(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5093w = 0;

    /* JADX INFO: renamed from: F2.a$a, reason: collision with other inner class name */
    private static final class C0066a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5096a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f5097b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f5098c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5100e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5101f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5102g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5103h;

        /* JADX INFO: renamed from: F2.a$a$a, reason: collision with other inner class name */
        private static class C0067a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f5104a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f5105b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f5106c;

            public C0067a(int i10, boolean z10, int i11) {
                this.f5104a = i10;
                this.f5105b = z10;
                this.f5106c = i11;
            }
        }

        public C0066a(int i10, int i11) {
            j(i10);
            this.f5103h = i11;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f5098c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f5096a.size()) {
                C0067a c0067a = (C0067a) this.f5096a.get(i14);
                boolean z11 = c0067a.f5105b;
                int i16 = c0067a.f5104a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.f5071B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0067a.f5106c;
                i14++;
                if (i17 != (i14 < this.f5096a.size() ? ((C0067a) this.f5096a.get(i14)).f5106c : length)) {
                    if (i10 != -1 && !z11) {
                        q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void e(char c10) {
            if (this.f5098c.length() < 32) {
                this.f5098c.append(c10);
            }
        }

        public void f() {
            int length = this.f5098c.length();
            if (length > 0) {
                this.f5098c.delete(length - 1, length);
                for (int size = this.f5096a.size() - 1; size >= 0; size--) {
                    C0067a c0067a = (C0067a) this.f5096a.get(size);
                    int i10 = c0067a.f5106c;
                    if (i10 != length) {
                        return;
                    }
                    c0067a.f5106c = i10 - 1;
                }
            }
        }

        public F1.a g(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f5097b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f5097b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f5100e + this.f5101f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f5102g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f5102g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f5099d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f5102g == 1) {
                i14 -= this.f5103h - 1;
            }
            return new F1.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i14, 1).k(f10).l(i10).a();
        }

        public boolean i() {
            return this.f5096a.isEmpty() && this.f5097b.isEmpty() && this.f5098c.length() == 0;
        }

        public void j(int i10) {
            this.f5102g = i10;
            this.f5096a.clear();
            this.f5097b.clear();
            this.f5098c.setLength(0);
            this.f5099d = 15;
            this.f5100e = 0;
            this.f5101f = 0;
        }

        public void k() {
            this.f5097b.add(h());
            this.f5098c.setLength(0);
            this.f5096a.clear();
            int iMin = Math.min(this.f5103h, this.f5099d);
            while (this.f5097b.size() >= iMin) {
                this.f5097b.remove(0);
            }
        }

        public void l(int i10) {
            this.f5102g = i10;
        }

        public void m(int i10) {
            this.f5103h = i10;
        }

        public void p(int i10, boolean z10) {
            this.f5096a.add(new C0067a(i10, z10, this.f5098c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            AbstractC0879a.a(j10 >= 16000);
            this.f5082l = j10 * 1000;
        } else {
            this.f5082l = -9223372036854775807L;
        }
        this.f5079i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f5081k = 0;
            this.f5080j = 0;
        } else if (i10 == 2) {
            this.f5081k = 1;
            this.f5080j = 0;
        } else if (i10 == 3) {
            this.f5081k = 0;
            this.f5080j = 1;
        } else if (i10 != 4) {
            AbstractC0899v.i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f5081k = 0;
            this.f5080j = 0;
        } else {
            this.f5081k = 1;
            this.f5080j = 1;
        }
        P(0);
        O();
        this.f5094x = true;
        this.f5095y = -9223372036854775807L;
    }

    private void A(byte b10) {
        if (b10 == 32) {
            P(2);
            return;
        }
        if (b10 == 41) {
            P(3);
            return;
        }
        switch (b10) {
            case 37:
                P(1);
                Q(2);
                break;
            case 38:
                P(1);
                Q(3);
                break;
            case 39:
                P(1);
                Q(4);
                break;
            default:
                int i10 = this.f5087q;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f5085o = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    O();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f5084n.i()) {
                                    this.f5084n.k();
                                    break;
                                }
                                break;
                            case 46:
                                O();
                                break;
                            case 47:
                                this.f5085o = u();
                                O();
                                break;
                        }
                    } else {
                        this.f5084n.f();
                        break;
                    }
                }
                break;
        }
    }

    private void B(byte b10, byte b11) {
        int i10 = f5077z[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f5084n.f5099d) {
            if (this.f5087q != 1 && !this.f5084n.i()) {
                C0066a c0066a = new C0066a(this.f5087q, this.f5088r);
                this.f5084n = c0066a;
                this.f5083m.add(c0066a);
            }
            this.f5084n.f5099d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f5084n.p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f5084n.f5100e = f5070A[i11];
        }
    }

    private static boolean C(byte b10) {
        return (b10 & 224) == 0;
    }

    private static boolean D(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    private static boolean E(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean F(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean G(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    private static boolean H(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean I(boolean z10, byte b10, byte b11) {
        if (!z10 || !H(b10)) {
            this.f5090t = false;
        } else {
            if (this.f5090t && this.f5091u == b10 && this.f5092v == b11) {
                this.f5090t = false;
                return true;
            }
            this.f5090t = true;
            this.f5091u = b10;
            this.f5092v = b11;
        }
        return false;
    }

    private static boolean J(byte b10) {
        return (b10 & 246) == 20;
    }

    private static boolean K(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean L(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean M(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void N(byte b10, byte b11) {
        if (M(b10)) {
            this.f5094x = false;
            return;
        }
        if (J(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f5094x = false;
                                break;
                        }
                        return;
                }
            }
            this.f5094x = true;
        }
    }

    private void O() {
        this.f5084n.j(this.f5087q);
        this.f5083m.clear();
        this.f5083m.add(this.f5084n);
    }

    private void P(int i10) {
        int i11 = this.f5087q;
        if (i11 == i10) {
            return;
        }
        this.f5087q = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f5083m.size(); i12++) {
                ((C0066a) this.f5083m.get(i12)).l(i10);
            }
            return;
        }
        O();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f5085o = Collections.EMPTY_LIST;
        }
    }

    private void Q(int i10) {
        this.f5088r = i10;
        this.f5084n.m(i10);
    }

    private boolean R() {
        return (this.f5082l == -9223372036854775807L || this.f5095y == -9223372036854775807L || m() - this.f5095y < this.f5082l) ? false : true;
    }

    private boolean S(byte b10) {
        if (C(b10)) {
            this.f5093w = t(b10);
        }
        return this.f5093w == this.f5081k;
    }

    private static char s(byte b10) {
        return (char) f5072C[(b10 & 127) - 32];
    }

    private static int t(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List u() {
        int size = this.f5083m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            F1.a aVarG = ((C0066a) this.f5083m.get(i10)).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f5019i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            F1.a aVar = (F1.a) arrayList.get(i11);
            if (aVar != null) {
                if (aVar.f5019i != iMin) {
                    aVar = (F1.a) AbstractC0879a.e(((C0066a) this.f5083m.get(i11)).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char v(byte b10) {
        return (char) f5074E[b10 & 31];
    }

    private static char w(byte b10) {
        return (char) f5075F[b10 & 31];
    }

    private static char x(byte b10, byte b11) {
        return (b10 & 1) == 0 ? v(b11) : w(b11);
    }

    private static char y(byte b10) {
        return (char) f5073D[b10 & 15];
    }

    private void z(byte b10) {
        this.f5084n.e(' ');
        this.f5084n.p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    @Override // F2.e, E2.k
    public /* bridge */ /* synthetic */ void c(long j10) {
        super.c(j10);
    }

    @Override // F2.e, K1.d
    public void flush() {
        super.flush();
        this.f5085o = null;
        this.f5086p = null;
        P(0);
        Q(4);
        O();
        this.f5089s = false;
        this.f5090t = false;
        this.f5091u = (byte) 0;
        this.f5092v = (byte) 0;
        this.f5093w = 0;
        this.f5094x = true;
        this.f5095y = -9223372036854775807L;
    }

    @Override // F2.e
    protected j h() {
        List list = this.f5085o;
        this.f5086p = list;
        return new f((List) AbstractC0879a.e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // F2.e
    protected void i(o oVar) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(oVar.f8131t);
        this.f5078h.Z(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iA = this.f5078h.a();
            int i10 = this.f5079i;
            if (iA < i10) {
                break;
            }
            int iM = i10 == 2 ? -4 : this.f5078h.M();
            int iM2 = this.f5078h.M();
            int iM3 = this.f5078h.M();
            if ((iM & 2) == 0 && (iM & 1) == this.f5080j) {
                byte b10 = (byte) (iM2 & 127);
                byte b11 = (byte) (iM3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f5089s;
                    if ((iM & 4) == 4) {
                        boolean[] zArr = f5076G;
                        if (zArr[iM2] && zArr[iM3]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f5089s = z10;
                    if (!I(z10, b10, b11)) {
                        if (this.f5089s) {
                            N(b10, b11);
                            if (this.f5094x && S(b10)) {
                                if (!C(b10)) {
                                    this.f5084n.e(s(b10));
                                    if ((b11 & 224) != 0) {
                                        this.f5084n.e(s(b11));
                                    }
                                } else if (K(b10, b11)) {
                                    this.f5084n.e(y(b11));
                                } else if (D(b10, b11)) {
                                    this.f5084n.f();
                                    this.f5084n.e(x(b10, b11));
                                } else if (E(b10, b11)) {
                                    z(b11);
                                } else if (G(b10, b11)) {
                                    B(b10, b11);
                                } else if (L(b10, b11)) {
                                    this.f5084n.f5101f = b11 - 32;
                                } else if (F(b10, b11)) {
                                    A(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            O();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.f5087q;
            if (i11 == 1 || i11 == 3) {
                this.f5085o = u();
                this.f5095y = m();
            }
        }
    }

    @Override // F2.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o g() {
        return super.g();
    }

    @Override // F2.e, K1.d
    /* JADX INFO: renamed from: k */
    public p b() {
        p pVarL;
        p pVarB = super.b();
        if (pVarB != null) {
            return pVarB;
        }
        if (!R() || (pVarL = l()) == null) {
            return null;
        }
        this.f5085o = Collections.EMPTY_LIST;
        this.f5095y = -9223372036854775807L;
        pVarL.y(m(), h(), Long.MAX_VALUE);
        return pVarL;
    }

    @Override // F2.e
    protected boolean n() {
        return this.f5085o != this.f5086p;
    }

    @Override // F2.e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void d(o oVar) {
        super.d(oVar);
    }

    @Override // F2.e, K1.d
    public void a() {
    }
}
