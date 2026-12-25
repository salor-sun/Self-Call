package p224pc;

import java.util.Iterator;
import p026bb.n;
import p040cb.a;
import p125ib.d;

/* JADX INFO: renamed from: pc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2855a implements Iterable, a {

    /* JADX INFO: renamed from: pc.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0551a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f41528a;

        public AbstractC0551a(int i10) {
            this.f41528a = i10;
        }

        protected final Object c(AbstractC2855a abstractC2855a) {
            n.g(abstractC2855a, "thisRef");
            return abstractC2855a.a().get(this.f41528a);
        }
    }

    protected abstract c a();

    protected abstract z b();

    public final boolean isEmpty() {
        return a().a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return a().iterator();
    }

    protected final void n(d dVar, Object obj) {
        n.g(dVar, "tClass");
        n.g(obj, "value");
        String strZ = dVar.z();
        n.d(strZ);
        o(strZ, obj);
    }

    protected abstract void o(String str, Object obj);
}
