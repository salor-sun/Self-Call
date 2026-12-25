package p225q;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.f;
import p111hb.g;
import p239r.d;

/* JADX INFO: renamed from: q.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2873s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f41801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41802b;

    public /* synthetic */ AbstractC2873s(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static /* synthetic */ String c(AbstractC2873s abstractC2873s, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        return abstractC2873s.b(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final long a(int i10) {
        if (i10 < 0 || i10 >= this.f41802b) {
            d.c("Index must be between 0 and size");
        }
        return this.f41801a[i10];
    }

    public final String b(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4) {
        n.g(charSequence, "separator");
        n.g(charSequence2, "prefix");
        n.g(charSequence3, "postfix");
        n.g(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        long[] jArr = this.f41801a;
        int i11 = this.f41802b;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = jArr[i12];
            if (i12 == i10) {
                sb2.append(charSequence4);
                String string = sb2.toString();
                n.f(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append(charSequence);
            }
            sb2.append(j10);
        }
        sb2.append(charSequence3);
        String string2 = sb2.toString();
        n.f(string2, "toString(...)");
        return string2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC2873s) {
            AbstractC2873s abstractC2873s = (AbstractC2873s) obj;
            int i10 = abstractC2873s.f41802b;
            int i11 = this.f41802b;
            if (i10 == i11) {
                long[] jArr = this.f41801a;
                long[] jArr2 = abstractC2873s.f41801a;
                f fVarQ = g.q(0, i11);
                int iN = fVarQ.n();
                int iO = fVarQ.o();
                if (iN > iO) {
                    return true;
                }
                while (jArr[iN] == jArr2[iN]) {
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
        long[] jArr = this.f41801a;
        int i10 = this.f41802b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Long.hashCode(jArr[i11]) * 31;
        }
        return iHashCode;
    }

    public String toString() {
        return c(this, null, "[", "]", 0, null, 25, null);
    }

    private AbstractC2873s(int i10) {
        this.f41801a = i10 == 0 ? AbstractC2877w.a() : new long[i10];
    }
}
