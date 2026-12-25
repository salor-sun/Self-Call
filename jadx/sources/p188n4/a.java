package p188n4;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable, Closeable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f39686v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f39689q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final i f39690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final c f39691s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final Throwable f39692t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Class f39685u = a.class;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final h f39687w = new C0526a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final c f39688x = new b();

    /* JADX INFO: renamed from: n4.a$a, reason: collision with other inner class name */
    class C0526a implements h {
        C0526a() {
        }

        @Override // p188n4.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Closeable closeable) {
            try {
                p132j4.b.a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    class b implements c {
        b() {
        }

        @Override // n4.a.c
        public boolean a() {
            return false;
        }

        @Override // n4.a.c
        public void b(i iVar, Throwable th) {
            Object objF = iVar.f();
            p146k4.a.G(a.f39685u, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(iVar)), objF == null ? null : objF.getClass().getName());
        }
    }

    public interface c {
        boolean a();

        void b(i iVar, Throwable th);
    }

    protected a(i iVar, c cVar, Throwable th) {
        this.f39690r = (i) k.g(iVar);
        iVar.b();
        this.f39691s = cVar;
        this.f39692t = th;
    }

    public static void B(Iterable iterable) {
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                E((a) it.next());
            }
        }
    }

    public static void E(a aVar) {
        if (aVar != null) {
            aVar.close();
        }
    }

    public static boolean U(a aVar) {
        return aVar != null && aVar.T();
    }

    public static a W(Closeable closeable) {
        return a0(closeable, f39687w);
    }

    public static a Y(Closeable closeable, c cVar) {
        if (closeable == null) {
            return null;
        }
        return o0(closeable, f39687w, cVar, cVar.a() ? new Throwable() : null);
    }

    public static a a0(Object obj, h hVar) {
        return b0(obj, hVar, f39688x);
    }

    public static a b0(Object obj, h hVar, c cVar) {
        if (obj == null) {
            return null;
        }
        return o0(obj, hVar, cVar, cVar.a() ? new Throwable() : null);
    }

    public static List m(Collection collection) {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(u((a) it.next()));
        }
        return arrayList;
    }

    public static a o0(Object obj, h hVar, c cVar, Throwable th) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Bitmap) || (obj instanceof d)) {
            int i10 = f39686v;
            if (i10 == 1) {
                return new p188n4.c(obj, hVar, cVar, th);
            }
            if (i10 == 2) {
                return new g(obj, hVar, cVar, th);
            }
            if (i10 == 3) {
                return new e(obj);
            }
        }
        return new p188n4.b(obj, hVar, cVar, th);
    }

    public static a u(a aVar) {
        if (aVar != null) {
            return aVar.o();
        }
        return null;
    }

    public synchronized Object M() {
        k.i(!this.f39689q);
        return k.g(this.f39690r.f());
    }

    public int S() {
        if (T()) {
            return System.identityHashCode(this.f39690r.f());
        }
        return 0;
    }

    public synchronized boolean T() {
        return !this.f39689q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.f39689q) {
                    return;
                }
                this.f39689q = true;
                this.f39690r.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract a clone();

    public synchronized a o() {
        if (!T()) {
            return null;
        }
        return clone();
    }

    protected a(Object obj, h hVar, c cVar, Throwable th, boolean z10) {
        this.f39690r = new i(obj, hVar, z10);
        this.f39691s = cVar;
        this.f39692t = th;
    }
}
