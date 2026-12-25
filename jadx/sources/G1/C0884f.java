package G1;

import android.os.Looper;

/* JADX INFO: renamed from: G1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0884f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f6164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f6165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f6166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f6167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f6168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6169f;

    /* JADX INFO: renamed from: G1.f$a */
    public interface a {
        void a(Object obj, Object obj2);
    }

    public C0884f(Object obj, Looper looper, Looper looper2, InterfaceC0887i interfaceC0887i, a aVar) {
        this.f6164a = interfaceC0887i.d(looper, null);
        this.f6165b = interfaceC0887i.d(looper2, null);
        this.f6167d = obj;
        this.f6168e = obj;
        this.f6166c = aVar;
    }

    public static /* synthetic */ void a(final C0884f c0884f, p009a8.e eVar) {
        final Object objApply = eVar.apply(c0884f.f6168e);
        c0884f.f6168e = objApply;
        c0884f.f(new Runnable() { // from class: G1.e
            @Override // java.lang.Runnable
            public final void run() {
                C0884f.c(this.f6162q, objApply);
            }
        });
    }

    public static /* synthetic */ void b(C0884f c0884f, Object obj) {
        if (c0884f.f6169f == 0) {
            c0884f.i(obj);
        }
    }

    public static /* synthetic */ void c(C0884f c0884f, Object obj) {
        int i10 = c0884f.f6169f - 1;
        c0884f.f6169f = i10;
        if (i10 == 0) {
            c0884f.i(obj);
        }
    }

    private void f(Runnable runnable) {
        if (this.f6165b.g().getThread().isAlive()) {
            this.f6165b.i(runnable);
        }
    }

    private void i(Object obj) {
        Object obj2 = this.f6167d;
        this.f6167d = obj;
        if (obj2.equals(obj)) {
            return;
        }
        this.f6166c.a(obj2, obj);
    }

    public Object d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.f6165b.g()) {
            return this.f6167d;
        }
        AbstractC0879a.g(looperMyLooper == this.f6164a.g());
        return this.f6168e;
    }

    public void e(Runnable runnable) {
        if (this.f6164a.g().getThread().isAlive()) {
            this.f6164a.i(runnable);
        }
    }

    public void g(final Object obj) {
        this.f6168e = obj;
        f(new Runnable() { // from class: G1.c
            @Override // java.lang.Runnable
            public final void run() {
                C0884f.b(this.f6158q, obj);
            }
        });
    }

    public void h(p009a8.e eVar, final p009a8.e eVar2) {
        AbstractC0879a.g(Looper.myLooper() == this.f6165b.g());
        this.f6169f++;
        e(new Runnable() { // from class: G1.d
            @Override // java.lang.Runnable
            public final void run() {
                C0884f.a(this.f6160q, eVar2);
            }
        });
        i(eVar.apply(this.f6167d));
    }
}
