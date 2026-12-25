package p246r6;

import G5.b;
import android.view.animation.Interpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Interpolator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f42465b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42466a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a(ReadableMap readableMap) {
            n.g(readableMap, "params");
            if (readableMap.getType("springDamping") == ReadableType.Number) {
                return (float) readableMap.getDouble("springDamping");
            }
            return 0.5f;
        }

        private a() {
        }
    }

    static {
        b.a("SimpleSpringInterpolator", G5.a.ERROR);
    }

    public o(float f10) {
        this.f42466a = f10;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        double dPow = Math.pow(2.0d, (-10) * f10);
        float f11 = this.f42466a;
        return (float) (((double) 1) + (dPow * Math.sin(((((double) (f10 - (f11 / 4))) * 3.141592653589793d) * ((double) 2)) / ((double) f11))));
    }
}
