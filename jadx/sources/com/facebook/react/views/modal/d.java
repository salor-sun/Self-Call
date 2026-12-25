package com.facebook.react.views.modal;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends p218p6.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f30449i = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(int i10, int i11) {
        super(i10, i11);
    }

    @Override // p218p6.d
    public String b() {
        return "topRequestClose";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        return writableMapCreateMap;
    }
}
