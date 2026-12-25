package p020b5;

import java.util.List;
import p132j4.k;
import p188n4.a;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f27067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f27069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f27070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f27071e;

    e(f fVar) {
        this.f27067a = (c) k.g(fVar.e());
        this.f27068b = fVar.d();
        this.f27070d = fVar.f();
        this.f27071e = fVar.c();
        fVar.b();
        this.f27069c = fVar.g();
    }

    public static e b(c cVar) {
        return new e(cVar);
    }

    public static f f(c cVar) {
        return new f(cVar);
    }

    public synchronized void a() {
        a.E(this.f27070d);
        this.f27070d = null;
        a.B(this.f27071e);
        this.f27071e = null;
    }

    public p329x5.a c() {
        return null;
    }

    public c d() {
        return this.f27067a;
    }

    public String e() {
        return this.f27069c;
    }

    private e(c cVar) {
        this.f27067a = (c) k.g(cVar);
        this.f27068b = 0;
    }
}
