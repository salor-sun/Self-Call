package Bc;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Qa.i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final /* synthetic */ Qa.i f2215q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Throwable f2216r;

    public k(Throwable th, Qa.i iVar) {
        this.f2215q = iVar;
        this.f2216r = th;
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return this.f2215q.M0(obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return this.f2215q.R0(iVar);
    }

    @Override // Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return this.f2215q.m(cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return this.f2215q.p0(cVar);
    }
}
