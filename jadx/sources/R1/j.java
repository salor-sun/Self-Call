package R1;

import G1.M;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f14066a = new SparseArray();

    public M a(int i10) {
        M m10 = (M) this.f14066a.get(i10);
        if (m10 != null) {
            return m10;
        }
        M m11 = new M(9223372036854775806L);
        this.f14066a.put(i10, m11);
        return m11;
    }

    public void b() {
        this.f14066a.clear();
    }
}
