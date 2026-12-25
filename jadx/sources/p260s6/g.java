package p260s6;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f42890g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f42893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Float f42894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Float f42895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Boolean f42896f;

    public static final class a {

        /* JADX INFO: renamed from: s6.g$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0571a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f42897a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f42897a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a(ReadableMap readableMap, Context context) {
            Integer num;
            Integer numValueOf;
            n.g(context, "context");
            if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
                return null;
            }
            float f10 = (float) readableMap.getDouble("offsetX");
            float f11 = (float) readableMap.getDouble("offsetY");
            if (readableMap.hasKey("color")) {
                ReadableType type = readableMap.getType("color");
                int i10 = C0571a.f42897a[type.ordinal()];
                if (i10 == 1) {
                    numValueOf = Integer.valueOf(readableMap.getInt("color"));
                } else {
                    if (i10 != 2) {
                        throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                    }
                    numValueOf = ColorPropConverter.getColor(readableMap.getMap("color"), context);
                }
                num = numValueOf;
            } else {
                num = null;
            }
            return new g(f10, f11, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
        }

        private a() {
        }
    }

    public g(float f10, float f11, Integer num, Float f12, Float f13, Boolean bool) {
        this.f42891a = f10;
        this.f42892b = f11;
        this.f42893c = num;
        this.f42894d = f12;
        this.f42895e = f13;
        this.f42896f = bool;
    }

    public final Float a() {
        return this.f42894d;
    }

    public final Integer b() {
        return this.f42893c;
    }

    public final Boolean c() {
        return this.f42896f;
    }

    public final float d() {
        return this.f42891a;
    }

    public final float e() {
        return this.f42892b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f42891a, gVar.f42891a) == 0 && Float.compare(this.f42892b, gVar.f42892b) == 0 && n.c(this.f42893c, gVar.f42893c) && n.c(this.f42894d, gVar.f42894d) && n.c(this.f42895e, gVar.f42895e) && n.c(this.f42896f, gVar.f42896f);
    }

    public final Float f() {
        return this.f42895e;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.f42891a) * 31) + Float.hashCode(this.f42892b)) * 31;
        Integer num = this.f42893c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f10 = this.f42894d;
        int iHashCode3 = (iHashCode2 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.f42895e;
        int iHashCode4 = (iHashCode3 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Boolean bool = this.f42896f;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BoxShadow(offsetX=" + this.f42891a + ", offsetY=" + this.f42892b + ", color=" + this.f42893c + ", blurRadius=" + this.f42894d + ", spreadDistance=" + this.f42895e + ", inset=" + this.f42896f + ")";
    }
}
