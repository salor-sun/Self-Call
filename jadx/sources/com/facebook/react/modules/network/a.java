package com.facebook.react.modules.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0408a f29740a = new C0408a(null);

    /* JADX INFO: renamed from: com.facebook.react.modules.network.a$a, reason: collision with other inner class name */
    public static final class C0408a {
        public /* synthetic */ C0408a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(String str) {
            n.g(str, "name");
            StringBuilder sb2 = new StringBuilder(str.length());
            int length = str.length();
            boolean z10 = false;
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (n.h(cCharAt, 32) <= 0 || n.h(cCharAt, 127) >= 0) {
                    z10 = true;
                } else {
                    sb2.append(cCharAt);
                }
            }
            if (!z10) {
                return str;
            }
            String string = sb2.toString();
            n.f(string, "toString(...)");
            return string;
        }

        private C0408a() {
        }
    }
}
