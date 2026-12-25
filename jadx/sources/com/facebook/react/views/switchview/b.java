package com.facebook.react.views.switchview;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p218p6.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f30638j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f30639i;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(int i10, int i11, boolean z10) {
        super(i10, i11);
        this.f30639i = z10;
    }

    @Override // p218p6.d
    public String b() {
        return "topChange";
    }

    @Override // p218p6.d
    public WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putInt("target", p());
        writableMapCreateMap.putBoolean("value", this.f30639i);
        return writableMapCreateMap;
    }
}
