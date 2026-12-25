package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2143l extends p218p6.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f30905k = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f30906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f30907j;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2143l(int i10, int i11, String str, int i12) {
        super(i10, i11);
        p026bb.n.g(str, "text");
        this.f30906i = str;
        this.f30907j = i12;
    }

    @Override // p218p6.d
    public String b() {
        return "topChange";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putString("text", this.f30906i);
        writableMapCreateMap.putInt("eventCount", this.f30907j);
        writableMapCreateMap.putInt("target", p());
        return writableMapCreateMap;
    }
}
