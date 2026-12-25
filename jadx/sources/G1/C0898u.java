package G1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: G1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0898u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0887i f6213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f6214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f6215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet f6216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f6217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f6218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f6219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6221i;

    /* JADX INFO: renamed from: G1.u$a */
    public interface a {
        void c(Object obj);
    }

    /* JADX INFO: renamed from: G1.u$b */
    public interface b {
        void a(Object obj, D1.r rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1.u$c */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f6222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private D1.r.b f6223b = new D1.r.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6225d;

        public c(Object obj) {
            this.f6222a = obj;
        }

        public void a(int i10, a aVar) {
            if (this.f6225d) {
                return;
            }
            if (i10 != -1) {
                this.f6223b.a(i10);
            }
            this.f6224c = true;
            aVar.c(this.f6222a);
        }

        public void b(b bVar) {
            if (this.f6225d || !this.f6224c) {
                return;
            }
            D1.r rVarE = this.f6223b.e();
            this.f6223b = new D1.r.b();
            this.f6224c = false;
            bVar.a(this.f6222a, rVarE);
        }

        public void c(b bVar) {
            this.f6225d = true;
            if (this.f6224c) {
                this.f6224c = false;
                bVar.a(this.f6222a, this.f6223b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f6222a.equals(((c) obj).f6222a);
        }

        public int hashCode() {
            return this.f6222a.hashCode();
        }
    }

    public C0898u(Looper looper, InterfaceC0887i interfaceC0887i, b bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC0887i, bVar, true);
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i10, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator it = this.f6216d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(this.f6215c);
            if (this.f6214b.b(1)) {
                break;
            }
        }
        return true;
    }

    private void l() {
        if (this.f6221i) {
            AbstractC0879a.g(Thread.currentThread() == this.f6214b.g().getThread());
        }
    }

    public void c(Object obj) {
        AbstractC0879a.e(obj);
        synchronized (this.f6219g) {
            try {
                if (this.f6220h) {
                    return;
                }
                this.f6216d.add(new c(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0898u d(Looper looper, InterfaceC0887i interfaceC0887i, b bVar) {
        return new C0898u(this.f6216d, looper, interfaceC0887i, bVar, this.f6221i);
    }

    public C0898u e(Looper looper, b bVar) {
        return d(looper, this.f6213a, bVar);
    }

    public void f() {
        l();
        if (this.f6218f.isEmpty()) {
            return;
        }
        if (!this.f6214b.b(1)) {
            r rVar = this.f6214b;
            rVar.c(rVar.a(1));
        }
        boolean zIsEmpty = this.f6217e.isEmpty();
        this.f6217e.addAll(this.f6218f);
        this.f6218f.clear();
        if (zIsEmpty) {
            while (!this.f6217e.isEmpty()) {
                ((Runnable) this.f6217e.peekFirst()).run();
                this.f6217e.removeFirst();
            }
        }
    }

    public void h(final int i10, final a aVar) {
        l();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f6216d);
        this.f6218f.add(new Runnable() { // from class: G1.t
            @Override // java.lang.Runnable
            public final void run() {
                C0898u.a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void i() {
        l();
        synchronized (this.f6219g) {
            this.f6220h = true;
        }
        Iterator it = this.f6216d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).c(this.f6215c);
        }
        this.f6216d.clear();
    }

    public void j(Object obj) {
        l();
        for (c cVar : this.f6216d) {
            if (cVar.f6222a.equals(obj)) {
                cVar.c(this.f6215c);
                this.f6216d.remove(cVar);
            }
        }
    }

    public void k(int i10, a aVar) {
        h(i10, aVar);
        f();
    }

    private C0898u(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, InterfaceC0887i interfaceC0887i, b bVar, boolean z10) {
        this.f6213a = interfaceC0887i;
        this.f6216d = copyOnWriteArraySet;
        this.f6215c = bVar;
        this.f6219g = new Object();
        this.f6217e = new ArrayDeque();
        this.f6218f = new ArrayDeque();
        this.f6214b = interfaceC0887i.d(looper, new Handler.Callback() { // from class: G1.s
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f6209q.g(message);
            }
        });
        this.f6221i = z10;
    }
}
