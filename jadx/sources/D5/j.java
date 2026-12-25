package D5;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class j extends e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f3519l = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double[] f3521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f3522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f3523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3526k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(ReadableMap readableMap) {
        p026bb.n.g(readableMap, "config");
        this.f3520e = -1L;
        this.f3521f = new double[0];
        this.f3524i = 1;
        this.f3525j = 1;
        a(readableMap);
    }

    @Override // D5.e
    public void a(ReadableMap readableMap) {
        int size;
        p026bb.n.g(readableMap, "config");
        ReadableArray array = readableMap.getArray("frames");
        if (array != null && this.f3521f.length != (size = array.size())) {
            double[] dArr = new double[size];
            for (int i10 = 0; i10 < size; i10++) {
                dArr[i10] = array.getDouble(i10);
            }
            this.f3521f = dArr;
        }
        this.f3522g = (readableMap.hasKey("toValue") && readableMap.getType("toValue") == ReadableType.Number) ? readableMap.getDouble("toValue") : 0.0d;
        int i11 = (readableMap.hasKey("iterations") && readableMap.getType("iterations") == ReadableType.Number) ? readableMap.getInt("iterations") : 1;
        this.f3524i = i11;
        this.f3525j = 1;
        this.f3492a = i11 == 0;
        this.f3520e = -1L;
    }

    @Override // D5.e
    public void b(long j10) {
        double d10;
        B b10 = this.f3493b;
        if (b10 == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        if (this.f3520e < 0) {
            this.f3520e = j10;
            if (this.f3525j == 1) {
                this.f3523h = b10.f3482f;
            }
        }
        int iRound = (int) Math.round(((j10 - this.f3520e) / ((long) 1000000)) / 16.666666666666668d);
        if (iRound < 0) {
            String str = "Calculated frame index should never be lower than 0. Called with frameTimeNanos " + j10 + " and mStartFrameTimeNanos " + this.f3520e;
            if (I5.a.f7553b) {
                throw new IllegalStateException(str.toString());
            }
            if (this.f3526k < 100) {
                p146k4.a.I("ReactNative", str);
                this.f3526k++;
                return;
            }
            return;
        }
        if (this.f3492a) {
            return;
        }
        double[] dArr = this.f3521f;
        if (iRound >= dArr.length - 1) {
            int i10 = this.f3524i;
            if (i10 == -1 || this.f3525j < i10) {
                double d11 = this.f3523h;
                d10 = d11 + (dArr[dArr.length - 1] * (this.f3522g - d11));
                this.f3520e = -1L;
                this.f3525j++;
            } else {
                d10 = this.f3522g;
                this.f3492a = true;
            }
        } else {
            double d12 = this.f3523h;
            d10 = d12 + (dArr[iRound] * (this.f3522g - d12));
        }
        b10.f3482f = d10;
    }
}
