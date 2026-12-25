package p167lb;

import Ma.j;
import Ma.m;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.n;
import p026bb.o;
import p026bb.x;
import p125ib.e;
import p125ib.k;
import p125ib.p;
import p126ic.B0;
import p126ic.J0;
import p126ic.N0;
import p126ic.S;
import p153kb.b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.l0;
import p251rb.m0;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final /* synthetic */ k[] f38983u = {E.j(new x(U0.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0)), E.j(new x(U0.class, "arguments", "getArguments()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final S f38984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a1.a f38985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a1.a f38986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a1.a f38987t;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38988a;

        static {
            int[] iArr = new int[N0.values().length];
            try {
                iArr[N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38988a = iArr;
        }
    }

    public U0(S s10, p012ab.a aVar) {
        n.g(s10, "type");
        this.f38984q = s10;
        a1.a aVarB = null;
        a1.a aVar2 = aVar instanceof a1.a ? (a1.a) aVar : null;
        if (aVar2 != null) {
            aVarB = aVar2;
        } else if (aVar != null) {
            aVarB = a1.b(aVar);
        }
        this.f38985r = aVarB;
        this.f38986s = a1.b(new Q0(this));
        this.f38987t = a1.b(new R0(this, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e B(U0 u10) {
        return u10.D(u10.f38984q);
    }

    private final e D(S s10) {
        S type;
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (!(interfaceC2934hR instanceof InterfaceC2931e)) {
            if (interfaceC2934hR instanceof m0) {
                return new W0(null, (m0) interfaceC2934hR);
            }
            if (!(interfaceC2934hR instanceof l0)) {
                return null;
            }
            throw new Ma.o("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class clsQ = j1.q((InterfaceC2931e) interfaceC2934hR);
        if (clsQ == null) {
            return null;
        }
        if (!clsQ.isArray()) {
            if (J0.l(s10)) {
                return new X(clsQ);
            }
            Class clsI = AbstractC3126f.i(clsQ);
            if (clsI != null) {
                clsQ = clsI;
            }
            return new X(clsQ);
        }
        B0 b10 = (B0) AbstractC1199u.K0(s10.S0());
        if (b10 == null || (type = b10.getType()) == null) {
            return new X(clsQ);
        }
        e eVarD = D(type);
        if (eVarD != null) {
            return new X(j1.f(Za.a.b(b.a(eVarD))));
        }
        throw new Y0("Cannot determine classifier for array element type: " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(U0 u10, p012ab.a aVar) {
        p pVarD;
        List listS0 = u10.f38984q.S0();
        if (listS0.isEmpty()) {
            return AbstractC1199u.l();
        }
        Lazy lazyA = j.a(m.PUBLICATION, new S0(u10));
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listS0, 10));
        int i10 = 0;
        for (Object obj : listS0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            B0 b10 = (B0) obj;
            if (b10.a()) {
                pVarD = p.f37749c.c();
            } else {
                S type = b10.getType();
                n.f(type, "getType(...)");
                U0 u11 = new U0(type, aVar == null ? null : new T0(u10, i10, lazyA));
                int i12 = a.f38988a[b10.b().ordinal()];
                if (i12 == 1) {
                    pVarD = p.f37749c.d(u11);
                } else if (i12 == 2) {
                    pVarD = p.f37749c.a(u11);
                } else {
                    if (i12 != 3) {
                        throw new Ma.n();
                    }
                    pVarD = p.f37749c.b(u11);
                }
            }
            arrayList.add(pVarD);
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(U0 u10) {
        Type typeK = u10.k();
        n.d(typeK);
        return AbstractC3126f.h(typeK);
    }

    private static final List v(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type w(U0 u10, int i10, Lazy lazy) {
        Type typeK = u10.k();
        if (typeK instanceof Class) {
            Class cls = (Class) typeK;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            n.d(componentType);
            return componentType;
        }
        if (typeK instanceof GenericArrayType) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeK).getGenericComponentType();
                n.d(genericComponentType);
                return genericComponentType;
            }
            throw new Y0("Array type has been queried for a non-0th argument: " + u10);
        }
        if (!(typeK instanceof ParameterizedType)) {
            throw new Y0("Non-generic type has been queried for arguments: " + u10);
        }
        Type type = (Type) v(lazy).get(i10);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        n.f(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) AbstractC1193n.S(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            n.f(upperBounds, "getUpperBounds(...)");
            type2 = (Type) AbstractC1193n.R(upperBounds);
        }
        n.d(type2);
        return type2;
    }

    public final S E() {
        return this.f38984q;
    }

    @Override // p125ib.n
    public e d() {
        return (e) this.f38986s.b(this, f38983u[0]);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u10 = (U0) obj;
        return n.c(this.f38984q, u10.f38984q) && n.c(d(), u10.d()) && n.c(n(), u10.n());
    }

    @Override // p125ib.n
    public boolean f() {
        return this.f38984q.V0();
    }

    @Override // p125ib.b
    public List getAnnotations() {
        return j1.e(this.f38984q);
    }

    public int hashCode() {
        int iHashCode = this.f38984q.hashCode() * 31;
        e eVarD = d();
        return ((iHashCode + (eVarD != null ? eVarD.hashCode() : 0)) * 31) + n().hashCode();
    }

    @Override // p026bb.o
    public Type k() {
        a1.a aVar = this.f38985r;
        if (aVar != null) {
            return (Type) aVar.invoke();
        }
        return null;
    }

    @Override // p125ib.n
    public List n() {
        Object objB = this.f38987t.b(this, f38983u[1]);
        n.f(objB, "getValue(...)");
        return (List) objB;
    }

    public String toString() {
        return e1.f39048a.l(this.f38984q);
    }

    public /* synthetic */ U0(S s10, p012ab.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(s10, (i10 & 2) != 0 ? null : aVar);
    }
}
