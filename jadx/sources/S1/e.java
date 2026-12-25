package S1;

import java.util.List;
import p046d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f15693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f15694b;

    public e(l lVar, List list) {
        this.f15693a = lVar;
        this.f15694b = list;
    }

    @Override // S1.l
    public o.a a(i iVar, f fVar) {
        return new W1.b(this.f15693a.a(iVar, fVar), this.f15694b);
    }

    @Override // S1.l
    public o.a b() {
        return new W1.b(this.f15693a.b(), this.f15694b);
    }
}
