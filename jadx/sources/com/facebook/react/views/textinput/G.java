package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends p218p6.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f30832j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f30833i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(int i10, int i11, String str) {
        super(i10, i11);
        p026bb.n.g(str, "text");
        this.f30833i = str;
    }

    @Override // p218p6.d
    public String b() {
        return "topSubmitEditing";
    }

    @Override // p218p6.d
    public boolean c() {
        return false;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putInt("target", p());
        writableMapCreateMap.putString("text", this.f30833i);
        return writableMapCreateMap;
    }
}
