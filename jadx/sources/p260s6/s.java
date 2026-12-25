package p260s6;

import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2120q;
import com.facebook.react.uimanager.J;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f42955e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f42956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f42957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f42958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f42959d;

    public static final class a {

        /* JADX INFO: renamed from: s6.s$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0573a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f42960a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.String.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f42960a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x008f  */
        public final m a(ReadableMap readableMap, Context context) {
            b c0574b;
            c cVar;
            ArrayList arrayList;
            A a10;
            A a11;
            A a12;
            A a13;
            ReadableMap map;
            String string;
            n.g(readableMap, "gradientMap");
            n.g(context, "context");
            ReadableMap readableMap2 = readableMap.hasKey("shape") ? readableMap : null;
            d dVarA = (readableMap2 == null || (string = readableMap2.getString("shape")) == null) ? null : d.f42976q.a(string);
            ReadableMap readableMap3 = readableMap.hasKey("size") ? readableMap : null;
            if (readableMap3 != null) {
                int i10 = C0573a.f42960a[readableMap3.getType("size").ordinal()];
                if (i10 == 1) {
                    b.c cVarA = b.c.f42964r.a(readableMap3.getString("size"));
                    if (cVarA != null) {
                        c0574b = new b.C0574b(cVarA);
                    } else {
                        c0574b = null;
                    }
                } else if (i10 == 2 && (map = readableMap3.getMap("size")) != null) {
                    if (!map.hasKey("x") || !map.hasKey("y")) {
                        map = null;
                    }
                    if (map != null) {
                        A.a aVar = A.f29918c;
                        A a14 = aVar.a(map.getDynamic("x"));
                        A a15 = aVar.a(map.getDynamic("y"));
                        if (a14 == null || a15 == null) {
                            c0574b = null;
                        } else {
                            c0574b = new b.a(a14, a15);
                        }
                    } else {
                        c0574b = null;
                    }
                } else {
                    c0574b = null;
                }
            } else {
                c0574b = null;
            }
            ReadableMap readableMap4 = readableMap.hasKey("position") ? readableMap : null;
            if (readableMap4 != null) {
                ReadableMap map2 = readableMap4.getMap("position");
                if (map2 == null) {
                    return null;
                }
                if (!map2.hasKey("top")) {
                    if (map2.hasKey("bottom")) {
                        a10 = A.f29918c.a(map2.getDynamic("bottom"));
                        a11 = null;
                    }
                    return null;
                }
                a11 = A.f29918c.a(map2.getDynamic("top"));
                a10 = null;
                if (!map2.hasKey("left")) {
                    if (map2.hasKey("right")) {
                        a12 = A.f29918c.a(map2.getDynamic("right"));
                        a13 = null;
                    }
                    return null;
                }
                a13 = A.f29918c.a(map2.getDynamic("left"));
                a12 = null;
                cVar = new c(a11, a13, a12, a10);
            } else {
                cVar = null;
            }
            if (!readableMap.hasKey("colorStops")) {
                readableMap = null;
            }
            if (readableMap != null) {
                ReadableArray array = readableMap.getArray("colorStops");
                if (array == null) {
                    return null;
                }
                arrayList = new ArrayList(array.size());
                int size = array.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ReadableMap map3 = array.getMap(i11);
                    if (map3 != null) {
                        arrayList.add(new i((!map3.hasKey("color") || map3.isNull("color")) ? null : map3.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map3.getMap("color"), context) : Integer.valueOf(map3.getInt("color")), A.f29918c.a(map3.getDynamic("position"))));
                    }
                }
            } else {
                arrayList = null;
            }
            if (dVarA == null || c0574b == null || cVar == null || arrayList == null) {
                return null;
            }
            return new s(dVarA, c0574b, cVar, arrayList);
        }

        private a() {
        }
    }

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final A f42961a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final A f42962b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(A a10, A a11) {
                super(null);
                n.g(a10, "x");
                n.g(a11, "y");
                this.f42961a = a10;
                this.f42962b = a11;
            }

            public final A a() {
                return this.f42961a;
            }

            public final A b() {
                return this.f42962b;
            }
        }

        /* JADX INFO: renamed from: s6.s$b$b, reason: collision with other inner class name */
        public static final class C0574b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final c f42963a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0574b(c cVar) {
                super(null);
                n.g(cVar, "keyword");
                this.f42963a = cVar;
            }

            public final c a() {
                return this.f42963a;
            }
        }

        public enum c {
            CLOSEST_SIDE("closest-side"),
            FARTHEST_SIDE("farthest-side"),
            CLOSEST_CORNER("closest-corner"),
            FARTHEST_CORNER("farthest-corner");


            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final String f42971q;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f42970x = Ta.a.a(a());

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final a f42964r = new a(null);

            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final c a(String str) {
                    for (c cVar : c.values()) {
                        if (n.c(cVar.f(), str)) {
                            return cVar;
                        }
                    }
                    return null;
                }

                private a() {
                }
            }

            c(String str) {
                this.f42971q = str;
            }

            public final String f() {
                return this.f42971q;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A f42972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final A f42973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final A f42974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final A f42975d;

        public c(A a10, A a11, A a12, A a13) {
            this.f42972a = a10;
            this.f42973b = a11;
            this.f42974c = a12;
            this.f42975d = a13;
        }

        public final A a() {
            return this.f42975d;
        }

        public final A b() {
            return this.f42973b;
        }

        public final A c() {
            return this.f42974c;
        }

        public final A d() {
            return this.f42972a;
        }
    }

    public enum d {
        CIRCLE,
        ELLIPSE;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f42980u = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f42976q = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a(String str) {
                n.g(str, "value");
                if (n.c(str, "circle")) {
                    return d.CIRCLE;
                }
                if (n.c(str, "ellipse")) {
                    return d.ELLIPSE;
                }
                return null;
            }

            private a() {
            }
        }
    }

    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42981a;

        static {
            int[] iArr = new int[b.c.values().length];
            try {
                iArr[b.c.CLOSEST_SIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.FARTHEST_SIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.c.CLOSEST_CORNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.c.FARTHEST_CORNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f42981a = iArr;
        }
    }

    public s(d dVar, b bVar, c cVar, List list) {
        n.g(dVar, "shape");
        n.g(bVar, "size");
        n.g(cVar, "position");
        n.g(list, "colorStops");
        this.f42956a = dVar;
        this.f42957b = bVar;
        this.f42958c = cVar;
        this.f42959d = list;
    }

    private final Pair b(float f10, float f11, float f12) {
        Float fValueOf = Float.valueOf(0.0f);
        if (f12 == 0.0f || Math.abs(f12) > Float.MAX_VALUE) {
            return new Pair(fValueOf, fValueOf);
        }
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11 * f12 * f12));
        return new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt / f12));
    }

    private final Pair c(float f10, float f11, float f12, float f13) {
        b bVar = this.f42957b;
        if (bVar instanceof b.C0574b) {
            b.c cVarA = ((b.C0574b) bVar).a();
            int i10 = e.f42981a[cVarA.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return e(f10, f11, f12, f13, cVarA);
            }
            if (i10 == 3 || i10 == 4) {
                return d(f10, f11, f12, f13, cVarA);
            }
            throw new Ma.n();
        }
        if (!(bVar instanceof b.a)) {
            return d(f10, f11, f12, f13, b.c.FARTHEST_CORNER);
        }
        B bA = ((b.a) bVar).a().a();
        B b10 = B.PERCENT;
        float fB = bA == b10 ? ((b.a) this.f42957b).a().b(f12) : J.f29976a.b(((b.a) this.f42957b).a().b(f12));
        float fB2 = ((b.a) this.f42957b).b().a() == b10 ? ((b.a) this.f42957b).b().b(f13) : J.f29976a.b(((b.a) this.f42957b).b().b(f13));
        if (this.f42956a != d.CIRCLE) {
            return new Pair(Float.valueOf(fB), Float.valueOf(fB2));
        }
        float fMax = Math.max(fB, fB2);
        return new Pair(Float.valueOf(fMax), Float.valueOf(fMax));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a4  */
    private final Pair d(float f10, float f11, float f12, float f13, b.c cVar) {
        Float fValueOf = Float.valueOf(0.0f);
        Pair[] pairArr = {new Pair(fValueOf, fValueOf), new Pair(Float.valueOf(f12), fValueOf), new Pair(Float.valueOf(f12), Float.valueOf(f13)), new Pair(fValueOf, Float.valueOf(f13))};
        int i10 = 0;
        double d10 = 2;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(f10 - ((Number) pairArr[0].c()).floatValue(), d10)) + ((float) Math.pow(f11 - ((Number) pairArr[0].d()).floatValue(), d10)));
        boolean z10 = cVar == b.c.CLOSEST_CORNER;
        for (int i11 = 1; i11 < 4; i11++) {
            float fSqrt2 = (float) Math.sqrt(((float) Math.pow(f10 - ((Number) pairArr[i11].c()).floatValue(), d10)) + ((float) Math.pow(f11 - ((Number) pairArr[i11].d()).floatValue(), d10)));
            if (z10) {
                if (fSqrt2 < fSqrt) {
                    fSqrt = fSqrt2;
                    i10 = i11;
                }
            } else if (fSqrt2 > fSqrt) {
                fSqrt = fSqrt2;
                i10 = i11;
            }
        }
        if (this.f42956a == d.CIRCLE) {
            return new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt));
        }
        Pair pairE = e(f10, f11, f12, f13, z10 ? b.c.CLOSEST_SIDE : b.c.FARTHEST_SIDE);
        return b(((Number) pairArr[i10].c()).floatValue() - f10, ((Number) pairArr[i10].d()).floatValue() - f11, ((Number) pairE.c()).floatValue() / ((Number) pairE.d()).floatValue());
    }

    private final Pair e(float f10, float f11, float f12, float f13, b.c cVar) {
        float fMax;
        float fMax2;
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        b.c cVar2 = b.c.CLOSEST_SIDE;
        if (cVar == cVar2) {
            fMax = Math.min(f10, f14);
            fMax2 = Math.min(f11, f15);
        } else {
            fMax = Math.max(f10, f14);
            fMax2 = Math.max(f11, f15);
        }
        if (this.f42956a != d.CIRCLE) {
            return new Pair(Float.valueOf(fMax), Float.valueOf(fMax2));
        }
        float fMin = cVar == cVar2 ? Math.min(fMax, fMax2) : Math.max(fMax, fMax2);
        return new Pair(Float.valueOf(fMin), Float.valueOf(fMin));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    @Override // p260s6.m
    public Shader a(float f10, float f11) {
        float fB;
        float f12;
        float fFloatValue;
        float fFloatValue2;
        int i10;
        RadialGradient radialGradient;
        Integer numA;
        float f13 = f10 / 2.0f;
        float fB2 = f11 / 2.0f;
        if (this.f42958c.d() != null) {
            fB2 = this.f42958c.d().a() == B.PERCENT ? this.f42958c.d().b(f11) : J.f29976a.b(this.f42958c.d().b(f11));
        } else if (this.f42958c.a() != null) {
            fB2 = f11 - (this.f42958c.a().a() == B.PERCENT ? this.f42958c.a().b(f11) : J.f29976a.b(this.f42958c.a().b(f11)));
        }
        float f14 = fB2;
        if (this.f42958c.b() == null) {
            if (this.f42958c.c() != null) {
                fB = f10 - (this.f42958c.c().a() == B.PERCENT ? this.f42958c.c().b(f10) : J.f29976a.b(this.f42958c.c().b(f10)));
            }
            f12 = f13;
            Pair pairC = c(f12, f14, f10, f11);
            fFloatValue = ((Number) pairC.getFirst()).floatValue();
            fFloatValue2 = ((Number) pairC.getSecond()).floatValue();
            List listA = j.f42904a.a(this.f42959d, Math.max(fFloatValue, fFloatValue2));
            int[] iArr = new int[listA.size()];
            float[] fArr = new float[listA.size()];
            i10 = 0;
            for (Object obj : listA) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC1199u.v();
                }
                r rVar = (r) obj;
                numA = rVar.a();
                if (numA == null && rVar.b() != null) {
                    iArr[i10] = numA.intValue();
                    fArr[i10] = rVar.b().floatValue();
                }
                i10 = i11;
            }
            radialGradient = new RadialGradient(f12, f14, Math.max(fFloatValue, 1.0E-5f), iArr, fArr, Shader.TileMode.CLAMP);
            if (this.f42956a == d.CIRCLE && !C2120q.a(fFloatValue, fFloatValue2)) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, fFloatValue2 / fFloatValue, f12, f14);
                radialGradient.setLocalMatrix(matrix);
            }
            return radialGradient;
        }
        fB = this.f42958c.b().a() == B.PERCENT ? this.f42958c.b().b(f10) : J.f29976a.b(this.f42958c.b().b(f10));
        f13 = fB;
        f12 = f13;
        Pair pairC2 = c(f12, f14, f10, f11);
        fFloatValue = ((Number) pairC2.getFirst()).floatValue();
        fFloatValue2 = ((Number) pairC2.getSecond()).floatValue();
        List listA2 = j.f42904a.a(this.f42959d, Math.max(fFloatValue, fFloatValue2));
        int[] iArr2 = new int[listA2.size()];
        float[] fArr2 = new float[listA2.size()];
        i10 = 0;
        while (r0.hasNext()) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            r rVar2 = (r) obj;
            numA = rVar2.a();
            if (numA == null) {
            }
            i10 = i12;
        }
        radialGradient = new RadialGradient(f12, f14, Math.max(fFloatValue, 1.0E-5f), iArr2, fArr2, Shader.TileMode.CLAMP);
        if (this.f42956a == d.CIRCLE) {
            return radialGradient;
        }
        Matrix matrix2 = new Matrix();
        matrix2.setScale(1.0f, fFloatValue2 / fFloatValue, f12, f14);
        radialGradient.setLocalMatrix(matrix2);
        return radialGradient;
    }
}
