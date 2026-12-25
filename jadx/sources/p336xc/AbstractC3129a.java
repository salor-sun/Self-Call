package p336xc;

import Qa.e;
import Qa.i;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: xc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3129a extends C0 implements InterfaceC3173w0, e, N {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f45337s;

    public AbstractC3129a(i iVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            m0((InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o));
        }
        this.f45337s = iVar.R0(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p336xc.C0
    public String A() {
        return S.a(this) + " was cancelled";
    }

    @Override // p336xc.C0
    protected final void C0(Object obj) {
        if (!(obj instanceof B)) {
            Z0(obj);
        } else {
            B b10 = (B) obj;
            Y0(b10.f45272a, b10.a());
        }
    }

    @Override // Qa.e
    public final void H(Object obj) {
        Object objU0 = u0(D.b(obj));
        if (objU0 == D0.f45291b) {
            return;
        }
        X0(objU0);
    }

    protected void X0(Object obj) {
        p(obj);
    }

    @Override // Qa.e
    public final i a() {
        return this.f45337s;
    }

    public final void a1(P p10, Object obj, Function2 function2) {
        p10.f(function2, obj, this);
    }

    @Override // p336xc.C0, p336xc.InterfaceC3173w0
    public boolean b() {
        return super.b();
    }

    @Override // p336xc.N
    public i getCoroutineContext() {
        return this.f45337s;
    }

    @Override // p336xc.C0
    public final void l0(Throwable th) {
        L.a(this.f45337s, th);
    }

    @Override // p336xc.C0
    public String w0() {
        String strG = H.g(this.f45337s);
        if (strG == null) {
            return super.w0();
        }
        return '\"' + strG + "\":" + super.w0();
    }

    protected void Z0(Object obj) {
    }

    protected void Y0(Throwable th, boolean z10) {
    }
}
