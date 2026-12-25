package p317w7;

/* JADX INFO: loaded from: classes2.dex */
final class f extends v {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f44961s;

    f(i iVar, int i10) {
        super(iVar.size(), i10);
        this.f44961s = iVar;
    }

    @Override // p317w7.v
    protected final Object a(int i10) {
        return this.f44961s.get(i10);
    }
}
