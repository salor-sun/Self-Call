package Qa;

import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements i.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i.c f13803q;

    public a(i.c cVar) {
        n.g(cVar, "key");
        this.f13803q = cVar;
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return i.b.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public i R0(i iVar) {
        return i.b.a.d(this, iVar);
    }

    @Override // Qa.i.b
    public i.c getKey() {
        return this.f13803q;
    }

    @Override // Qa.i.b, Qa.i
    public i.b m(i.c cVar) {
        return i.b.a.b(this, cVar);
    }

    @Override // Qa.i
    public i p0(i.c cVar) {
        return i.b.a.c(this, cVar);
    }
}
