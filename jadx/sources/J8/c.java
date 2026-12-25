package J8;

import Na.AbstractC1199u;
import java.util.Collections;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7908b;

    public c(int i10) {
        super(false, 1, null);
        this.f7908b = i10;
    }

    @Override // J8.a
    public void a(List list) {
        n.g(list, "drawingOperations");
        if (b()) {
            int i10 = this.f7908b;
            for (int iN = AbstractC1199u.n(list); i10 < iN; iN--) {
                Collections.swap(list, i10, iN);
                i10++;
            }
        }
    }
}
