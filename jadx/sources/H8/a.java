package H8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p218p6.d implements F8.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0091a f6754i = new C0091a(null);

    /* JADX INFO: renamed from: H8.a$a, reason: collision with other inner class name */
    public static final class C0091a implements F8.c {
        public /* synthetic */ C0091a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // F8.c
        public String a() {
            return "onDidAppear";
        }

        @Override // F8.c
        public String b() {
            return "topDidAppear";
        }

        private C0091a() {
        }
    }

    public a(int i10, int i11) {
        super(i10, i11);
    }

    @Override // F8.c
    public String a() {
        return "onDidAppear";
    }

    @Override // p218p6.d
    public String b() {
        return "topDidAppear";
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
