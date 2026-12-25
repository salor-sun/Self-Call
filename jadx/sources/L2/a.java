package L2;

import E2.d;
import E2.r;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f8538a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f8543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8544g;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f8540c = 0;
            this.f8541d = -1;
            this.f8542e = "sans-serif";
            this.f8539b = false;
            this.f8543f = 0.85f;
            this.f8544g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f8540c = bArr[24];
        this.f8541d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f8542e = "Serif".equals(Y.L(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f8544g = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f8539b = z10;
        if (z10) {
            this.f8543f = Y.q(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f8543f = 0.85f;
        }
    }

    private void d(H h10, SpannableStringBuilder spannableStringBuilder) {
        AbstractC0879a.a(h10.a() >= 12);
        int iU = h10.U();
        int iU2 = h10.U();
        h10.c0(2);
        int iM = h10.M();
        h10.c0(1);
        int iV = h10.v();
        if (iU2 > spannableStringBuilder.length()) {
            AbstractC0899v.i("Tx3gParser", "Truncating styl end (" + iU2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iU2 = spannableStringBuilder.length();
        }
        int i10 = iU2;
        if (iU < i10) {
            f(spannableStringBuilder, iM, this.f8540c, iU, i10, 0);
            e(spannableStringBuilder, iV, this.f8541d, iU, i10, 0);
            return;
        }
        AbstractC0899v.i("Tx3gParser", "Ignoring styl with start (" + iU + ") >= end (" + i10 + ").");
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    private static void g(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String h(H h10) {
        AbstractC0879a.a(h10.a() >= 2);
        int iU = h10.U();
        if (iU == 0) {
            return "";
        }
        int iG = h10.g();
        Charset charsetW = h10.W();
        int iG2 = iU - (h10.g() - iG);
        if (charsetW == null) {
            charsetW = StandardCharsets.UTF_8;
        }
        return h10.K(iG2, charsetW);
    }

    @Override // E2.r
    public int b() {
        return 2;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        this.f8538a.Z(bArr, i11 + i10);
        this.f8538a.b0(i10);
        String strH = h(this.f8538a);
        if (strH.isEmpty()) {
            interfaceC0891m.accept(new d(AbstractC1937u.F(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strH);
        f(spannableStringBuilder, this.f8540c, 0, 0, spannableStringBuilder.length(), 16711680);
        e(spannableStringBuilder, this.f8541d, -1, 0, spannableStringBuilder.length(), 16711680);
        g(spannableStringBuilder, this.f8542e, 0, spannableStringBuilder.length());
        float fQ = this.f8543f;
        while (this.f8538a.a() >= 8) {
            int iG = this.f8538a.g();
            int iV = this.f8538a.v();
            int iV2 = this.f8538a.v();
            if (iV2 == 1937013100) {
                AbstractC0879a.a(this.f8538a.a() >= 2);
                int iU = this.f8538a.U();
                for (int i12 = 0; i12 < iU; i12++) {
                    d(this.f8538a, spannableStringBuilder);
                }
            } else if (iV2 == 1952608120 && this.f8539b) {
                AbstractC0879a.a(this.f8538a.a() >= 2);
                fQ = Y.q(this.f8538a.U() / this.f8544g, 0.0f, 0.95f);
            }
            this.f8538a.b0(iG + iV);
        }
        interfaceC0891m.accept(new d(AbstractC1937u.G(new F1.a.b().o(spannableStringBuilder).h(fQ, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }
}
