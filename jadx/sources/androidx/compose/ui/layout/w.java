package androidx.compose.ui.layout;

import G.AbstractC0873y;
import Ma.D;
import kotlin.jvm.functions.Function2;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f22066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f22067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function2 f22068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f22069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function2 f22070e;

    public interface a {
        void a();
    }

    static final class b extends p026bb.p implements Function2 {
        b() {
            super(2);
        }

        public final void a(I i10, AbstractC0873y abstractC0873y) {
            w.this.h().M(abstractC0873y);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((I) obj, (AbstractC0873y) obj2);
            return D.f10906a;
        }
    }

    static final class c extends p026bb.p implements Function2 {
        c() {
            super(2);
        }

        public final void a(I i10, Function2 function2) {
            i10.e(w.this.h().s(function2));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((I) obj, (Function2) obj2);
            return D.f10906a;
        }
    }

    static final class d extends p026bb.p implements Function2 {
        d() {
            super(2);
        }

        public final void a(I i10, w wVar) {
            w wVar2 = w.this;
            h hVarZ0 = i10.z0();
            if (hVarZ0 == null) {
                hVarZ0 = new h(i10, w.this.f22066a);
                i10.M1(hVarZ0);
            }
            wVar2.f22067b = hVarZ0;
            w.this.h().D();
            w.this.h().N(w.this.f22066a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((I) obj, (w) obj2);
            return D.f10906a;
        }
    }

    public w(x xVar) {
        this.f22066a = xVar;
        this.f22068c = new d();
        this.f22069d = new b();
        this.f22070e = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h h() {
        h hVar = this.f22067b;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public final void d() {
        h().A();
    }

    public final Function2 e() {
        return this.f22069d;
    }

    public final Function2 f() {
        return this.f22070e;
    }

    public final Function2 g() {
        return this.f22068c;
    }

    public w() {
        this(k.f22026a);
    }
}
