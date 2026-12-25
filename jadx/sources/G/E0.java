package G;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class E0 implements InterfaceC0811d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0811d f5661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5663c;

    public E0(InterfaceC0811d interfaceC0811d, int i10) {
        this.f5661a = interfaceC0811d;
        this.f5662b = i10;
    }

    @Override // G.InterfaceC0811d
    public Object a() {
        return this.f5661a.a();
    }

    @Override // G.InterfaceC0811d
    public void b(int i10, int i11) {
        this.f5661a.b(i10 + (this.f5663c == 0 ? this.f5662b : 0), i11);
    }

    @Override // G.InterfaceC0811d
    public void c(int i10, int i11, int i12) {
        int i13 = this.f5663c == 0 ? this.f5662b : 0;
        this.f5661a.c(i10 + i13, i11 + i13, i12);
    }

    @Override // G.InterfaceC0811d
    public void clear() {
        AbstractC0867w.t("Clear is not valid on OffsetApplier");
    }

    @Override // G.InterfaceC0811d
    public void d(Function2 function2, Object obj) {
        this.f5661a.d(function2, obj);
    }

    @Override // G.InterfaceC0811d
    public void e(int i10, Object obj) {
        this.f5661a.e(i10 + (this.f5663c == 0 ? this.f5662b : 0), obj);
    }

    @Override // G.InterfaceC0811d
    public void g(int i10, Object obj) {
        this.f5661a.g(i10 + (this.f5663c == 0 ? this.f5662b : 0), obj);
    }

    @Override // G.InterfaceC0811d
    public void h(Object obj) {
        this.f5663c++;
        this.f5661a.h(obj);
    }

    @Override // G.InterfaceC0811d
    public void i() {
        this.f5661a.i();
    }

    @Override // G.InterfaceC0811d
    public void k() {
        if (!(this.f5663c > 0)) {
            AbstractC0867w.t("OffsetApplier up called with no corresponding down");
        }
        this.f5663c--;
        this.f5661a.k();
    }
}
