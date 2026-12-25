package p198o0;

import I.c;
import p012ab.a;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f40182c = c.f7229t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f40183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f40184b;

    public Z(c cVar, a aVar) {
        this.f40183a = cVar;
        this.f40184b = aVar;
    }

    public final void a(int i10, Object obj) {
        this.f40183a.a(i10, obj);
        this.f40184b.invoke();
    }

    public final void b() {
        this.f40183a.l();
        this.f40184b.invoke();
    }

    public final c c() {
        return this.f40183a;
    }

    public final Object d(int i10) {
        Object objT = this.f40183a.t(i10);
        this.f40184b.invoke();
        return objT;
    }
}
