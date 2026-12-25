package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends p218p6.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f30823k = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f30825j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public E(int i10, int i11, int i12, int i13) {
        super(i10, i11);
        this.f30824i = i12;
        this.f30825j = i13;
    }

    @Override // p218p6.d
    public String b() {
        return "topSelectionChange";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("start", this.f30824i);
        readableMapBuilder.put("end", this.f30825j);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap2, "createMap(...)");
        writableMapCreateMap2.putMap("selection", writableMapCreateMap);
        return writableMapCreateMap2;
    }
}
