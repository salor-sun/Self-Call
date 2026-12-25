package G;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;

/* JADX INFO: renamed from: G.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0842n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5959a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f5960b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f5961c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5962d = true;

    /* JADX INFO: renamed from: G.n0$a */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f5964r;

        a(InterfaceC3153m interfaceC3153m) {
            this.f5964r = interfaceC3153m;
        }

        public final void a(Throwable th) {
            Object obj = C0842n0.this.f5959a;
            C0842n0 c0842n0 = C0842n0.this;
            InterfaceC3153m interfaceC3153m = this.f5964r;
            synchronized (obj) {
                c0842n0.f5960b.remove(interfaceC3153m);
                Ma.D d10 = Ma.D.f10906a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return Ma.D.f10906a;
        }
    }

    public final Object c(Qa.e eVar) {
        if (e()) {
            return Ma.D.f10906a;
        }
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        synchronized (this.f5959a) {
            this.f5960b.add(c3157o);
        }
        c3157o.L(new a(c3157o));
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW == Ra.b.e() ? objW : Ma.D.f10906a;
    }

    public final void d() {
        synchronized (this.f5959a) {
            this.f5962d = false;
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    public final boolean e() {
        boolean z10;
        synchronized (this.f5959a) {
            z10 = this.f5962d;
        }
        return z10;
    }

    public final void f() {
        synchronized (this.f5959a) {
            try {
                if (e()) {
                    return;
                }
                List list = this.f5960b;
                this.f5960b = this.f5961c;
                this.f5961c = list;
                this.f5962d = true;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Qa.e eVar = (Qa.e) list.get(i10);
                    Ma.q.a aVar = Ma.q.f10928r;
                    eVar.H(Ma.q.b(Ma.D.f10906a));
                }
                list.clear();
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
