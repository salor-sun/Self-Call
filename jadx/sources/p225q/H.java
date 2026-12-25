package p225q;

import Na.AbstractC1193n;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p239r.d;

/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractC2873s {
    public H(int i10) {
        super(i10, null);
    }

    public final boolean d(long j10) {
        g(this.f41802b + 1);
        long[] jArr = this.f41801a;
        int i10 = this.f41802b;
        jArr[i10] = j10;
        this.f41802b = i10 + 1;
        return true;
    }

    public final boolean e(int i10, long[] jArr) {
        n.g(jArr, "elements");
        if (i10 < 0 || i10 > this.f41802b) {
            d.c("");
        }
        if (jArr.length == 0) {
            return false;
        }
        g(this.f41802b + jArr.length);
        long[] jArr2 = this.f41801a;
        int i11 = this.f41802b;
        if (i10 != i11) {
            AbstractC1193n.k(jArr2, jArr2, jArr.length + i10, i10, i11);
        }
        AbstractC1193n.p(jArr, jArr2, i10, 0, 0, 12, null);
        this.f41802b += jArr.length;
        return true;
    }

    public final void f() {
        this.f41802b = 0;
    }

    public final void g(int i10) {
        long[] jArr = this.f41801a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            n.f(jArrCopyOf, "copyOf(...)");
            this.f41801a = jArrCopyOf;
        }
    }

    public final long h(int i10) {
        if (i10 < 0 || i10 >= this.f41802b) {
            d.c("Index must be between 0 and size");
        }
        long[] jArr = this.f41801a;
        long j10 = jArr[i10];
        int i11 = this.f41802b;
        if (i10 != i11 - 1) {
            AbstractC1193n.k(jArr, jArr, i10, i10 + 1, i11);
        }
        this.f41802b--;
        return j10;
    }

    public final void i(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f41802b) || i11 < 0 || i11 > i12) {
            d.c("Index must be between 0 and size");
        }
        if (i11 < i10) {
            d.a("The end index must be < start index");
        }
        if (i11 != i10) {
            int i13 = this.f41802b;
            if (i11 < i13) {
                long[] jArr = this.f41801a;
                AbstractC1193n.k(jArr, jArr, i10, i11, i13);
            }
            this.f41802b -= i11 - i10;
        }
    }

    public /* synthetic */ H(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 16 : i10);
    }
}
