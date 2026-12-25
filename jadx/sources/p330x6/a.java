package p330x6;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p218p6.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0613a f45186i = new C0613a(null);

    /* JADX INFO: renamed from: x6.a$a, reason: collision with other inner class name */
    public static final class C0613a {
        public /* synthetic */ C0613a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0613a() {
        }
    }

    public a(int i10, int i11) {
        super(i10, i11);
    }

    @Override // p218p6.d
    public String b() {
        return "topDrawerClose";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        return writableMapCreateMap;
    }
}
