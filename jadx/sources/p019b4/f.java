package p019b4;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b.r f26617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f26618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f26619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g.C1894b f26620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f26621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g.C1894b f26622f;

    public f() {
        this.f26617a = null;
        this.f26618b = null;
        this.f26619c = null;
        this.f26620d = null;
        this.f26621e = null;
        this.f26622f = null;
    }

    public f a(String str) {
        this.f26617a = new b(b.u.RenderOptions).d(str);
        return this;
    }

    public boolean b() {
        b.r rVar = this.f26617a;
        return rVar != null && rVar.f() > 0;
    }

    public boolean c() {
        return this.f26618b != null;
    }

    public boolean d() {
        return this.f26619c != null;
    }

    public boolean e() {
        return this.f26621e != null;
    }

    public boolean f() {
        return this.f26620d != null;
    }

    public boolean g() {
        return this.f26622f != null;
    }

    public f h(float f10, float f11, float f12, float f13) {
        this.f26622f = new g.C1894b(f10, f11, f12, f13);
        return this;
    }

    public f(f fVar) {
        this.f26617a = null;
        this.f26618b = null;
        this.f26619c = null;
        this.f26620d = null;
        this.f26621e = null;
        this.f26622f = null;
        if (fVar == null) {
            return;
        }
        this.f26617a = fVar.f26617a;
        this.f26618b = fVar.f26618b;
        this.f26620d = fVar.f26620d;
        this.f26621e = fVar.f26621e;
        this.f26622f = fVar.f26622f;
    }
}
