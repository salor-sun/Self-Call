package F2;

import E2.j;
import G1.AbstractC0879a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class f implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f5167q;

    public f(List list) {
        this.f5167q = list;
    }

    @Override // E2.j
    public int a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // E2.j
    public List f(long j10) {
        return j10 >= 0 ? this.f5167q : Collections.EMPTY_LIST;
    }

    @Override // E2.j
    public long g(int i10) {
        AbstractC0879a.a(i10 == 0);
        return 0L;
    }

    @Override // E2.j
    public int h() {
        return 1;
    }
}
