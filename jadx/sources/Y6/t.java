package Y6;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f18976e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p121i7.a f18977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p121i7.a f18978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p065e7.e f18979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p079f7.r f18980d;

    t(p121i7.a aVar, p121i7.a aVar2, p065e7.e eVar, p079f7.r rVar, p079f7.v vVar) {
        this.f18977a = aVar;
        this.f18978b = aVar2;
        this.f18979c = eVar;
        this.f18980d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f18977a.a()).k(this.f18978b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f18976e;
        if (uVar != null) {
            return uVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(W6.b.b("proto"));
    }

    public static void f(Context context) {
        if (f18976e == null) {
            synchronized (t.class) {
                try {
                    if (f18976e == null) {
                        f18976e = e.e().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // Y6.s
    public void a(n nVar, W6.h hVar) {
        this.f18979c.a(nVar.f().f(nVar.c().c()), b(nVar), hVar);
    }

    public p079f7.r e() {
        return this.f18980d;
    }

    public W6.g g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
