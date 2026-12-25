package Q3;

import F3.r;

/* JADX INFO: loaded from: classes.dex */
public class e extends O3.j implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // F3.v
    public int a() {
        return ((c) this.f12257q).i();
    }

    @Override // F3.v
    public Class b() {
        return c.class;
    }

    @Override // O3.j, F3.r
    public void initialize() {
        ((c) this.f12257q).e().prepareToDraw();
    }

    @Override // F3.v
    public void recycle() {
        ((c) this.f12257q).stop();
        ((c) this.f12257q).k();
    }
}
