package E;

import G.c2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p253s.InterfaceC2960i;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4395b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y f4396a;

    public static final class a {

        /* JADX INFO: renamed from: E.r$a$a, reason: collision with other inner class name */
        static final class C0054a extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final C0054a f4397r = new C0054a();

            C0054a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnumC0763s w(P.m mVar, r rVar) {
                p026bb.n.g(mVar, "$this$Saver");
                p026bb.n.g(rVar, "it");
                return rVar.c();
            }
        }

        static final class b extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function1 f4398r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Function1 function1) {
                super(1);
                this.f4398r = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final r c(EnumC0763s enumC0763s) {
                p026bb.n.g(enumC0763s, "it");
                return new r(enumC0763s, this.f4398r);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final P.i a(Function1 function1) {
            p026bb.n.g(function1, "confirmStateChange");
            return P.l.e(C0054a.f4397r, new b(function1));
        }

        private a() {
        }
    }

    public r(EnumC0763s enumC0763s, Function1 function1) {
        p026bb.n.g(enumC0763s, "initialValue");
        p026bb.n.g(function1, "confirmStateChange");
        this.f4396a = new Y(enumC0763s, AbstractC0762q.f4335c, function1);
    }

    public final Object a(EnumC0763s enumC0763s, InterfaceC2960i interfaceC2960i, Qa.e eVar) {
        Object objI = e().i(enumC0763s, interfaceC2960i, eVar);
        return objI == Ra.b.e() ? objI : Ma.D.f10906a;
    }

    public final Object b(Qa.e eVar) {
        Object objA = a(EnumC0763s.Closed, AbstractC0762q.f4335c, eVar);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    public final EnumC0763s c() {
        return (EnumC0763s) this.f4396a.o();
    }

    public final c2 d() {
        return this.f4396a.s();
    }

    public final Y e() {
        return this.f4396a;
    }

    public final boolean f() {
        return c() == EnumC0763s.Open;
    }
}
