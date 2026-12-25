package com.facebook.react.uimanager;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum K {
    NONE,
    BOX_NONE,
    BOX_ONLY,
    AUTO;


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f29984w = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f29978q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(K k10) {
            p026bb.n.g(k10, "pointerEvents");
            return k10 == K.AUTO || k10 == K.BOX_ONLY;
        }

        public final boolean b(K k10) {
            p026bb.n.g(k10, "pointerEvents");
            return k10 == K.AUTO || k10 == K.BOX_NONE;
        }

        public final K c(String str) {
            if (str == null) {
                return K.AUTO;
            }
            Locale locale = Locale.US;
            p026bb.n.f(locale, "US");
            String upperCase = str.toUpperCase(locale);
            p026bb.n.f(upperCase, "toUpperCase(...)");
            return K.valueOf(p308vc.q.H(upperCase, "-", "_", false, 4, null));
        }

        private a() {
        }
    }

    public static final boolean f(K k10) {
        return f29978q.a(k10);
    }

    public static final boolean g(K k10) {
        return f29978q.b(k10);
    }
}
