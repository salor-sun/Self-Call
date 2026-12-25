package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public final class F extends E implements p231q5.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p231q5.e f28768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p231q5.d f28769d;

    public F(p231q5.e eVar, p231q5.d dVar) {
        super(eVar, dVar);
        this.f28768c = eVar;
        this.f28769d = dVar;
    }

    @Override // p231q5.d
    public void a(e0 e0Var) {
        p026bb.n.g(e0Var, "producerContext");
        p231q5.e eVar = this.f28768c;
        if (eVar != null) {
            eVar.e(e0Var.E(), e0Var.a(), e0Var.getId(), e0Var.M());
        }
        p231q5.d dVar = this.f28769d;
        if (dVar != null) {
            dVar.a(e0Var);
        }
    }

    @Override // p231q5.d
    public void e(e0 e0Var) {
        p026bb.n.g(e0Var, "producerContext");
        p231q5.e eVar = this.f28768c;
        if (eVar != null) {
            eVar.a(e0Var.E(), e0Var.getId(), e0Var.M());
        }
        p231q5.d dVar = this.f28769d;
        if (dVar != null) {
            dVar.e(e0Var);
        }
    }

    @Override // p231q5.d
    public void g(e0 e0Var) {
        p026bb.n.g(e0Var, "producerContext");
        p231q5.e eVar = this.f28768c;
        if (eVar != null) {
            eVar.k(e0Var.getId());
        }
        p231q5.d dVar = this.f28769d;
        if (dVar != null) {
            dVar.g(e0Var);
        }
    }

    @Override // p231q5.d
    public void i(e0 e0Var, Throwable th) {
        p026bb.n.g(e0Var, "producerContext");
        p231q5.e eVar = this.f28768c;
        if (eVar != null) {
            eVar.g(e0Var.E(), e0Var.getId(), th, e0Var.M());
        }
        p231q5.d dVar = this.f28769d;
        if (dVar != null) {
            dVar.i(e0Var, th);
        }
    }
}
