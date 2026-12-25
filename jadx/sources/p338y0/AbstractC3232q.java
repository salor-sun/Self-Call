package p338y0;

import D0.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: y0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3232q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list, int i10, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i12);
            if (AbstractC3210f.i(i10, i11, c0618d.h(), c0618d.f())) {
                if (!(i10 <= c0618d.h() && c0618d.f() <= i11)) {
                    a.a("placeholder can not overlap with paragraph.");
                }
                arrayList.add(new C3206d.C0618d(c0618d.g(), c0618d.h() - i10, c0618d.f() - i10));
            }
        }
        return arrayList;
    }
}
