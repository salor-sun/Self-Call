package D8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends p218p6.d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f3706m = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f3707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f3708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final short f3710l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(int i10, int i11, float f10, boolean z10, boolean z11, short s10) {
        super(i10, i11);
        this.f3707i = f10;
        this.f3708j = z10;
        this.f3709k = z11;
        this.f3710l = s10;
    }

    @Override // p218p6.d
    public String b() {
        return "topTransitionProgress";
    }

    @Override // p218p6.d
    public short i() {
        return this.f3710l;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.f3707i);
        writableMapCreateMap.putInt("closing", this.f3708j ? 1 : 0);
        writableMapCreateMap.putInt("goingForward", this.f3709k ? 1 : 0);
        return writableMapCreateMap;
    }
}
