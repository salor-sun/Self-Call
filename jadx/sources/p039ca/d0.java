package p039ca;

import Ma.D;
import Ma.v;
import Na.O;
import T9.t;
import T9.z;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfFour;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.ValueOrUndefined;
import expo.modules.kotlin.views.u;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import p026bb.E;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f27875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f27876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f27877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f27878d;

    public static final class a extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27879a;

        public a(ExpectedType expectedType) {
            this.f27879a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27879a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (Integer) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) {
            p026bb.n.g(dynamic, "value");
            return Integer.valueOf((int) dynamic.asDouble());
        }
    }

    public static final class b extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27880a;

        public b(ExpectedType expectedType) {
            this.f27880a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27880a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (Long) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) {
            p026bb.n.g(dynamic, "value");
            return Long.valueOf((long) dynamic.asDouble());
        }
    }

    public static final class c extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27881a;

        public c(ExpectedType expectedType) {
            this.f27881a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27881a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (Double) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) {
            p026bb.n.g(dynamic, "value");
            return Double.valueOf(dynamic.asDouble());
        }
    }

    public static final class d extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27882a;

        public d(ExpectedType expectedType) {
            this.f27882a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27882a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (Float) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) {
            p026bb.n.g(dynamic, "value");
            return Float.valueOf((float) dynamic.asDouble());
        }
    }

    public static final class e extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27883a;

        public e(ExpectedType expectedType) {
            this.f27883a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27883a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (Boolean) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) {
            p026bb.n.g(dynamic, "value");
            return Boolean.valueOf(dynamic.asBoolean());
        }
    }

    public static final class f extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27884a;

        public f(ExpectedType expectedType) {
            this.f27884a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27884a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (String) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            String strAsString = dynamic.asString();
            if (strAsString != null) {
                return strAsString;
            }
            throw new DynamicCastException(E.b(String.class));
        }
    }

    public static final class g extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27885a;

        public g(ExpectedType expectedType) {
            this.f27885a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27885a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (ReadableArray) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray != null) {
                return readableArrayAsArray;
            }
            throw new DynamicCastException(E.b(ReadableArray.class));
        }
    }

    public static final class h extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27886a;

        public h(ExpectedType expectedType) {
            this.f27886a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27886a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (ReadableMap) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableMap readableMapAsMap = dynamic.asMap();
            if (readableMapAsMap != null) {
                return readableMapAsMap;
            }
            throw new DynamicCastException(E.b(ReadableMap.class));
        }
    }

    public static final class i extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27887a;

        public i(ExpectedType expectedType) {
            this.f27887a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27887a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws z {
            p026bb.n.g(dynamic, "value");
            throw new z(E.b(Object.class));
        }
    }

    public static final class j extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27888a;

        public j(ExpectedType expectedType) {
            this.f27888a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27888a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws z {
            p026bb.n.g(dynamic, "value");
            throw new z(E.b(Object.class));
        }
    }

    public static final class k extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27889a;

        public k(ExpectedType expectedType) {
            this.f27889a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27889a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (int[]) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(E.b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            int[] iArr = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr[i10] = readableArrayAsArray.getInt(i10);
            }
            return iArr;
        }
    }

    public static final class l extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27890a;

        public l(ExpectedType expectedType) {
            this.f27890a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27890a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (long[]) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(E.b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                jArr[i10] = (long) readableArrayAsArray.getDouble(i10);
            }
            return jArr;
        }
    }

    public static final class m extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27891a;

        public m(ExpectedType expectedType) {
            this.f27891a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27891a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (double[]) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(E.b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            double[] dArr = new double[size];
            for (int i10 = 0; i10 < size; i10++) {
                dArr[i10] = readableArrayAsArray.getDouble(i10);
            }
            return dArr;
        }
    }

    public static final class n extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27892a;

        public n(ExpectedType expectedType) {
            this.f27892a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27892a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (float[]) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(E.b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            float[] fArr = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                fArr[i10] = (float) readableArrayAsArray.getDouble(i10);
            }
            return fArr;
        }
    }

    public static final class o extends AbstractC1988x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExpectedType f27893a;

        public o(ExpectedType expectedType) {
            this.f27893a = expectedType;
        }

        @Override // expo.modules.kotlin.types.b
        public ExpectedType c() {
            return this.f27893a;
        }

        @Override // p039ca.AbstractC1988x
        public Object e(Object obj, L9.c cVar, boolean z10) {
            p026bb.n.g(obj, "value");
            return (boolean[]) obj;
        }

        @Override // p039ca.AbstractC1988x
        public Object f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
            p026bb.n.g(dynamic, "value");
            ReadableArray readableArrayAsArray = dynamic.asArray();
            if (readableArrayAsArray == null) {
                throw new DynamicCastException(E.b(ReadableArray.class));
            }
            int size = readableArrayAsArray.size();
            boolean[] zArr = new boolean[size];
            for (int i10 = 0; i10 < size; i10++) {
                zArr[i10] = readableArrayAsArray.getBoolean(i10);
            }
            return zArr;
        }
    }

    static {
        d0 d0Var = new d0();
        f27875a = d0Var;
        f27876b = d0Var.b();
        f27877c = d0Var.c();
        f27878d = new LinkedHashMap();
    }

    private d0() {
    }

    private final Map b() {
        a aVar = new a(new ExpectedType(V9.a.f17992u));
        b bVar = new b(new ExpectedType(V9.a.f17993v));
        c cVar = new c(new ExpectedType(V9.a.f17991t));
        d dVar = new d(new ExpectedType(V9.a.f17994w));
        e eVar = new e(new ExpectedType(V9.a.f17995x));
        Map mapL = O.l(v.a(E.b(Integer.TYPE), aVar), v.a(E.b(Integer.class), aVar), v.a(E.b(Long.TYPE), bVar), v.a(E.b(Long.class), bVar), v.a(E.b(Double.TYPE), cVar), v.a(E.b(Double.class), cVar), v.a(E.b(Float.TYPE), dVar), v.a(E.b(Float.class), dVar), v.a(E.b(Boolean.TYPE), eVar), v.a(E.b(Boolean.class), eVar), v.a(E.b(String.class), new f(new ExpectedType(V9.a.f17996y))), v.a(E.b(ReadableArray.class), new g(new ExpectedType(V9.a.f17974B))), v.a(E.b(ReadableMap.class), new h(new ExpectedType(V9.a.f17975C))), v.a(E.b(byte[].class), new C1975j()), v.a(E.b(JavaScriptValue.class), new i(new ExpectedType(V9.a.f17973A))), v.a(E.b(JavaScriptObject.class), new j(new ExpectedType(V9.a.f17997z))), v.a(E.b(p025ba.h.class), new L()), v.a(E.b(p025ba.f.class), new J()), v.a(E.b(p025ba.g.class), new K()), v.a(E.b(p025ba.n.class), new i0()), v.a(E.b(p025ba.o.class), new j0()), v.a(E.b(p025ba.l.class), new g0()), v.a(E.b(p025ba.m.class), new h0()), v.a(E.b(p025ba.c.class), new G()), v.a(E.b(p025ba.d.class), new H()), v.a(E.b(p025ba.a.class), new C1973h()), v.a(E.b(p025ba.b.class), new C1974i()), v.a(E.b(p025ba.j.class), new f0()), v.a(E.b(URL.class), new p082fa.b()), v.a(E.b(Uri.class), new p082fa.c()), v.a(E.b(URI.class), new p082fa.a()), v.a(E.b(File.class), new p068ea.a()), v.a(E.b(p322wc.a.class), new C1987w()), v.a(E.b(Object.class), new C1968c()), v.a(E.b(D.class), new l0()), v.a(E.b(p038c9.b.class), new W()));
        return Build.VERSION.SDK_INT >= 26 ? O.o(mapL, O.l(v.a(E.b(b0.a()), new p068ea.b()), v.a(E.b(Color.class), new C1977l()), v.a(E.b(c0.a()), new C1985u()))) : mapL;
    }

    private final Map c() {
        p125ib.d dVarB = E.b(int[].class);
        ExpectedType.Companion companion = ExpectedType.INSTANCE;
        return O.l(v.a(dVarB, new k(companion.e(V9.a.f17992u))), v.a(E.b(long[].class), new l(companion.e(V9.a.f17993v))), v.a(E.b(double[].class), new m(companion.e(V9.a.f17991t))), v.a(E.b(float[].class), new n(companion.e(V9.a.f17994w))), v.a(E.b(boolean[].class), new o(companion.e(V9.a.f17995x))));
    }

    private final expo.modules.kotlin.types.b d(p125ib.n nVar) {
        return (expo.modules.kotlin.types.b) f27876b.get(nVar.d());
    }

    private final expo.modules.kotlin.types.b e(p125ib.n nVar) {
        return (expo.modules.kotlin.types.b) f27877c.get(nVar.d());
    }

    private final expo.modules.kotlin.types.b f(p125ib.n nVar, Class cls) {
        if (!Either.class.isAssignableFrom(cls)) {
            return null;
        }
        if (EitherOfFour.class.isAssignableFrom(cls)) {
            return new C1989y(this, nVar);
        }
        return EitherOfThree.class.isAssignableFrom(cls) ? new C1990z(this, nVar) : new A(this, nVar);
    }

    @Override // p039ca.a0
    public expo.modules.kotlin.types.b a(p125ib.n nVar) throws t {
        p026bb.n.g(nVar, "type");
        expo.modules.kotlin.types.b bVarG = g(nVar);
        return nVar.f() ? new U(bVarG) : bVarG;
    }

    public final expo.modules.kotlin.types.b g(p125ib.n nVar) throws t {
        p026bb.n.g(nVar, "type");
        expo.modules.kotlin.types.b bVarD = d(nVar);
        if (bVarD != null) {
            return bVarD;
        }
        p125ib.e eVarD = nVar.d();
        p125ib.d dVar = eVarD instanceof p125ib.d ? (p125ib.d) eVarD : null;
        if (dVar == null) {
            throw new t(nVar);
        }
        Class clsB = Za.a.b(dVar);
        if (clsB.isArray() || Object[].class.isAssignableFrom(clsB)) {
            if (!AbstractC1971f.a(nVar, clsB)) {
                return new C1970e(this, nVar);
            }
            expo.modules.kotlin.types.b bVarE = e(nVar);
            if (bVarE != null) {
                return bVarE;
            }
            throw new t(nVar);
        }
        if (List.class.isAssignableFrom(clsB)) {
            return new Q(this, nVar);
        }
        if (Map.class.isAssignableFrom(clsB)) {
            return new S(this, nVar);
        }
        if (Pair.class.isAssignableFrom(clsB)) {
            return new V(this, nVar);
        }
        if (Set.class.isAssignableFrom(clsB)) {
            return new Z(this, nVar);
        }
        if (clsB.isEnum()) {
            return new E(dVar);
        }
        Map map = f27878d;
        expo.modules.kotlin.types.b bVar = (expo.modules.kotlin.types.b) map.get(nVar);
        if (bVar != null) {
            return bVar;
        }
        if (Z9.c.class.isAssignableFrom(clsB)) {
            Z9.e eVar = new Z9.e(this, nVar);
            map.put(nVar, eVar);
            return eVar;
        }
        if (View.class.isAssignableFrom(clsB)) {
            return new u(nVar);
        }
        if (SharedRef.class.isAssignableFrom(clsB)) {
            return new p011aa.i(nVar);
        }
        if (SharedObject.class.isAssignableFrom(clsB)) {
            return new p011aa.f(nVar);
        }
        if (JavaScriptFunction.class.isAssignableFrom(clsB)) {
            return new O(nVar);
        }
        if (ValueOrUndefined.class.isAssignableFrom(clsB)) {
            return new expo.modules.kotlin.types.d(this, nVar);
        }
        expo.modules.kotlin.types.b bVarF = f(nVar, clsB);
        if (bVarF != null) {
            return bVarF;
        }
        throw new t(nVar);
    }
}
