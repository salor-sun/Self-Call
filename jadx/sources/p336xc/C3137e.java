package p336xc;

import Ma.D;
import Ma.q;
import Qa.e;
import Sa.h;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p026bb.n;

/* JADX INFO: renamed from: xc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3137e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45345b = AtomicIntegerFieldUpdater.newUpdater(C3137e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V[] f45346a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: xc.e$a */
    private final class a extends B0 {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f45347x = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final InterfaceC3153m f45348u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public InterfaceC3136d0 f45349v;

        public a(InterfaceC3153m interfaceC3153m) {
            this.f45348u = interfaceC3153m;
        }

        public final InterfaceC3136d0 A() {
            InterfaceC3136d0 interfaceC3136d0 = this.f45349v;
            if (interfaceC3136d0 != null) {
                return interfaceC3136d0;
            }
            n.t("handle");
            return null;
        }

        public final void C(b bVar) {
            f45347x.set(this, bVar);
        }

        public final void D(InterfaceC3136d0 interfaceC3136d0) {
            this.f45349v = interfaceC3136d0;
        }

        @Override // p336xc.B0
        public boolean w() {
            return false;
        }

        @Override // p336xc.B0
        public void x(Throwable th) {
            if (th != null) {
                Object objN = this.f45348u.N(th);
                if (objN != null) {
                    this.f45348u.V(objN);
                    b bVarZ = z();
                    if (bVarZ != null) {
                        bVarZ.b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C3137e.d().decrementAndGet(C3137e.this) == 0) {
                InterfaceC3153m interfaceC3153m = this.f45348u;
                V[] vArr = C3137e.this.f45346a;
                ArrayList arrayList = new ArrayList(vArr.length);
                for (V v10 : vArr) {
                    arrayList.add(v10.u());
                }
                interfaceC3153m.H(q.b(arrayList));
            }
        }

        public final b z() {
            return (b) f45347x.get(this);
        }
    }

    /* JADX INFO: renamed from: xc.e$b */
    private final class b implements InterfaceC3151l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a[] f45351a;

        public b(a[] aVarArr) {
            this.f45351a = aVarArr;
        }

        @Override // p336xc.InterfaceC3151l
        public void a(Throwable th) {
            b();
        }

        public final void b() {
            for (a aVar : this.f45351a) {
                aVar.A().a();
            }
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f45351a + ']';
        }
    }

    public C3137e(V[] vArr) {
        this.f45346a = vArr;
        this.notCompletedCount$volatile = vArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return f45345b;
    }

    public final Object c(e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        int length = this.f45346a.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            V v10 = this.f45346a[i10];
            v10.start();
            a aVar = new a(c3157o);
            aVar.D(A0.m(v10, false, aVar, 1, null));
            D d10 = D.f10906a;
            aVarArr[i10] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].C(bVar);
        }
        if (c3157o.o()) {
            bVar.b();
        } else {
            AbstractC3161q.c(c3157o, bVar);
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            h.c(eVar);
        }
        return objW;
    }
}
