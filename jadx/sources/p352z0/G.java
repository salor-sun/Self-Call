package p352z0;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;
import p111hb.g;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Layout f45785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f45786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f45787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f45788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private char[] f45789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45790f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f45793c;

        public a(int i10, int i11, boolean z10) {
            this.f45791a = i10;
            this.f45792b = i11;
            this.f45793c = z10;
        }

        public final int a() {
            return this.f45792b;
        }

        public final int b() {
            return this.f45791a;
        }

        public final boolean c() {
            return this.f45793c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f45791a == aVar.f45791a && this.f45792b == aVar.f45792b && this.f45793c == aVar.f45793c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f45791a) * 31) + Integer.hashCode(this.f45792b)) * 31) + Boolean.hashCode(this.f45793c);
        }

        public String toString() {
            return "BidiRun(start=" + this.f45791a + ", end=" + this.f45792b + ", isRtl=" + this.f45793c + ')';
        }
    }

    public G(Layout layout) {
        this.f45785a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iF0 = q.f0(this.f45785a.getText(), '\n', length, false, 4, null);
            length = iF0 < 0 ? this.f45785a.getText().length() : iF0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f45785a.getText().length());
        this.f45786b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(null);
        }
        this.f45787c = arrayList2;
        this.f45788d = new boolean[this.f45786b.size()];
        this.f45790f = this.f45786b.size();
    }

    private final float b(int i10, boolean z10) {
        int i11 = g.i(i10, this.f45785a.getLineEnd(this.f45785a.getLineForOffset(i10)));
        return z10 ? this.f45785a.getPrimaryHorizontal(i11) : this.f45785a.getSecondaryHorizontal(i11);
    }

    private final int i(int i10, int i11) {
        while (i10 > i11 && g(this.f45785a.getText().charAt(i10 - 1))) {
            i10--;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    public final Bidi a(int i10) {
        Bidi bidi;
        if (this.f45788d[i10]) {
            return (Bidi) this.f45787c.get(i10);
        }
        int iIntValue = i10 == 0 ? 0 : ((Number) this.f45786b.get(i10 - 1)).intValue();
        int iIntValue2 = ((Number) this.f45786b.get(i10)).intValue();
        int i11 = iIntValue2 - iIntValue;
        char[] cArr = this.f45789e;
        if (cArr == null || cArr.length < i11) {
            cArr = new char[i11];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.f45785a.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i11)) {
            bidi = new Bidi(cArr2, 0, null, 0, i11, h(i10) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        this.f45787c.set(i10, bidi);
        this.f45788d[i10] = true;
        if (bidi != null) {
            char[] cArr3 = this.f45789e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f45789e = cArr2;
        return bidi;
    }

    public final float c(int i10, boolean z10, boolean z11) {
        int i11 = i10;
        if (!z11) {
            return b(i10, z10);
        }
        int iA = F.a(this.f45785a, i11, z11);
        int lineStart = this.f45785a.getLineStart(iA);
        int lineEnd = this.f45785a.getLineEnd(iA);
        if (i11 != lineStart && i11 != lineEnd) {
            return b(i10, z10);
        }
        if (i11 == 0 || i11 == this.f45785a.getText().length()) {
            return b(i10, z10);
        }
        int iE = e(i11, z11);
        boolean zH = h(iE);
        int i12 = i(lineEnd, lineStart);
        int iF = f(iE);
        int i13 = lineStart - iF;
        int i14 = i12 - iF;
        Bidi bidiA = a(iE);
        Bidi bidiCreateLineBidi = bidiA != null ? bidiA.createLineBidi(i13, i14) : null;
        boolean z12 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.f45785a.isRtlCharAt(lineStart);
            if (z10 || zH == zIsRtlCharAt) {
                zH = !zH;
            }
            if (i11 == lineStart) {
                z12 = zH;
            } else if (!zH) {
                z12 = true;
            }
            Layout layout = this.f45785a;
            return z12 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i15 = 0; i15 < runCount; i15++) {
            aVarArr[i15] = new a(bidiCreateLineBidi.getRunStart(i15) + lineStart, bidiCreateLineBidi.getRunLimit(i15) + lineStart, bidiCreateLineBidi.getRunLevel(i15) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i16 = 0; i16 < runCount2; i16++) {
            bArr[i16] = (byte) bidiCreateLineBidi.getRunLevel(i16);
        }
        Bidi.reorderVisually(bArr, 0, aVarArr, 0, runCount);
        int i17 = -1;
        if (i11 == lineStart) {
            for (int i18 = 0; i18 < runCount; i18++) {
                if (aVarArr[i18].b() == i11) {
                    i17 = i18;
                    break;
                }
            }
            a aVar = aVarArr[i17];
            if (z10 || zH == aVar.c()) {
                zH = !zH;
            }
            if (i17 == 0 && zH) {
                return this.f45785a.getLineLeft(iA);
            }
            if (i17 != AbstractC1193n.X(aVarArr) || zH) {
                return zH ? this.f45785a.getPrimaryHorizontal(aVarArr[i17 - 1].b()) : this.f45785a.getPrimaryHorizontal(aVarArr[i17 + 1].b());
            }
            return this.f45785a.getLineRight(iA);
        }
        if (i11 > i12) {
            i11 = i(i11, lineStart);
        }
        for (int i19 = 0; i19 < runCount; i19++) {
            if (aVarArr[i19].a() == i11) {
                i17 = i19;
                break;
            }
        }
        a aVar2 = aVarArr[i17];
        if (!z10 && zH != aVar2.c()) {
            zH = !zH;
        }
        if (i17 == 0 && zH) {
            return this.f45785a.getLineLeft(iA);
        }
        if (i17 != AbstractC1193n.X(aVarArr) || zH) {
            return zH ? this.f45785a.getPrimaryHorizontal(aVarArr[i17 - 1].a()) : this.f45785a.getPrimaryHorizontal(aVarArr[i17 + 1].a());
        }
        return this.f45785a.getLineRight(iA);
    }

    public final int d(int i10) {
        return i(this.f45785a.getLineEnd(i10), this.f45785a.getLineStart(i10));
    }

    public final int e(int i10, boolean z10) {
        int iK = AbstractC1199u.k(this.f45786b, Integer.valueOf(i10), 0, 0, 6, null);
        int i11 = iK < 0 ? -(iK + 1) : iK + 1;
        if (z10 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) this.f45786b.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public final int f(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) this.f45786b.get(i10 - 1)).intValue();
    }

    public final boolean g(char c10) {
        if (c10 == ' ' || c10 == '\n' || c10 == 5760) {
            return true;
        }
        return (n.h(c10, 8192) >= 0 && n.h(c10, 8202) <= 0 && c10 != 8199) || c10 == 8287 || c10 == 12288;
    }

    public final boolean h(int i10) {
        return this.f45785a.getParagraphDirection(this.f45785a.getLineForOffset(f(i10))) == -1;
    }
}
