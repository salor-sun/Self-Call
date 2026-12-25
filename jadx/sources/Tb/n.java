package Tb;

import Na.X;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.B0;
import p126ic.S;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2935i;
import p251rb.InterfaceC2939m;
import p251rb.l0;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f16880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f16881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f16882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f16883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f16884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f16885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f16886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f16887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f16888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f16889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f16890l;

    public static final class a {

        /* JADX INFO: renamed from: Tb.n$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0244a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16891a;

            static {
                int[] iArr = new int[EnumC2932f.values().length];
                try {
                    iArr[EnumC2932f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2932f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2932f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC2932f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC2932f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC2932f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f16891a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(InterfaceC2935i interfaceC2935i) {
            p026bb.n.g(interfaceC2935i, "classifier");
            if (interfaceC2935i instanceof l0) {
                return "typealias";
            }
            if (!(interfaceC2935i instanceof InterfaceC2931e)) {
                throw new AssertionError("Unexpected classifier: " + interfaceC2935i);
            }
            InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2935i;
            if (interfaceC2931e.f0()) {
                return "companion object";
            }
            switch (C0244a.f16891a[interfaceC2931e.l().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new Ma.n();
            }
        }

        public final n b(Function1 function1) {
            p026bb.n.g(function1, "changeOptions");
            z zVar = new z();
            function1.c(zVar);
            zVar.q0();
            return new u(zVar);
        }

        private a() {
        }
    }

    public interface b {

        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f16892a = new a();

            private a() {
            }

            @Override // Tb.n.b
            public void a(t0 t0Var, int i10, int i11, StringBuilder sb2) {
                p026bb.n.g(t0Var, "parameter");
                p026bb.n.g(sb2, "builder");
            }

            @Override // Tb.n.b
            public void b(int i10, StringBuilder sb2) {
                p026bb.n.g(sb2, "builder");
                sb2.append("(");
            }

            @Override // Tb.n.b
            public void c(t0 t0Var, int i10, int i11, StringBuilder sb2) {
                p026bb.n.g(t0Var, "parameter");
                p026bb.n.g(sb2, "builder");
                if (i10 != i11 - 1) {
                    sb2.append(", ");
                }
            }

            @Override // Tb.n.b
            public void d(int i10, StringBuilder sb2) {
                p026bb.n.g(sb2, "builder");
                sb2.append(")");
            }
        }

        void a(t0 t0Var, int i10, int i11, StringBuilder sb2);

        void b(int i10, StringBuilder sb2);

        void c(t0 t0Var, int i10, int i11, StringBuilder sb2);

        void d(int i10, StringBuilder sb2);
    }

    static {
        a aVar = new a(null);
        f16879a = aVar;
        f16880b = aVar.b(C1467c.f16868q);
        f16881c = aVar.b(C1469e.f16870q);
        f16882d = aVar.b(C1470f.f16871q);
        f16883e = aVar.b(C1471g.f16872q);
        f16884f = aVar.b(h.f16873q);
        f16885g = aVar.b(i.f16874q);
        f16886h = aVar.b(j.f16875q);
        f16887i = aVar.b(k.f16876q);
        f16888j = aVar.b(l.f16877q);
        f16889k = aVar.b(m.f16878q);
        f16890l = aVar.b(C1468d.f16869q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D A(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.k(X.d());
        return Ma.D.f10906a;
    }

    public static /* synthetic */ String O(n nVar, p265sb.c cVar, p265sb.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        return nVar.N(cVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D q(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.b(false);
        wVar.k(X.d());
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D r(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.b(false);
        wVar.k(X.d());
        wVar.d(true);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D s(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.b(false);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D t(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.k(X.d());
        wVar.l(InterfaceC1466b.C0243b.f16866a);
        wVar.o(D.ONLY_NON_SYNTHESIZED);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D u(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.m(true);
        wVar.l(InterfaceC1466b.a.f16865a);
        wVar.k(v.f16917t);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D v(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.k(v.f16916s);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D w(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.k(v.f16917t);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D x(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.j(F.HTML);
        wVar.k(v.f16917t);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D y(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.b(false);
        wVar.k(X.d());
        wVar.l(InterfaceC1466b.C0243b.f16866a);
        wVar.p(true);
        wVar.o(D.NONE);
        wVar.e(true);
        wVar.n(true);
        wVar.d(true);
        wVar.a(true);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D z(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.l(InterfaceC1466b.C0243b.f16866a);
        wVar.o(D.ONLY_NON_SYNTHESIZED);
        return Ma.D.f10906a;
    }

    public abstract String M(InterfaceC2939m interfaceC2939m);

    public abstract String N(p265sb.c cVar, p265sb.e eVar);

    public abstract String P(String str, String str2, p209ob.i iVar);

    public abstract String Q(Qb.d dVar);

    public abstract String R(Qb.f fVar, boolean z10);

    public abstract String S(S s10);

    public abstract String T(B0 b10);

    public final n U(Function1 function1) {
        p026bb.n.g(function1, "changeOptions");
        p026bb.n.e(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        z zVarS = ((u) this).K0().s();
        function1.c(zVarS);
        zVarS.q0();
        return new u(zVarS);
    }
}
