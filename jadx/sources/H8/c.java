package H8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends p218p6.d implements F8.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f6756i = new a(null);

    public static final class a implements F8.c {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // F8.c
        public String a() {
            return "onWillAppear";
        }

        @Override // F8.c
        public String b() {
            return "topWillAppear";
        }

        private a() {
        }
    }

    public c(int i10, int i11) {
        super(i10, i11);
    }

    @Override // F8.c
    public String a() {
        return "onWillAppear";
    }

    @Override // p218p6.d
    public String b() {
        return "topWillAppear";
    }

    @Override // p218p6.d
    public short i() {
        return (short) 0;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        return Arguments.createMap();
    }
}
