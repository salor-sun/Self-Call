package com.facebook.react.views.image;

import F4.q;
import android.graphics.Shader;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30386a = new d();

    private d() {
    }

    public static final Shader.TileMode a() {
        return Shader.TileMode.CLAMP;
    }

    public static final q b() {
        q qVar = q.f5536i;
        n.f(qVar, "CENTER_CROP");
        return qVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final q c(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals("stretch")) {
                        q qVar = q.f5528a;
                        n.f(qVar, "FIT_XY");
                        return qVar;
                    }
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        q qVar2 = q.f5535h;
                        n.f(qVar2, "CENTER_INSIDE");
                        return qVar2;
                    }
                    break;
                case -934531685:
                    if (str.equals("repeat")) {
                        return i.f30417l.a();
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        return i.f30417l.a();
                    }
                    break;
                case 94852023:
                    if (str.equals("cover")) {
                        q qVar3 = q.f5536i;
                        n.f(qVar3, "CENTER_CROP");
                        return qVar3;
                    }
                    break;
                case 951526612:
                    if (str.equals("contain")) {
                        q qVar4 = q.f5532e;
                        n.f(qVar4, "FIT_CENTER");
                        return qVar4;
                    }
                    break;
            }
        }
        if (str != null) {
            p146k4.a.I("ReactNative", "Invalid resize mode: '" + str + "'");
        }
        return b();
    }

    public static final Shader.TileMode d(String str) {
        if (n.c("contain", str) || n.c("cover", str) || n.c("stretch", str) || n.c("center", str) || n.c("none", str)) {
            return Shader.TileMode.CLAMP;
        }
        if (n.c("repeat", str)) {
            return Shader.TileMode.REPEAT;
        }
        if (str != null) {
            p146k4.a.I("ReactNative", "Invalid resize mode: '" + str + "'");
        }
        return a();
    }
}
