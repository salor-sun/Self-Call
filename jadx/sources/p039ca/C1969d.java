package p039ca;

import Ma.D;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import android.net.Uri;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import p025ba.a;
import p025ba.b;
import p025ba.c;
import p025ba.f;
import p025ba.g;
import p025ba.h;
import p025ba.j;
import p025ba.l;
import p025ba.m;
import p025ba.n;
import p025ba.o;
import p026bb.E;
import p125ib.d;

/* JADX INFO: renamed from: ca.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1969d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1969d f27873a = new C1969d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f27874b;

    static {
        Map mapC = O.c();
        for (d dVar : AbstractC1199u.o(E.b(Integer.TYPE), E.b(Float.TYPE), E.b(Double.TYPE), E.b(Long.TYPE), E.b(Boolean.TYPE), E.b(String.class), E.b(byte[].class), E.b(long[].class), E.b(int[].class), E.b(boolean[].class), E.b(float[].class), E.b(double[].class), E.b(JavaScriptValue.class), E.b(JavaScriptObject.class), E.b(j.class), E.b(h.class), E.b(f.class), E.b(g.class), E.b(n.class), E.b(o.class), E.b(l.class), E.b(m.class), E.b(c.class), E.b(p025ba.d.class), E.b(a.class), E.b(b.class), E.b(ReadableArray.class), E.b(ReadableMap.class), E.b(URL.class), E.b(Uri.class), E.b(URI.class), E.b(File.class), E.b(Object.class), E.b(D.class), E.b(p038c9.b.class))) {
            mapC.put(v.a(dVar, Boolean.FALSE), new C1967b(new D(dVar, false), null, 2, null));
            mapC.put(v.a(dVar, Boolean.TRUE), new C1967b(new D(dVar, true), null, 2, null));
        }
        f27874b = O.b(mapC);
    }

    private C1969d() {
    }

    public final Map a() {
        return f27874b;
    }
}
