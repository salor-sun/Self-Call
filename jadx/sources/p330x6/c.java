package p330x6;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p218p6.d;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f45188j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f45189i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(int i10, int i11, float f10) {
        super(i10, i11);
        this.f45189i = f10;
    }

    @Override // p218p6.d
    public String b() {
        return "topDrawerSlide";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putDouble("offset", y());
        return writableMapCreateMap;
    }

    public final float y() {
        return this.f45189i;
    }
}
