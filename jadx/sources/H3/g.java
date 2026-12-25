package H3;

import F3.v;

/* JADX INFO: loaded from: classes.dex */
public class g extends Z3.h implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f6690e;

    public g(long j10) {
        super(j10);
    }

    @Override // H3.h
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Override // H3.h
    public void c(h.a aVar) {
        this.f6690e = aVar;
    }

    @Override // H3.h
    public /* bridge */ /* synthetic */ v d(D3.f fVar, v vVar) {
        return (v) super.k(fVar, vVar);
    }

    @Override // H3.h
    public /* bridge */ /* synthetic */ v e(D3.f fVar) {
        return (v) super.l(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z3.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(v vVar) {
        return vVar == null ? super.i(null) : vVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z3.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(D3.f fVar, v vVar) {
        h.a aVar = this.f6690e;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.b(vVar);
    }
}
