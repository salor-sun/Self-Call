package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2133b extends p218p6.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f30848k = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f30849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f30850j;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2133b(int i10, int i11, float f10, float f11) {
        super(i10, i11);
        this.f30849i = f10;
        this.f30850j = f11;
    }

    @Override // p218p6.d
    public String b() {
        return "topContentSizeChange";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put(Snapshot.WIDTH, this.f30849i);
        readableMapBuilder.put(Snapshot.HEIGHT, this.f30850j);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap2, "createMap(...)");
        writableMapCreateMap2.putMap("contentSize", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", p());
        return writableMapCreateMap2;
    }
}
