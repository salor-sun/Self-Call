package p031c2;

import D1.X;
import java.util.List;
import p003a2.n;

/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC1960c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f27623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f27624j;

    public B(X x10, int i10, int i11) {
        this(x10, i10, i11, 0, null);
    }

    @Override // p031c2.A
    public int c() {
        return 0;
    }

    @Override // p031c2.A
    public Object i() {
        return this.f27624j;
    }

    @Override // p031c2.A
    public int q() {
        return this.f27623i;
    }

    public B(X x10, int i10, int i11, int i12, Object obj) {
        super(x10, new int[]{i10}, i11);
        this.f27623i = i12;
        this.f27624j = obj;
    }

    @Override // p031c2.A
    public void r(long j10, long j11, long j12, List list, n[] nVarArr) {
    }
}
