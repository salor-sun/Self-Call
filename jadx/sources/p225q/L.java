package p225q;

import Na.AbstractC1193n;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p239r.d;

/* JADX INFO: loaded from: classes.dex */
public final class L extends U {
    public L(int i10) {
        super(i10, null);
    }

    public final boolean k(Object obj) {
        int i10 = this.f41686b + 1;
        Object[] objArr = this.f41685a;
        if (objArr.length < i10) {
            t(i10, objArr);
        }
        Object[] objArr2 = this.f41685a;
        int i11 = this.f41686b;
        objArr2[i11] = obj;
        this.f41686b = i11 + 1;
        return true;
    }

    public final boolean l(List list) {
        n.g(list, "elements");
        int i10 = this.f41686b;
        o(list);
        return i10 != this.f41686b;
    }

    public final boolean m(U u10) {
        n.g(u10, "elements");
        int i10 = this.f41686b;
        p(u10);
        return i10 != this.f41686b;
    }

    public final void n() {
        AbstractC1193n.v(this.f41685a, null, 0, this.f41686b);
        this.f41686b = 0;
    }

    public final void o(List list) {
        n.g(list, "elements");
        if (list.isEmpty()) {
            return;
        }
        int i10 = this.f41686b;
        int size = list.size() + i10;
        Object[] objArr = this.f41685a;
        if (objArr.length < size) {
            t(size, objArr);
        }
        Object[] objArr2 = this.f41685a;
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            objArr2[i11 + i10] = list.get(i11);
        }
        this.f41686b += list.size();
    }

    public final void p(U u10) {
        n.g(u10, "elements");
        if (u10.f()) {
            return;
        }
        int i10 = this.f41686b + u10.f41686b;
        Object[] objArr = this.f41685a;
        if (objArr.length < i10) {
            t(i10, objArr);
        }
        AbstractC1193n.l(u10.f41685a, this.f41685a, this.f41686b, 0, u10.f41686b);
        this.f41686b += u10.f41686b;
    }

    public final boolean q(Object obj) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        r(iE);
        return true;
    }

    public final Object r(int i10) {
        if (i10 < 0 || i10 >= this.f41686b) {
            j(i10);
        }
        Object[] objArr = this.f41685a;
        Object obj = objArr[i10];
        int i11 = this.f41686b;
        if (i10 != i11 - 1) {
            AbstractC1193n.l(objArr, objArr, i10, i10 + 1, i11);
        }
        int i12 = this.f41686b - 1;
        this.f41686b = i12;
        objArr[i12] = null;
        return obj;
    }

    public final void s(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f41686b) || i11 < 0 || i11 > i12) {
            d.c("Start (" + i10 + ") and end (" + i11 + ") must be in 0.." + this.f41686b);
        }
        if (i11 < i10) {
            d.a("Start (" + i10 + ") is more than end (" + i11 + ')');
        }
        if (i11 != i10) {
            int i13 = this.f41686b;
            if (i11 < i13) {
                Object[] objArr = this.f41685a;
                AbstractC1193n.l(objArr, objArr, i10, i11, i13);
            }
            int i14 = this.f41686b;
            int i15 = i14 - (i11 - i10);
            AbstractC1193n.v(this.f41685a, null, i15, i14);
            this.f41686b = i15;
        }
    }

    public final void t(int i10, Object[] objArr) {
        n.g(objArr, "oldContent");
        int length = objArr.length;
        this.f41685a = AbstractC1193n.l(objArr, new Object[Math.max(i10, (length * 3) / 2)], 0, 0, length);
    }

    public final Object u(int i10, Object obj) {
        if (i10 < 0 || i10 >= this.f41686b) {
            j(i10);
        }
        Object[] objArr = this.f41685a;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public /* synthetic */ L(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 16 : i10);
    }
}
