package p225q;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.f;
import p111hb.g;
import p239r.d;

/* JADX INFO: renamed from: q.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2867l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f41775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41776b;

    public /* synthetic */ AbstractC2867l(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static /* synthetic */ String d(AbstractC2867l abstractC2867l, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return abstractC2867l.c(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final int a() {
        if (this.f41776b == 0) {
            d.d("IntList is empty.");
        }
        return this.f41775a[0];
    }

    public final int b(int i10) {
        if (i10 < 0 || i10 >= this.f41776b) {
            d.c("Index must be between 0 and size");
        }
        return this.f41775a[i10];
    }

    public final String c(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4) {
        n.g(charSequence, "separator");
        n.g(charSequence2, "prefix");
        n.g(charSequence3, "postfix");
        n.g(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        int[] iArr = this.f41775a;
        int i11 = this.f41776b;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i12 == i10) {
                sb2.append(charSequence4);
                String string = sb2.toString();
                n.f(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append(charSequence);
            }
            sb2.append(i13);
        }
        sb2.append(charSequence3);
        String string2 = sb2.toString();
        n.f(string2, "toString(...)");
        return string2;
    }

    public final int e() {
        if (this.f41776b == 0) {
            d.d("IntList is empty.");
        }
        return this.f41775a[this.f41776b - 1];
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC2867l) {
            AbstractC2867l abstractC2867l = (AbstractC2867l) obj;
            int i10 = abstractC2867l.f41776b;
            int i11 = this.f41776b;
            if (i10 == i11) {
                int[] iArr = this.f41775a;
                int[] iArr2 = abstractC2867l.f41775a;
                f fVarQ = g.q(0, i11);
                int iN = fVarQ.n();
                int iO = fVarQ.o();
                if (iN > iO) {
                    return true;
                }
                while (iArr[iN] == iArr2[iN]) {
                    if (iN == iO) {
                        return true;
                    }
                    iN++;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        int[] iArr = this.f41775a;
        int i10 = this.f41776b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Integer.hashCode(iArr[i11]) * 31;
        }
        return iHashCode;
    }

    public String toString() {
        return d(this, null, "[", "]", 0, null, 25, null);
    }

    private AbstractC2867l(int i10) {
        this.f41775a = i10 == 0 ? AbstractC2872q.a() : new int[i10];
    }
}
