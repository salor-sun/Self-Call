package K;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f8060s;

    public k(Object obj, int i10) {
        super(i10, 1);
        this.f8060s = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        a();
        m(d() + 1);
        return this.f8060s;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        m(d() - 1);
        return this.f8060s;
    }
}
