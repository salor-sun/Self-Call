package H8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends p218p6.d implements F8.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f6758j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f6759i;

    public static final class a implements F8.c {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // F8.c
        public String a() {
            return "onNativeFocusChange";
        }

        @Override // F8.c
        public String b() {
            return "topNativeFocusChange";
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i10, int i11, String str) {
        super(i10, i11);
        n.g(str, "tabKey");
        this.f6759i = str;
    }

    @Override // F8.c
    public String a() {
        return "onNativeFocusChange";
    }

    @Override // p218p6.d
    public String b() {
        return "topNativeFocusChange";
    }

    @Override // p218p6.d
    public short i() {
        return (short) 0;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("tabKey", this.f6759i);
        return writableMapCreateMap;
    }
}
