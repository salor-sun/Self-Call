package M4;

import android.util.SparseArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p203o5.f;
import p203o5.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements L4.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f9638e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f9639f = b.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p049d5.c f9640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f9642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p188n4.a f9643d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final p188n4.a c(p188n4.a aVar) {
            f fVarR = f.r(aVar, o.f40417d, 0);
            n.f(fVarR, "of(...)");
            return p188n4.a.W(fVarR);
        }

        public final p188n4.a b(p188n4.a aVar) {
            try {
                if (p188n4.a.U(aVar)) {
                    n.d(aVar);
                    if (aVar.M() instanceof f) {
                        Object objM = aVar.M();
                        n.e(objM, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                        return ((f) objM).A();
                    }
                }
                return null;
            } finally {
                p188n4.a.E(aVar);
            }
        }

        private a() {
        }
    }

    public b(p049d5.c cVar, boolean z10) {
        n.g(cVar, "animatedFrameCache");
        this.f9640a = cVar;
        this.f9641b = z10;
        this.f9642c = new SparseArray();
    }

    private final synchronized void a(int i10) {
        p188n4.a aVar = (p188n4.a) this.f9642c.get(i10);
        if (aVar != null) {
            this.f9642c.delete(i10);
            p188n4.a.E(aVar);
            p146k4.a.z(f9639f, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i10), this.f9642c);
        }
    }

    @Override // L4.b
    public synchronized void clear() {
        try {
            p188n4.a.E(this.f9643d);
            this.f9643d = null;
            int size = this.f9642c.size();
            for (int i10 = 0; i10 < size; i10++) {
                p188n4.a.E((p188n4.a) this.f9642c.valueAt(i10));
            }
            this.f9642c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // L4.b
    public synchronized boolean e(int i10) {
        return this.f9640a.b(i10);
    }

    @Override // L4.b
    public synchronized p188n4.a f(int i10) {
        return f9638e.b(p188n4.a.u(this.f9643d));
    }

    @Override // L4.b
    public synchronized void g(int i10, p188n4.a aVar, int i11) {
        n.g(aVar, "bitmapReference");
        try {
            p188n4.a aVarC = f9638e.c(aVar);
            if (aVarC == null) {
                p188n4.a.E(aVarC);
                return;
            }
            p188n4.a aVarA = this.f9640a.a(i10, aVarC);
            if (p188n4.a.U(aVarA)) {
                p188n4.a.E((p188n4.a) this.f9642c.get(i10));
                this.f9642c.put(i10, aVarA);
                p146k4.a.z(f9639f, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i10), this.f9642c);
            }
            p188n4.a.E(aVarC);
        } catch (Throwable th) {
            p188n4.a.E(null);
            throw th;
        }
    }

    @Override // L4.b
    public synchronized p188n4.a h(int i10, int i11, int i12) {
        if (!this.f9641b) {
            return null;
        }
        return f9638e.b(this.f9640a.d());
    }

    @Override // L4.b
    public synchronized p188n4.a i(int i10) {
        return f9638e.b(this.f9640a.c(i10));
    }

    @Override // L4.b
    public synchronized void j(int i10, p188n4.a aVar, int i11) {
        n.g(aVar, "bitmapReference");
        a(i10);
        p188n4.a aVarC = null;
        try {
            aVarC = f9638e.c(aVar);
            if (aVarC != null) {
                p188n4.a.E(this.f9643d);
                this.f9643d = this.f9640a.a(i10, aVarC);
            }
            p188n4.a.E(aVarC);
        } catch (Throwable th) {
            p188n4.a.E(aVarC);
            throw th;
        }
    }
}
