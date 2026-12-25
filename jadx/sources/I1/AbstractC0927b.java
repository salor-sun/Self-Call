package I1;

import G1.AbstractC0879a;
import G1.Y;
import java.util.ArrayList;

/* JADX INFO: renamed from: I1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0927b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f7379b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f7381d;

    protected AbstractC0927b(boolean z10) {
        this.f7378a = z10;
    }

    @Override // I1.f
    public final void i(B b10) {
        AbstractC0879a.e(b10);
        if (this.f7379b.contains(b10)) {
            return;
        }
        this.f7379b.add(b10);
        this.f7380c++;
    }

    protected final void p(int i10) {
        n nVar = (n) Y.l(this.f7381d);
        for (int i11 = 0; i11 < this.f7380c; i11++) {
            ((B) this.f7379b.get(i11)).b(this, nVar, this.f7378a, i10);
        }
    }

    protected final void q() {
        n nVar = (n) Y.l(this.f7381d);
        for (int i10 = 0; i10 < this.f7380c; i10++) {
            ((B) this.f7379b.get(i10)).e(this, nVar, this.f7378a);
        }
        this.f7381d = null;
    }

    protected final void r(n nVar) {
        for (int i10 = 0; i10 < this.f7380c; i10++) {
            ((B) this.f7379b.get(i10)).h(this, nVar, this.f7378a);
        }
    }

    protected final void s(n nVar) {
        this.f7381d = nVar;
        for (int i10 = 0; i10 < this.f7380c; i10++) {
            ((B) this.f7379b.get(i10)).i(this, nVar, this.f7378a);
        }
    }
}
