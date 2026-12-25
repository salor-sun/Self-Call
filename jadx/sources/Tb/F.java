package Tb;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum F {
    PLAIN { // from class: Tb.F.b
        @Override // Tb.F
        public String f(String str) {
            p026bb.n.g(str, "string");
            return str;
        }
    },
    HTML { // from class: Tb.F.a
        @Override // Tb.F
        public String f(String str) {
            p026bb.n.g(str, "string");
            return p308vc.q.H(p308vc.q.H(str, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };


    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f16857t = Ta.a.a(a());

    /* synthetic */ F(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String f(String str);
}
