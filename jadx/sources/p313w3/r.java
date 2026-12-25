package p313w3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p243r3.f;

/* JADX INFO: loaded from: classes.dex */
final class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f44916a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public r(s sVar) {
    }

    @Override // p313w3.m
    public boolean a() {
        return i.f44904a.b(null);
    }

    @Override // p313w3.m
    public boolean b(f fVar) {
        p243r3.a aVarB = fVar.b();
        if ((aVarB instanceof p243r3.a.C0562a ? ((p243r3.a.C0562a) aVarB).f() : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        p243r3.a aVarA = fVar.a();
        return (aVarA instanceof p243r3.a.C0562a ? ((p243r3.a.C0562a) aVarA).f() : Integer.MAX_VALUE) > 100;
    }
}
