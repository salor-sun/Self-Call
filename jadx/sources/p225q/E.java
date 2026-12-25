package p225q;

import Na.AbstractC1193n;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p239r.d;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC2867l {
    public E(int i10) {
        super(i10, null);
    }

    public final boolean f(int i10) {
        i(this.f41776b + 1);
        int[] iArr = this.f41775a;
        int i11 = this.f41776b;
        iArr[i11] = i10;
        this.f41776b = i11 + 1;
        return true;
    }

    public final boolean g(int i10, int[] iArr) {
        n.g(iArr, "elements");
        if (i10 < 0 || i10 > this.f41776b) {
            d.c("");
        }
        if (iArr.length == 0) {
            return false;
        }
        i(this.f41776b + iArr.length);
        int[] iArr2 = this.f41775a;
        int i11 = this.f41776b;
        if (i10 != i11) {
            AbstractC1193n.j(iArr2, iArr2, iArr.length + i10, i10, i11);
        }
        AbstractC1193n.o(iArr, iArr2, i10, 0, 0, 12, null);
        this.f41776b += iArr.length;
        return true;
    }

    public final void h() {
        this.f41776b = 0;
    }

    public final void i(int i10) {
        int[] iArr = this.f41775a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            n.f(iArrCopyOf, "copyOf(...)");
            this.f41775a = iArrCopyOf;
        }
    }

    public final int j(int i10) {
        if (i10 < 0 || i10 >= this.f41776b) {
            d.c("Index must be between 0 and size");
        }
        int[] iArr = this.f41775a;
        int i11 = iArr[i10];
        int i12 = this.f41776b;
        if (i10 != i12 - 1) {
            AbstractC1193n.j(iArr, iArr, i10, i10 + 1, i12);
        }
        this.f41776b--;
        return i11;
    }

    public final void k(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f41776b) || i11 < 0 || i11 > i12) {
            d.c("Index must be between 0 and size");
        }
        if (i11 < i10) {
            d.a("The end index must be < start index");
        }
        if (i11 != i10) {
            int i13 = this.f41776b;
            if (i11 < i13) {
                int[] iArr = this.f41775a;
                AbstractC1193n.j(iArr, iArr, i10, i11, i13);
            }
            this.f41776b -= i11 - i10;
        }
    }

    public final int l(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f41776b) {
            d.c("Index must be between 0 and size");
        }
        int[] iArr = this.f41775a;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    public /* synthetic */ E(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 16 : i10);
    }
}
