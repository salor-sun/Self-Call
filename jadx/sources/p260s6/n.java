package p260s6;

import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.A;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f42912c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f42913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f42914b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0054  */
        public final m a(ReadableMap readableMap, Context context) {
            b c0572b;
            ArrayList arrayList;
            b.c cVarA;
            p026bb.n.g(readableMap, "gradientMap");
            p026bb.n.g(context, "context");
            ReadableMap readableMap2 = readableMap.hasKey("direction") ? readableMap : null;
            if (readableMap2 == null) {
                c0572b = null;
            } else {
                ReadableMap map = readableMap2.getMap("direction");
                if (map == null) {
                    return null;
                }
                String string = map.getString("type");
                if (p026bb.n.c(string, "angle")) {
                    c0572b = new b.a(map.getDouble("value"));
                } else if (!p026bb.n.c(string, "keyword") || (cVarA = b.c.f42917r.a(map.getString("value"))) == null) {
                    c0572b = null;
                } else {
                    c0572b = new b.C0572b(cVarA);
                }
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
                for (int i10 = 0; i10 < size; i10++) {
                    ReadableMap map2 = array.getMap(i10);
                    if (map2 != null) {
                        arrayList.add(new i((!map2.hasKey("color") || map2.isNull("color")) ? null : map2.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map2.getMap("color"), context) : Integer.valueOf(map2.getInt("color")), A.f29918c.a(map2.getDynamic("position"))));
                    }
                }
            } else {
                arrayList = null;
            }
            if (c0572b == null || arrayList == null) {
                return null;
            }
            return new n(c0572b, arrayList);
        }

        private a() {
        }
    }

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final double f42915a;

            public a(double d10) {
                super(null);
                this.f42915a = d10;
            }

            public final double a() {
                return this.f42915a;
            }
        }

        /* JADX INFO: renamed from: s6.n$b$b, reason: collision with other inner class name */
        public static final class C0572b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final c f42916a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0572b(c cVar) {
                super(null);
                p026bb.n.g(cVar, "keyword");
                this.f42916a = cVar;
            }

            public final c a() {
                return this.f42916a;
            }
        }

        public enum c {
            TO_TOP_RIGHT("to top right"),
            TO_BOTTOM_RIGHT("to bottom right"),
            TO_TOP_LEFT("to top left"),
            TO_BOTTOM_LEFT("to bottom left");


            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final String f42924q;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f42923x = Ta.a.a(a());

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final a f42917r = new a(null);

            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final c a(String str) {
                    for (c cVar : c.values()) {
                        if (p026bb.n.c(cVar.f(), str)) {
                            return cVar;
                        }
                    }
                    return null;
                }

                private a() {
                }
            }

            c(String str) {
                this.f42924q = str;
            }

            public final String f() {
                return this.f42924q;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42925a;

        static {
            int[] iArr = new int[b.c.values().length];
            try {
                iArr[b.c.TO_TOP_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.TO_BOTTOM_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.c.TO_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.c.TO_BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f42925a = iArr;
        }
    }

    public n(b bVar, List list) {
        p026bb.n.g(bVar, "direction");
        p026bb.n.g(list, "colorStops");
        this.f42913a = bVar;
        this.f42914b = list;
    }

    private final Pair b(double d10, float f10, float f11) {
        float[] fArr;
        double d11 = 360;
        double d12 = d10 % d11;
        if (d12 < 0.0d) {
            d12 += d11;
        }
        if (d12 == 0.0d) {
            return new Pair(new float[]{0.0f, f10}, new float[]{0.0f, 0.0f});
        }
        if (d12 == 90.0d) {
            return new Pair(new float[]{0.0f, 0.0f}, new float[]{f11, 0.0f});
        }
        if (d12 == 180.0d) {
            return new Pair(new float[]{0.0f, 0.0f}, new float[]{0.0f, f10});
        }
        if (d12 == 270.0d) {
            return new Pair(new float[]{f11, 0.0f}, new float[]{0.0f, 0.0f});
        }
        float fTan = (float) Math.tan(Math.toRadians(((double) 90) - d12));
        float f12 = (-1) / fTan;
        float f13 = 2;
        float f14 = f10 / f13;
        float f15 = f11 / f13;
        if (d12 < 90.0d) {
            fArr = new float[]{f15, f14};
        } else if (d12 < 180.0d) {
            fArr = new float[]{f15, -f14};
        } else {
            fArr = d12 < 270.0d ? new float[]{-f15, -f14} : new float[]{-f15, f14};
        }
        float f16 = fArr[1] - (fArr[0] * f12);
        float f17 = f16 / (fTan - f12);
        float f18 = (f12 * f17) + f16;
        return new Pair(new float[]{f15 - f17, f14 + f18}, new float[]{f15 + f17, f14 - f18});
    }

    private final double c(b.c cVar, double d10, double d11) {
        double degrees;
        double d12;
        int i10;
        int i11 = c.f42925a[cVar.ordinal()];
        if (i11 == 1) {
            return ((double) 90) - Math.toDegrees(Math.atan(d10 / d11));
        }
        if (i11 != 2) {
            if (i11 == 3) {
                degrees = Math.toDegrees(Math.atan(d10 / d11));
                i10 = 270;
            } else {
                if (i11 != 4) {
                    throw new Ma.n();
                }
                degrees = Math.toDegrees(Math.atan(d11 / d10));
                i10 = 180;
            }
            d12 = i10;
        } else {
            degrees = Math.toDegrees(Math.atan(d10 / d11));
            d12 = 90;
        }
        return degrees + d12;
    }

    @Override // p260s6.m
    public Shader a(float f10, float f11) {
        n nVar;
        double dC;
        b bVar = this.f42913a;
        if (bVar instanceof b.a) {
            dC = ((b.a) bVar).a();
            nVar = this;
        } else {
            if (!(bVar instanceof b.C0572b)) {
                throw new Ma.n();
            }
            nVar = this;
            dC = nVar.c(((b.C0572b) bVar).a(), f10, f11);
        }
        Pair pairB = b(dC, f11, f10);
        float[] fArr = (float[]) pairB.getFirst();
        float[] fArr2 = (float[]) pairB.getSecond();
        float f12 = fArr2[0] - fArr[0];
        float f13 = fArr2[1] - fArr[1];
        List listA = j.f42904a.a(nVar.f42914b, (float) Math.sqrt((f12 * f12) + (f13 * f13)));
        int[] iArr = new int[listA.size()];
        float[] fArr3 = new float[listA.size()];
        int i10 = 0;
        for (Object obj : listA) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            r rVar = (r) obj;
            Integer numA = rVar.a();
            if (numA != null && rVar.b() != null) {
                iArr[i10] = numA.intValue();
                fArr3[i10] = rVar.b().floatValue();
            }
            i10 = i11;
        }
        return new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], iArr, fArr3, Shader.TileMode.CLAMP);
    }
}
