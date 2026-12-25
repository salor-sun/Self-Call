package p178m8;

import android.support.v4.media.session.b;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p150k8.q;
import p150k8.r;
import p164l8.e;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements r, Cloneable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f39411w = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f39412q = -1.0d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f39413r = 136;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f39414s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f39415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f39416u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f39417v;

    class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f39418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f39419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f39420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p150k8.d f39421d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p248r8.a f39422e;

        a(boolean z10, boolean z11, p150k8.d dVar, p248r8.a aVar) {
            this.f39419b = z10;
            this.f39420c = z11;
            this.f39421d = dVar;
            this.f39422e = aVar;
        }

        private q e() {
            q qVar = this.f39418a;
            if (qVar != null) {
                return qVar;
            }
            q qVarN = this.f39421d.n(d.this, this.f39422e);
            this.f39418a = qVarN;
            return qVarN;
        }

        @Override // p150k8.q
        public Object b(p262s8.a aVar) throws IOException {
            if (!this.f39419b) {
                return e().b(aVar);
            }
            aVar.Y0();
            return null;
        }

        @Override // p150k8.q
        public void d(c cVar, Object obj) throws IOException {
            if (this.f39420c) {
                cVar.P();
            } else {
                e().d(cVar, obj);
            }
        }
    }

    public d() {
        List list = Collections.EMPTY_LIST;
        this.f39416u = list;
        this.f39417v = list;
    }

    private boolean f(Class cls) {
        if (this.f39412q != -1.0d && !n((p164l8.d) cls.getAnnotation(p164l8.d.class), (e) cls.getAnnotation(e.class))) {
            return true;
        }
        if (this.f39414s || !j(cls)) {
            return i(cls);
        }
        return true;
    }

    private boolean g(Class cls, boolean z10) {
        Iterator it = (z10 ? this.f39416u : this.f39417v).iterator();
        if (!it.hasNext()) {
            return false;
        }
        b.a(it.next());
        throw null;
    }

    private boolean i(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || k(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    private boolean j(Class cls) {
        return cls.isMemberClass() && !k(cls);
    }

    private boolean k(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean l(p164l8.d dVar) {
        if (dVar != null) {
            return this.f39412q >= dVar.value();
        }
        return true;
    }

    private boolean m(e eVar) {
        if (eVar != null) {
            return this.f39412q < eVar.value();
        }
        return true;
    }

    private boolean n(p164l8.d dVar, e eVar) {
        return l(dVar) && m(eVar);
    }

    @Override // p150k8.r
    public q c(p150k8.d dVar, p248r8.a aVar) {
        Class clsC = aVar.c();
        boolean zF = f(clsC);
        boolean z10 = zF || g(clsC, true);
        boolean z11 = zF || g(clsC, false);
        if (z10 || z11) {
            return new a(z11, z10, dVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(Class cls, boolean z10) {
        return f(cls) || g(cls, z10);
    }

    public boolean h(Field field, boolean z10) {
        p164l8.a aVar;
        if ((this.f39413r & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f39412q != -1.0d && !n((p164l8.d) field.getAnnotation(p164l8.d.class), (e) field.getAnnotation(e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f39415t && ((aVar = (p164l8.a) field.getAnnotation(p164l8.a.class)) == null || (!z10 ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.f39414s && j(field.getType())) || i(field.getType())) {
            return true;
        }
        List list = z10 ? this.f39416u : this.f39417v;
        if (list.isEmpty()) {
            return false;
        }
        new p150k8.a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        b.a(it.next());
        throw null;
    }
}
