package com.facebook.react.views.image;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p218p6.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f30372p = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f30374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f30375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f30376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f30377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f30378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f30379o;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(int i10, int i11, Throwable th) {
            n.g(th, "throwable");
            return new b(i10, i11, 1, th.getMessage(), null, 0, 0, 0, 0, null);
        }

        public final b b(int i10, int i11) {
            return new b(i10, i11, 3, null, null, 0, 0, 0, 0, 504, null);
        }

        public final b c(int i10, int i11, String str, int i12, int i13) {
            return new b(i10, i11, 2, null, str, i12, i13, 0, 0, null);
        }

        public final b d(int i10, int i11) {
            return new b(i10, i11, 4, null, null, 0, 0, 0, 0, 504, null);
        }

        public final b e(int i10, int i11, String str, int i12, int i13) {
            return new b(i10, i11, 5, null, str, 0, 0, i12, i13, null);
        }

        public final String f(int i10) {
            if (i10 == 1) {
                return "topError";
            }
            if (i10 == 2) {
                return "topLoad";
            }
            if (i10 == 3) {
                return "topLoadEnd";
            }
            if (i10 == 4) {
                return "topLoadStart";
            }
            if (i10 == 5) {
                return "topProgress";
            }
            throw new IllegalStateException(("Invalid image event: " + i10).toString());
        }

        private a() {
        }
    }

    public /* synthetic */ b(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, i13, i14, i15, i16);
    }

    private final WritableMap y() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putString("uri", this.f30375k);
        writableMapCreateMap.putDouble(Snapshot.WIDTH, this.f30376l);
        writableMapCreateMap.putDouble(Snapshot.HEIGHT, this.f30377m);
        return writableMapCreateMap;
    }

    @Override // p218p6.d
    public String b() {
        return f30372p.f(this.f30373i);
    }

    @Override // p218p6.d
    public short i() {
        return (short) this.f30373i;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        int i10 = this.f30373i;
        if (i10 == 1) {
            writableMapCreateMap.putString("error", this.f30374j);
            return writableMapCreateMap;
        }
        if (i10 == 2) {
            writableMapCreateMap.putMap("source", y());
            return writableMapCreateMap;
        }
        if (i10 != 5) {
            return writableMapCreateMap;
        }
        writableMapCreateMap.putInt("loaded", this.f30378n);
        writableMapCreateMap.putInt("total", this.f30379o);
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, ((double) this.f30378n) / ((double) this.f30379o));
        return writableMapCreateMap;
    }

    /* synthetic */ b(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, (i17 & 8) != 0 ? null : str, (i17 & 16) != 0 ? null : str2, (i17 & 32) != 0 ? 0 : i13, (i17 & 64) != 0 ? 0 : i14, (i17 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 0 : i15, (i17 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? 0 : i16);
    }

    private b(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16) {
        super(i10, i11);
        this.f30373i = i12;
        this.f30374j = str;
        this.f30375k = str2;
        this.f30376l = i13;
        this.f30377m = i14;
        this.f30378n = i15;
        this.f30379o = i16;
    }
}
