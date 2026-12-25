package A8;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f458f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f463e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pair b(double d10, double d11) {
            double dAtan;
            double dAtan2;
            if (d10 < 1.0E-9d) {
                dAtan = 1.5707963267948966d;
                double d12 = (d11 < 1.0E-9d || Math.abs(d11 - 6.283185307179586d) < 1.0E-9d) ? 1.5707963267948966d : 0.0d;
                double d13 = d11 - 1.5707963267948966d;
                double d14 = Math.abs(d13) < 1.0E-9d ? 1.5707963267948966d : 0.0d;
                double d15 = d11 - 3.141592653589793d;
                dAtan2 = -1.5707963267948966d;
                if (Math.abs(d15) < 1.0E-9d) {
                    d12 = -1.5707963267948966d;
                }
                double d16 = d11 - 4.71238898038469d;
                if (Math.abs(d16) < 1.0E-9d) {
                    d14 = -1.5707963267948966d;
                }
                if (d11 > 1.0E-9d && Math.abs(d13) < 1.0E-9d) {
                    d14 = 1.5707963267948966d;
                    d12 = 1.5707963267948966d;
                }
                if (Math.abs(d13) > 1.0E-9d && Math.abs(d15) < 1.0E-9d) {
                    d14 = 1.5707963267948966d;
                    d12 = -1.5707963267948966d;
                }
                if (Math.abs(d15) > 1.0E-9d && Math.abs(d16) < 1.0E-9d) {
                    d14 = -1.5707963267948966d;
                    d12 = -1.5707963267948966d;
                }
                if (Math.abs(d16) <= 1.0E-9d || Math.abs(d11 - 6.283185307179586d) >= 1.0E-9d) {
                    dAtan2 = d14;
                    dAtan = d12;
                }
            } else {
                double dTan = Math.tan(d10);
                dAtan = Math.atan(Math.cos(d11) / dTan);
                dAtan2 = Math.atan(Math.sin(d11) / dTan);
            }
            return new Pair(Double.valueOf(Math.rint(dAtan * 57.29577951308232d)), Double.valueOf(Math.rint(dAtan2 * 57.29577951308232d)));
        }

        public final z a(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            double axisValue = 1.5707963267948966d - ((double) motionEvent.getAxisValue(25));
            double pressure = motionEvent.getPressure(0);
            double orientation = (((double) motionEvent.getOrientation(0)) + 1.5707963267948966d) % 6.283185307179586d;
            if (orientation != 0.0d && Math.signum(orientation) != Math.signum(6.283185307179586d)) {
                orientation += 6.283185307179586d;
            }
            double d10 = orientation;
            Pair pairB = b(axisValue, d10);
            return new z(((Number) pairB.c()).doubleValue(), ((Number) pairB.d()).doubleValue(), axisValue, d10, pressure);
        }

        private a() {
        }
    }

    public z(double d10, double d11, double d12, double d13, double d14) {
        this.f459a = d10;
        this.f460b = d11;
        this.f461c = d12;
        this.f462d = d13;
        this.f463e = d14;
    }

    public final double a() {
        return this.f463e;
    }

    public final ReadableMap b() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("tiltX", this.f459a);
        writableMapCreateMap.putDouble("tiltY", this.f460b);
        writableMapCreateMap.putDouble("altitudeAngle", this.f461c);
        writableMapCreateMap.putDouble("azimuthAngle", this.f462d);
        writableMapCreateMap.putDouble("pressure", this.f463e);
        p026bb.n.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Double.compare(this.f459a, zVar.f459a) == 0 && Double.compare(this.f460b, zVar.f460b) == 0 && Double.compare(this.f461c, zVar.f461c) == 0 && Double.compare(this.f462d, zVar.f462d) == 0 && Double.compare(this.f463e, zVar.f463e) == 0;
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.f459a) * 31) + Double.hashCode(this.f460b)) * 31) + Double.hashCode(this.f461c)) * 31) + Double.hashCode(this.f462d)) * 31) + Double.hashCode(this.f463e);
    }

    public String toString() {
        return "StylusData(tiltX=" + this.f459a + ", tiltY=" + this.f460b + ", altitudeAngle=" + this.f461c + ", azimuthAngle=" + this.f462d + ", pressure=" + this.f463e + ")";
    }

    public /* synthetic */ z(double d10, double d11, double d12, double d13, double d14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? 0.0d : d11, (i10 & 4) != 0 ? 0.0d : d12, (i10 & 8) != 0 ? 0.0d : d13, (i10 & 16) != 0 ? -1.0d : d14);
    }
}
