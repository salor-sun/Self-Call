package D8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends p218p6.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f3721k = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f3723j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public s(int i10, int i11, int i12, boolean z10) {
        super(i10, i11);
        this.f3722i = i12;
        this.f3723j = z10;
    }

    @Override // p218p6.d
    public String b() {
        return "topSheetDetentChanged";
    }

    @Override // p218p6.d
    public short i() {
        return (short) 0;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("index", this.f3722i);
        writableMapCreateMap.putBoolean("isStable", this.f3723j);
        return writableMapCreateMap;
    }
}
