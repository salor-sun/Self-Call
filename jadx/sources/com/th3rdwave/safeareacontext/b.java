package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p218p6.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f33855k = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.th3rdwave.safeareacontext.a f33856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f33857j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i10, int i11, com.th3rdwave.safeareacontext.a aVar, c cVar) {
        super(i10, i11);
        p026bb.n.g(aVar, "mInsets");
        p026bb.n.g(cVar, "mFrame");
        this.f33856i = aVar;
        this.f33857j = cVar;
    }

    @Override // p218p6.d
    public String b() {
        return "topInsetsChange";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putMap("insets", q.b(this.f33856i));
        writableMapCreateMap.putMap("frame", q.d(this.f33857j));
        return writableMapCreateMap;
    }
}
