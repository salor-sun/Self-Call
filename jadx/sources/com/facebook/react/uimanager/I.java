package com.facebook.react.uimanager;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends p218p6.d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f29968m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final p073f1.f f29969n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f29972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f29973l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final I a(int i10, int i11, int i12, int i13, int i14, int i15) {
            I i16 = (I) I.f29969n.b();
            if (i16 == null) {
                i16 = new I(null);
            }
            I i17 = i16;
            i17.z(i10, i11, i12, i13, i14, i15);
            return i17;
        }

        private a() {
        }
    }

    static {
        G5.b.a("OnLayoutEvent", G5.a.ERROR);
        f29969n = new p073f1.f(20);
    }

    public /* synthetic */ I(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final I A(int i10, int i11, int i12, int i13, int i14, int i15) {
        return f29968m.a(i10, i11, i12, i13, i14, i15);
    }

    @Override // p218p6.d
    public String b() {
        return "topLayout";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("x", J.g(this.f29970i));
        readableMapBuilder.put("y", J.g(this.f29971j));
        readableMapBuilder.put(Snapshot.WIDTH, J.g(this.f29972k));
        readableMapBuilder.put(Snapshot.HEIGHT, J.g(this.f29973l));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("layout", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", p());
        p026bb.n.f(writableMapCreateMap2, "apply(...)");
        return writableMapCreateMap2;
    }

    @Override // p218p6.d
    public void x() {
        f29969n.a(this);
    }

    protected final void z(int i10, int i11, int i12, int i13, int i14, int i15) {
        super.q(i10, i11);
        this.f29970i = i12;
        this.f29971j = i13;
        this.f29972k = i14;
        this.f29973l = i15;
    }

    private I() {
    }
}
