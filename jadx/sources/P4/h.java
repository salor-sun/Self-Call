package P4;

import Na.AbstractC1199u;
import Na.N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12815a;

    public h(int i10) {
        this.f12815a = i10;
    }

    public final int a(int i10) {
        int i11 = i10 % this.f12815a;
        Integer numValueOf = Integer.valueOf(i11);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i11 + this.f12815a;
    }

    public final int b() {
        return this.f12815a;
    }

    public final boolean c(int i10, int i11, int i12) {
        int iA = a(i12 + i10);
        if (i10 < iA) {
            return i10 <= i11 && i11 <= iA;
        }
        return (i10 <= i11 && i11 <= this.f12815a) || (i11 >= 0 && i11 <= iA);
    }

    public final List d(int i10, int i11) {
        p111hb.f fVarQ = p111hb.g.q(0, i11);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(fVarQ, 10));
        Iterator it = fVarQ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(a(((N) it).nextInt() + i10)));
        }
        return arrayList;
    }
}
