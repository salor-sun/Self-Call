package p005a4;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f19897a = new C0285a();

    class b implements d {
        b() {
        }

        @Override // a4.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List create() {
            return new ArrayList();
        }
    }

    class c implements g {
        c() {
        }

        @Override // a4.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    public interface d {
        Object create();
    }

    private static final class e implements p073f1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f19898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f19899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p073f1.e f19900c;

        e(p073f1.e eVar, d dVar, g gVar) {
            this.f19900c = eVar;
            this.f19898a = dVar;
            this.f19899b = gVar;
        }

        @Override // p073f1.e
        public boolean a(Object obj) {
            if (obj instanceof f) {
                ((f) obj).f().b(true);
            }
            this.f19899b.a(obj);
            return this.f19900c.a(obj);
        }

        @Override // p073f1.e
        public Object b() {
            Object objB = this.f19900c.b();
            if (objB == null) {
                objB = this.f19898a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + objB.getClass());
                }
            }
            if (objB instanceof f) {
                ((f) objB).f().b(false);
            }
            return objB;
        }
    }

    public interface f {
        p005a4.c f();
    }

    public interface g {
        void a(Object obj);
    }

    private static p073f1.e a(p073f1.e eVar, d dVar) {
        return b(eVar, dVar, c());
    }

    private static p073f1.e b(p073f1.e eVar, d dVar, g gVar) {
        return new e(eVar, dVar, gVar);
    }

    private static g c() {
        return f19897a;
    }

    public static p073f1.e d(int i10, d dVar) {
        return a(new p073f1.f(i10), dVar);
    }

    public static p073f1.e e() {
        return f(20);
    }

    public static p073f1.e f(int i10) {
        return b(new p073f1.f(i10), new b(), new c());
    }

    /* JADX INFO: renamed from: a4.a$a, reason: collision with other inner class name */
    class C0285a implements g {
        C0285a() {
        }

        @Override // a4.a.g
        public void a(Object obj) {
        }
    }
}
