package p305v9;

import M3.l;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC3055c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r f44757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f44758k;

    public t(r rVar) {
        n.g(rVar, "target");
        this.f44757j = rVar;
    }

    @Override // M3.l
    public l.g a(int i10, int i11, int i12, int i13) {
        return l.g.QUALITY;
    }

    @Override // M3.l
    public float b(int i10, int i11, int i12, int i13) {
        if (this.f44758k) {
            return 1.0f;
        }
        this.f44757j.z(i10);
        this.f44757j.y(i11);
        this.f44758k = true;
        return 1.0f;
    }
}
