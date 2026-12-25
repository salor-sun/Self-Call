package Tb;

import Na.X;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1945c;
import p126ic.S;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements w {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f16927Z = {p026bb.E.d(new p026bb.r(z.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0)), p026bb.E.d(new p026bb.r(z.class, "withDefinedIn", "getWithDefinedIn()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "modifiers", "getModifiers()Ljava/util/Set;", 0)), p026bb.E.d(new p026bb.r(z.class, "startFromName", "getStartFromName()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "debugMode", "getDebugMode()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "verbose", "getVerbose()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "unitReturnType", "getUnitReturnType()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "withoutReturnType", "getWithoutReturnType()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "enhancedTypes", "getEnhancedTypes()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0)), p026bb.E.d(new p026bb.r(z.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0)), p026bb.E.d(new p026bb.r(z.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0)), p026bb.E.d(new p026bb.r(z.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0)), p026bb.E.d(new p026bb.r(z.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0)), p026bb.E.d(new p026bb.r(z.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0)), p026bb.E.d(new p026bb.r(z.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0)), p026bb.E.d(new p026bb.r(z.class, "receiverAfterName", "getReceiverAfterName()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0)), p026bb.E.d(new p026bb.r(z.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0)), p026bb.E.d(new p026bb.r(z.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0)), p026bb.E.d(new p026bb.r(z.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0)), p026bb.E.d(new p026bb.r(z.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0)), p026bb.E.d(new p026bb.r(z.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0)), p026bb.E.d(new p026bb.r(z.class, "informativeErrorType", "getInformativeErrorType()Z", 0))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p069eb.d f16928A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p069eb.d f16929B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p069eb.d f16930C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p069eb.d f16931D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p069eb.d f16932E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final p069eb.d f16933F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final p069eb.d f16934G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final p069eb.d f16935H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final p069eb.d f16936I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p069eb.d f16937J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p069eb.d f16938K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final p069eb.d f16939L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final p069eb.d f16940M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final p069eb.d f16941N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final p069eb.d f16942O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final p069eb.d f16943P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final p069eb.d f16944Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final p069eb.d f16945R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final p069eb.d f16946S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final p069eb.d f16947T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final p069eb.d f16948U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final p069eb.d f16949V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final p069eb.d f16950W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final p069eb.d f16951X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final p069eb.d f16952Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p069eb.d f16954b = r0(InterfaceC1466b.c.f16867a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p069eb.d f16955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p069eb.d f16956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p069eb.d f16957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p069eb.d f16958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p069eb.d f16959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p069eb.d f16960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p069eb.d f16961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p069eb.d f16962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p069eb.d f16963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p069eb.d f16964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p069eb.d f16965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p069eb.d f16966n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p069eb.d f16967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p069eb.d f16968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p069eb.d f16969q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p069eb.d f16970r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p069eb.d f16971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p069eb.d f16972t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p069eb.d f16973u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p069eb.d f16974v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p069eb.d f16975w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p069eb.d f16976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p069eb.d f16977y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p069eb.d f16978z;

    public static final class a extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f16979b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, z zVar) {
            super(obj);
            this.f16979b = zVar;
        }

        @Override // p069eb.b
        protected boolean d(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            if (this.f16979b.p0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    public z() {
        Boolean bool = Boolean.TRUE;
        this.f16955c = r0(bool);
        this.f16956d = r0(bool);
        this.f16957e = r0(v.f16916s);
        Boolean bool2 = Boolean.FALSE;
        this.f16958f = r0(bool2);
        this.f16959g = r0(bool2);
        this.f16960h = r0(bool2);
        this.f16961i = r0(bool2);
        this.f16962j = r0(bool2);
        this.f16963k = r0(bool);
        this.f16964l = r0(bool2);
        this.f16965m = r0(bool2);
        this.f16966n = r0(bool2);
        this.f16967o = r0(bool);
        this.f16968p = r0(bool);
        this.f16969q = r0(bool2);
        this.f16970r = r0(bool2);
        this.f16971s = r0(bool2);
        this.f16972t = r0(bool2);
        this.f16973u = r0(bool2);
        this.f16974v = r0(null);
        this.f16975w = r0(bool2);
        this.f16976x = r0(bool2);
        this.f16977y = r0(x.f16925q);
        this.f16978z = r0(y.f16926q);
        this.f16928A = r0(bool);
        this.f16929B = r0(C.RENDER_OPEN);
        this.f16930C = r0(n.b.a.f16892a);
        this.f16931D = r0(F.PLAIN);
        this.f16932E = r0(D.ALL);
        this.f16933F = r0(bool2);
        this.f16934G = r0(bool2);
        this.f16935H = r0(E.DEBUG);
        this.f16936I = r0(bool2);
        this.f16937J = r0(bool2);
        this.f16938K = r0(X.d());
        this.f16939L = r0(A.f16836a.a());
        this.f16940M = r0(null);
        this.f16941N = r0(EnumC1465a.NO_ARGUMENTS);
        this.f16942O = r0(bool2);
        this.f16943P = r0(bool);
        this.f16944Q = r0(bool);
        this.f16945R = r0(bool2);
        this.f16946S = r0(bool2);
        this.f16947T = r0(bool);
        this.f16948U = r0(bool);
        this.f16949V = r0(bool2);
        this.f16950W = r0(bool2);
        this.f16951X = r0(bool2);
        this.f16952Y = r0(bool);
    }

    private final p069eb.d r0(Object obj) {
        p069eb.a aVar = p069eb.a.f34637a;
        return new a(obj, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S s0(S s10) {
        p026bb.n.g(s10, "it");
        return s10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(t0 t0Var) {
        p026bb.n.g(t0Var, "it");
        return "...";
    }

    public Function1 A() {
        return (Function1) this.f16978z.a(this, f16927Z[24]);
    }

    public boolean B() {
        return ((Boolean) this.f16937J.a(this, f16927Z[34])).booleanValue();
    }

    public Set C() {
        return (Set) this.f16938K.a(this, f16927Z[35]);
    }

    public boolean D() {
        return ((Boolean) this.f16947T.a(this, f16927Z[44])).booleanValue();
    }

    public boolean E() {
        return w.a.a(this);
    }

    public boolean F() {
        return w.a.b(this);
    }

    public boolean G() {
        return ((Boolean) this.f16973u.a(this, f16927Z[19])).booleanValue();
    }

    public boolean H() {
        return ((Boolean) this.f16952Y.a(this, f16927Z[49])).booleanValue();
    }

    public Set I() {
        return (Set) this.f16957e.a(this, f16927Z[3]);
    }

    public boolean J() {
        return ((Boolean) this.f16966n.a(this, f16927Z[12])).booleanValue();
    }

    public C K() {
        return (C) this.f16929B.a(this, f16927Z[26]);
    }

    public D L() {
        return (D) this.f16932E.a(this, f16927Z[29]);
    }

    public boolean M() {
        return ((Boolean) this.f16948U.a(this, f16927Z[45])).booleanValue();
    }

    public boolean N() {
        return ((Boolean) this.f16950W.a(this, f16927Z[47])).booleanValue();
    }

    public E O() {
        return (E) this.f16935H.a(this, f16927Z[32]);
    }

    public Function1 P() {
        return (Function1) this.f16974v.a(this, f16927Z[20]);
    }

    public boolean Q() {
        return ((Boolean) this.f16933F.a(this, f16927Z[30])).booleanValue();
    }

    public boolean R() {
        return ((Boolean) this.f16946S.a(this, f16927Z[43])).booleanValue();
    }

    public boolean S() {
        return ((Boolean) this.f16934G.a(this, f16927Z[31])).booleanValue();
    }

    public boolean T() {
        return ((Boolean) this.f16969q.a(this, f16927Z[15])).booleanValue();
    }

    public boolean U() {
        return ((Boolean) this.f16943P.a(this, f16927Z[40])).booleanValue();
    }

    public boolean V() {
        return ((Boolean) this.f16936I.a(this, f16927Z[33])).booleanValue();
    }

    public boolean W() {
        return ((Boolean) this.f16968p.a(this, f16927Z[14])).booleanValue();
    }

    public boolean X() {
        return ((Boolean) this.f16967o.a(this, f16927Z[13])).booleanValue();
    }

    public boolean Y() {
        return ((Boolean) this.f16970r.a(this, f16927Z[16])).booleanValue();
    }

    public boolean Z() {
        return ((Boolean) this.f16945R.a(this, f16927Z[42])).booleanValue();
    }

    @Override // Tb.w
    public void a(boolean z10) {
        this.f16958f.b(this, f16927Z[4], Boolean.valueOf(z10));
    }

    public boolean a0() {
        return ((Boolean) this.f16944Q.a(this, f16927Z[41])).booleanValue();
    }

    @Override // Tb.w
    public void b(boolean z10) {
        this.f16955c.b(this, f16927Z[1], Boolean.valueOf(z10));
    }

    public boolean b0() {
        return ((Boolean) this.f16928A.a(this, f16927Z[25])).booleanValue();
    }

    @Override // Tb.w
    public boolean c() {
        return ((Boolean) this.f16965m.a(this, f16927Z[11])).booleanValue();
    }

    public boolean c0() {
        return ((Boolean) this.f16959g.a(this, f16927Z[5])).booleanValue();
    }

    @Override // Tb.w
    public void d(boolean z10) {
        this.f16976x.b(this, f16927Z[22], Boolean.valueOf(z10));
    }

    public boolean d0() {
        return ((Boolean) this.f16958f.a(this, f16927Z[4])).booleanValue();
    }

    @Override // Tb.w
    public void e(boolean z10) {
        this.f16933F.b(this, f16927Z[30], Boolean.valueOf(z10));
    }

    public F e0() {
        return (F) this.f16931D.a(this, f16927Z[28]);
    }

    @Override // Tb.w
    public Set f() {
        return (Set) this.f16939L.a(this, f16927Z[36]);
    }

    public Function1 f0() {
        return (Function1) this.f16977y.a(this, f16927Z[23]);
    }

    @Override // Tb.w
    public boolean g() {
        return ((Boolean) this.f16960h.a(this, f16927Z[6])).booleanValue();
    }

    public boolean g0() {
        return ((Boolean) this.f16972t.a(this, f16927Z[18])).booleanValue();
    }

    @Override // Tb.w
    public EnumC1465a h() {
        return (EnumC1465a) this.f16941N.a(this, f16927Z[38]);
    }

    public boolean h0() {
        return ((Boolean) this.f16963k.a(this, f16927Z[9])).booleanValue();
    }

    @Override // Tb.w
    public void i(Set set) {
        p026bb.n.g(set, "<set-?>");
        this.f16939L.b(this, f16927Z[36], set);
    }

    public n.b i0() {
        return (n.b) this.f16930C.a(this, f16927Z[27]);
    }

    @Override // Tb.w
    public void j(F f10) {
        p026bb.n.g(f10, "<set-?>");
        this.f16931D.b(this, f16927Z[28], f10);
    }

    public boolean j0() {
        return ((Boolean) this.f16962j.a(this, f16927Z[8])).booleanValue();
    }

    @Override // Tb.w
    public void k(Set set) {
        p026bb.n.g(set, "<set-?>");
        this.f16957e.b(this, f16927Z[3], set);
    }

    public boolean k0() {
        return ((Boolean) this.f16955c.a(this, f16927Z[1])).booleanValue();
    }

    @Override // Tb.w
    public void l(InterfaceC1466b interfaceC1466b) {
        p026bb.n.g(interfaceC1466b, "<set-?>");
        this.f16954b.b(this, f16927Z[0], interfaceC1466b);
    }

    public boolean l0() {
        return ((Boolean) this.f16956d.a(this, f16927Z[2])).booleanValue();
    }

    @Override // Tb.w
    public void m(boolean z10) {
        this.f16960h.b(this, f16927Z[6], Boolean.valueOf(z10));
    }

    public boolean m0() {
        return ((Boolean) this.f16964l.a(this, f16927Z[10])).booleanValue();
    }

    @Override // Tb.w
    public void n(boolean z10) {
        this.f16934G.b(this, f16927Z[31], Boolean.valueOf(z10));
    }

    public boolean n0() {
        return ((Boolean) this.f16976x.a(this, f16927Z[22])).booleanValue();
    }

    @Override // Tb.w
    public void o(D d10) {
        p026bb.n.g(d10, "<set-?>");
        this.f16932E.b(this, f16927Z[29], d10);
    }

    public boolean o0() {
        return ((Boolean) this.f16975w.a(this, f16927Z[21])).booleanValue();
    }

    @Override // Tb.w
    public void p(boolean z10) {
        this.f16975w.b(this, f16927Z[21], Boolean.valueOf(z10));
    }

    public final boolean p0() {
        return this.f16953a;
    }

    public final void q0() {
        this.f16953a = true;
    }

    public final z s() {
        z zVar = new z();
        Iterator itA = AbstractC1945c.a(z.class.getDeclaredFields());
        while (itA.hasNext()) {
            Field field = (Field) itA.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                p069eb.b bVar = obj instanceof p069eb.b ? (p069eb.b) obj : null;
                if (bVar != null) {
                    String name = field.getName();
                    p026bb.n.f(name, "getName(...)");
                    p308vc.q.N(name, "is", false, 2, null);
                    p125ib.d dVarB = p026bb.E.b(z.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    String name3 = field.getName();
                    p026bb.n.f(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        p026bb.n.f(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    field.set(zVar, zVar.r0(bVar.a(this, new p026bb.x(dVarB, name2, sb2.toString()))));
                }
            }
        }
        return zVar;
    }

    public boolean u() {
        return ((Boolean) this.f16971s.a(this, f16927Z[17])).booleanValue();
    }

    public boolean v() {
        return ((Boolean) this.f16942O.a(this, f16927Z[39])).booleanValue();
    }

    public Function1 w() {
        return (Function1) this.f16940M.a(this, f16927Z[37]);
    }

    public boolean x() {
        return ((Boolean) this.f16951X.a(this, f16927Z[48])).booleanValue();
    }

    public boolean y() {
        return ((Boolean) this.f16961i.a(this, f16927Z[7])).booleanValue();
    }

    public InterfaceC1466b z() {
        return (InterfaceC1466b) this.f16954b.a(this, f16927Z[0]);
    }
}
