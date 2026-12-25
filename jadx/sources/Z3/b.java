package Z3;

import p225q.C2856a;
import p225q.f0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends C2856a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f19511w;

    @Override // p225q.f0, java.util.Map
    public void clear() {
        this.f19511w = 0;
        super.clear();
    }

    @Override // p225q.f0
    public void h(f0 f0Var) {
        this.f19511w = 0;
        super.h(f0Var);
    }

    @Override // p225q.f0, java.util.Map
    public int hashCode() {
        if (this.f19511w == 0) {
            this.f19511w = super.hashCode();
        }
        return this.f19511w;
    }

    @Override // p225q.f0
    public Object i(int i10) {
        this.f19511w = 0;
        return super.i(i10);
    }

    @Override // p225q.f0
    public Object k(int i10, Object obj) {
        this.f19511w = 0;
        return super.k(i10, obj);
    }

    @Override // p225q.f0, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f19511w = 0;
        return super.put(obj, obj2);
    }
}
