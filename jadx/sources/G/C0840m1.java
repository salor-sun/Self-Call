package G;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: G.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0840m1 implements InterfaceC0811d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5950d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5951e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p225q.E f5952a = new p225q.E(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p225q.L f5953b = new p225q.L(0, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f5954c;

    /* JADX INFO: renamed from: G.m1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0840m1(Object obj) {
        this.f5954c = obj;
    }

    @Override // G.InterfaceC0811d
    public Object a() {
        return this.f5954c;
    }

    @Override // G.InterfaceC0811d
    public void b(int i10, int i11) {
        this.f5952a.f(2);
        this.f5952a.f(i10);
        this.f5952a.f(i11);
    }

    @Override // G.InterfaceC0811d
    public void c(int i10, int i11, int i12) {
        this.f5952a.f(3);
        this.f5952a.f(i10);
        this.f5952a.f(i11);
        this.f5952a.f(i12);
    }

    @Override // G.InterfaceC0811d
    public void clear() {
        this.f5952a.f(4);
    }

    @Override // G.InterfaceC0811d
    public void d(Function2 function2, Object obj) {
        this.f5952a.f(7);
        this.f5953b.k(function2);
        this.f5953b.k(obj);
    }

    @Override // G.InterfaceC0811d
    public void e(int i10, Object obj) {
        this.f5952a.f(6);
        this.f5952a.f(i10);
        this.f5953b.k(obj);
    }

    @Override // G.InterfaceC0811d
    public void g(int i10, Object obj) {
        this.f5952a.f(5);
        this.f5952a.f(i10);
        this.f5953b.k(obj);
    }

    @Override // G.InterfaceC0811d
    public void h(Object obj) {
        this.f5952a.f(1);
        this.f5953b.k(obj);
    }

    @Override // G.InterfaceC0811d
    public void i() {
        this.f5952a.f(8);
    }

    @Override // G.InterfaceC0811d
    public void k() {
        this.f5952a.f(0);
    }

    public final void l(InterfaceC0811d interfaceC0811d, O.o oVar) {
        Exception exc;
        int i10;
        p225q.E e10 = this.f5952a;
        int i11 = e10.f41776b;
        p225q.L l10 = this.f5953b;
        p225q.L l11 = new p225q.L(0, 1, null);
        interfaceC0811d.j();
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i12 + 1;
            try {
                try {
                    switch (e10.b(i12)) {
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                            interfaceC0811d.k();
                            i12 = i14;
                            break;
                        case 1:
                            int i15 = i13 + 1;
                            interfaceC0811d.h(l10.c(i13));
                            i13 = i15;
                            i12 = i14;
                            break;
                        case 2:
                            int i16 = i12 + 2;
                            i12 += 3;
                            interfaceC0811d.b(e10.b(i14), e10.b(i16));
                            break;
                        case 3:
                            int i17 = i12 + 2;
                            try {
                                int i18 = i12 + 3;
                                try {
                                    i12 += 4;
                                    interfaceC0811d.c(e10.b(i14), e10.b(i17), e10.b(i18));
                                } catch (Exception e11) {
                                    exc = e11;
                                    i12 = i18;
                                    throw new C0829j(l10, l11, e10, i12, exc);
                                }
                            } catch (Exception e12) {
                                exc = e12;
                                i12 = i17;
                            }
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                            interfaceC0811d.clear();
                            i12 = i14;
                            break;
                        case 5:
                            i12 += 2;
                            i10 = i13 + 1;
                            interfaceC0811d.g(e10.b(i14), l10.c(i13));
                            i13 = i10;
                            break;
                        case 6:
                            i12 += 2;
                            try {
                                i10 = i13 + 1;
                                interfaceC0811d.e(e10.b(i14), l10.c(i13));
                                i13 = i10;
                            } catch (Exception e13) {
                                exc = e13;
                                throw new C0829j(l10, l11, e10, i12, exc);
                            }
                            break;
                        case 7:
                            int i19 = i13 + 1;
                            Object objC = l10.c(i13);
                            p026bb.n.e(objC, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            i13 += 2;
                            interfaceC0811d.d((Function2) p026bb.J.e(objC, 2), l10.c(i19));
                            i12 = i14;
                            break;
                        case 8:
                            Object objA = interfaceC0811d.a();
                            if (objA instanceof InterfaceC0826i) {
                                oVar.k((InterfaceC0826i) objA);
                            }
                            l11.k(objA);
                            interfaceC0811d.i();
                            i12 = i14;
                            break;
                        default:
                            i12 = i14;
                            break;
                    }
                } catch (Exception e14) {
                    exc = e14;
                    i12 = i14;
                }
            } catch (Throwable th) {
                interfaceC0811d.f();
                throw th;
            }
        }
        if (!(i13 == l10.d())) {
            AbstractC0867w.t("Applier operation size mismatch");
        }
        l10.n();
        e10.h();
        interfaceC0811d.f();
    }
}
