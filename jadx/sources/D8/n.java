package D8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends p218p6.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f3714j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3715i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public n(int i10, int i11, String str) {
        super(i10, i11);
        this.f3715i = str;
    }

    @Override // p218p6.d
    public String b() {
        return "topChangeText";
    }

    @Override // p218p6.d
    public short i() {
        return (short) 0;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", this.f3715i);
        return writableMapCreateMap;
    }
}
