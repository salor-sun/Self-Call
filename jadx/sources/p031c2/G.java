package p031c2;

import D1.C0720b;
import D1.V;
import D1.a0;
import G1.AbstractC0879a;
import Z1.D;
import Z1.n0;
import androidx.media3.exoplayer.N0;
import androidx.media3.exoplayer.O0;
import p046d2.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f27634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f27635b;

    public interface a {
        void a(N0 n10);

        void b();
    }

    protected final d b() {
        return (d) AbstractC0879a.i(this.f27635b);
    }

    public abstract a0 c();

    public abstract O0.a d();

    public void e(a aVar, d dVar) {
        AbstractC0879a.g(this.f27634a == null);
        this.f27634a = aVar;
        this.f27635b = dVar;
    }

    protected final void f() {
        a aVar = this.f27634a;
        if (aVar != null) {
            aVar.b();
        }
    }

    protected final void g(N0 n10) {
        a aVar = this.f27634a;
        if (aVar != null) {
            aVar.a(n10);
        }
    }

    public abstract boolean h();

    public abstract void i(Object obj);

    public void j() {
        this.f27634a = null;
        this.f27635b = null;
    }

    public abstract H k(O0[] o0Arr, n0 n0Var, D.b bVar, V v10);

    public abstract void l(C0720b c0720b);

    public abstract void m(a0 a0Var);
}
