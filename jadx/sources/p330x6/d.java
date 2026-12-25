package p330x6;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends p218p6.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f45190j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f45191i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        super(i10, i11);
        this.f45191i = i12;
    }

    @Override // p218p6.d
    public String b() {
        return "topDrawerStateChanged";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putInt("drawerState", y());
        return writableMapCreateMap;
    }

    public final int y() {
        return this.f45191i;
    }
}
