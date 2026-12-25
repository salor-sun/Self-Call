package Y7;

/* JADX INFO: loaded from: classes2.dex */
final class n extends j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ t f18996r;

    n(t tVar) {
        this.f18996r = tVar;
    }

    @Override // Y7.j
    public final void a() {
        t tVar = this.f18996r;
        if (tVar.f19014m != null) {
            tVar.f19003b.d("Unbind from service.", new Object[0]);
            t tVar2 = this.f18996r;
            tVar2.f19002a.unbindService(tVar2.f19013l);
            this.f18996r.f19008g = false;
            this.f18996r.f19014m = null;
            this.f18996r.f19013l = null;
        }
        this.f18996r.t();
    }
}
