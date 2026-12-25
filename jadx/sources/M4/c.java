package M4;

import android.graphics.Bitmap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements L4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9644c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9645a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p188n4.a f9646b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final synchronized void a() {
        p188n4.a.E(this.f9646b);
        this.f9646b = null;
        this.f9645a = -1;
    }

    @Override // L4.b
    public synchronized void clear() {
        a();
    }

    @Override // L4.b
    public synchronized boolean e(int i10) {
        return i10 == this.f9645a && p188n4.a.U(this.f9646b);
    }

    @Override // L4.b
    public synchronized p188n4.a f(int i10) {
        return p188n4.a.u(this.f9646b);
    }

    @Override // L4.b
    public void g(int i10, p188n4.a aVar, int i11) {
        n.g(aVar, "bitmapReference");
    }

    @Override // L4.b
    public synchronized p188n4.a h(int i10, int i11, int i12) {
        p188n4.a aVarU;
        try {
            aVarU = p188n4.a.u(this.f9646b);
            a();
        } catch (Throwable th) {
            a();
            throw th;
        }
        return aVarU;
    }

    @Override // L4.b
    public synchronized p188n4.a i(int i10) {
        return this.f9645a == i10 ? p188n4.a.u(this.f9646b) : null;
    }

    @Override // L4.b
    public synchronized void j(int i10, p188n4.a aVar, int i11) {
        try {
            n.g(aVar, "bitmapReference");
            if (this.f9646b != null) {
                Object objM = aVar.M();
                p188n4.a aVar2 = this.f9646b;
                if (n.c(objM, aVar2 != null ? (Bitmap) aVar2.M() : null)) {
                    return;
                }
            }
            p188n4.a.E(this.f9646b);
            this.f9646b = p188n4.a.u(aVar);
            this.f9645a = i10;
        } catch (Throwable th) {
            throw th;
        }
    }
}
