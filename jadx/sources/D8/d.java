package D8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends p218p6.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f3684j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3685i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        super(i10, i11);
        this.f3685i = i12;
    }

    @Override // p218p6.d
    public String b() {
        return "topHeaderHeightChange";
    }

    @Override // p218p6.d
    public short i() {
        return (short) this.f3685i;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("headerHeight", this.f3685i);
        return writableMapCreateMap;
    }
}
