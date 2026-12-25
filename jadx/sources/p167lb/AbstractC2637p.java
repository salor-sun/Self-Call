package p167lb;

import Ab.H;
import Jb.r;
import Lb.o;
import Nb.f;
import Nb.h;
import Qb.g;
import Sb.i;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p098gc.C2450m;
import p098gc.InterfaceC2455s;
import p251rb.AbstractC2945t;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.Z;
import p335xb.AbstractC3126f;

/* JADX INFO: renamed from: lb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2637p {

    /* JADX INFO: renamed from: lb.p$a */
    public static final class a extends AbstractC2637p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f39100a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Field field) {
            super(null);
            n.g(field, "field");
            this.f39100a = field;
        }

        @Override // p167lb.AbstractC2637p
        public String a() {
            StringBuilder sb2 = new StringBuilder();
            String name = this.f39100a.getName();
            n.f(name, "getName(...)");
            sb2.append(H.b(name));
            sb2.append("()");
            Class<?> type = this.f39100a.getType();
            n.f(type, "getType(...)");
            sb2.append(AbstractC3126f.f(type));
            return sb2.toString();
        }

        public final Field b() {
            return this.f39100a;
        }
    }

    /* JADX INFO: renamed from: lb.p$b */
    public static final class b extends AbstractC2637p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f39101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f39102b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method method, Method method2) {
            super(null);
            n.g(method, "getterMethod");
            this.f39101a = method;
            this.f39102b = method2;
        }

        @Override // p167lb.AbstractC2637p
        public String a() {
            return h1.d(this.f39101a);
        }

        public final Method b() {
            return this.f39101a;
        }

        public final Method c() {
            return this.f39102b;
        }
    }

    /* JADX INFO: renamed from: lb.p$c */
    public static final class c extends AbstractC2637p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z f39103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o f39104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Ob.a.d f39105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Nb.d f39106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final h f39107e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f39108f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Z z10, o oVar, Ob.a.d dVar, Nb.d dVar2, h hVar) {
            String str;
            super(null);
            n.g(z10, "descriptor");
            n.g(oVar, "proto");
            n.g(dVar, "signature");
            n.g(dVar2, "nameResolver");
            n.g(hVar, "typeTable");
            this.f39103a = z10;
            this.f39104b = oVar;
            this.f39105c = dVar;
            this.f39106d = dVar2;
            this.f39107e = hVar;
            if (dVar.G()) {
                str = dVar2.getString(dVar.B().x()) + dVar2.getString(dVar.B().w());
            } else {
                Pb.d.a aVarD = Pb.h.d(Pb.h.f12919a, oVar, dVar2, hVar, false, 8, null);
                if (aVarD == null) {
                    throw new Y0("No field signature for property: " + z10);
                }
                String strB = aVarD.b();
                str = H.b(strB) + c() + "()" + aVarD.c();
            }
            this.f39108f = str;
        }

        private final String c() {
            String string;
            InterfaceC2939m interfaceC2939mB = this.f39103a.b();
            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (n.c(this.f39103a.g(), AbstractC2945t.f42551d) && (interfaceC2939mB instanceof C2450m)) {
                Lb.c cVarL1 = ((C2450m) interfaceC2939mB).l1();
                i.f fVar = Ob.a.f12411i;
                n.f(fVar, "classModuleName");
                Integer num = (Integer) f.a(cVarL1, fVar);
                if (num == null || (string = this.f39106d.getString(num.intValue())) == null) {
                    string = "main";
                }
                return '$' + g.b(string);
            }
            if (!n.c(this.f39103a.g(), AbstractC2945t.f42548a) || !(interfaceC2939mB instanceof N)) {
                return "";
            }
            Z z10 = this.f39103a;
            n.e(z10, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            InterfaceC2455s interfaceC2455sP = ((p098gc.N) z10).P();
            if (!(interfaceC2455sP instanceof r)) {
                return "";
            }
            r rVar = (r) interfaceC2455sP;
            if (rVar.f() == null) {
                return "";
            }
            return '$' + rVar.h().f();
        }

        @Override // p167lb.AbstractC2637p
        public String a() {
            return this.f39108f;
        }

        public final Z b() {
            return this.f39103a;
        }

        public final Nb.d d() {
            return this.f39106d;
        }

        public final o e() {
            return this.f39104b;
        }

        public final Ob.a.d f() {
            return this.f39105c;
        }

        public final h g() {
            return this.f39107e;
        }
    }

    /* JADX INFO: renamed from: lb.p$d */
    public static final class d extends AbstractC2637p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC2633n.e f39109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC2633n.e f39110b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC2633n.e eVar, AbstractC2633n.e eVar2) {
            super(null);
            n.g(eVar, "getterSignature");
            this.f39109a = eVar;
            this.f39110b = eVar2;
        }

        @Override // p167lb.AbstractC2637p
        public String a() {
            return this.f39109a.a();
        }

        public final AbstractC2633n.e b() {
            return this.f39109a;
        }

        public final AbstractC2633n.e c() {
            return this.f39110b;
        }
    }

    public /* synthetic */ AbstractC2637p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String a();

    private AbstractC2637p() {
    }
}
