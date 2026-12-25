package p133j5;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p062e4.d;
import p062e4.f;
import p062e4.g;
import p062e4.k;

/* JADX INFO: renamed from: j5.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2574l implements InterfaceC2579q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC2575m f38157a;

    public C2574l(InterfaceC2575m interfaceC2575m) {
        this.f38157a = interfaceC2575m;
    }

    private static g b(d dVar, f fVar) {
        return c(dVar, fVar, Executors.newSingleThreadExecutor());
    }

    private static g c(d dVar, f fVar, Executor executor) {
        return new g(fVar, dVar.h(), new g.c(dVar.k(), dVar.j(), dVar.f()), dVar.e(), dVar.d(), dVar.g(), executor, dVar.i());
    }

    @Override // p133j5.InterfaceC2579q
    public k a(d dVar) {
        return b(dVar, this.f38157a.a(dVar));
    }
}
