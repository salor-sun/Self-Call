package p224pc;

import Yb.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p209ob.i;
import p251rb.InterfaceC2951z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f41626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41627c;

    public static final class a extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f41628d = new a();

        private a() {
            super("Boolean", u.f41624q, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final S d(i iVar) {
            n.g(iVar, "<this>");
            AbstractC2530d0 abstractC2530d0O = iVar.o();
            n.f(abstractC2530d0O, "getBooleanType(...)");
            return abstractC2530d0O;
        }
    }

    public static final class b extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f41629d = new b();

        private b() {
            super("Int", w.f41631q, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final S d(i iVar) {
            n.g(iVar, "<this>");
            AbstractC2530d0 abstractC2530d0E = iVar.E();
            n.f(abstractC2530d0E, "getIntType(...)");
            return abstractC2530d0E;
        }
    }

    public static final class c extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f41630d = new c();

        private c() {
            super("Unit", x.f41632q, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final S d(i iVar) {
            n.g(iVar, "<this>");
            AbstractC2530d0 abstractC2530d0A0 = iVar.a0();
            n.f(abstractC2530d0A0, "getUnitType(...)");
            return abstractC2530d0A0;
        }
    }

    public /* synthetic */ v(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // p224pc.f
    public String a(InterfaceC2951z interfaceC2951z) {
        return f.a.a(this, interfaceC2951z);
    }

    @Override // p224pc.f
    public String b() {
        return this.f41627c;
    }

    @Override // p224pc.f
    public boolean c(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "functionDescriptor");
        return n.c(interfaceC2951z.e(), this.f41626b.c(e.m(interfaceC2951z)));
    }

    private v(String str, Function1 function1) {
        this.f41625a = str;
        this.f41626b = function1;
        this.f41627c = "must return " + str;
    }
}
