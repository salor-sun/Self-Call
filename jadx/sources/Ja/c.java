package Ja;

import Ma.D;
import android.util.Log;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7913a = new c();

    private c() {
    }

    public static final void c(String str) {
        n.g(str, "style");
        f7913a.d(str, new p012ab.a() { // from class: Ja.a
            @Override // p012ab.a
            public final Object invoke() {
                return c.e();
            }
        }, new Function1() { // from class: Ja.b
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return c.f((String) obj);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        if (r4.equals("light") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
    
        if (r4.equals("") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        r0 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d(java.lang.String r4, p012ab.a r5, kotlin.jvm.functions.Function1 r6) {
        /*
            r3 = this;
            r0 = -1
            if (r4 != 0) goto L4
            goto L61
        L4:
            int r1 = r4.hashCode()
            if (r1 == 0) goto L3e
            r2 = 3075958(0x2eef76, float:4.310335E-39)
            if (r1 == r2) goto L33
            r2 = 102970646(0x6233516, float:3.0695894E-35)
            if (r1 == r2) goto L2a
            r2 = 1673671211(0x63c2322b, float:7.1645667E21)
            if (r1 == r2) goto L1a
            goto L46
        L1a:
            java.lang.String r1 = "automatic"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L46
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 28
            if (r4 >= r6) goto L61
            r0 = 3
            goto L61
        L2a:
            java.lang.String r0 = "light"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L60
            goto L46
        L33:
            java.lang.String r0 = "dark"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L3c
            goto L46
        L3c:
            r0 = 2
            goto L61
        L3e:
            java.lang.String r0 = ""
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L60
        L46:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Invalid user interface style: \""
            r5.append(r0)
            r5.append(r4)
            java.lang.String r4 = "\""
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r6.c(r4)
            return
        L60:
            r0 = 1
        L61:
            androidx.appcompat.app.f.L(r0)
            r5.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ja.c.d(java.lang.String, ab.a, kotlin.jvm.functions.Function1):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D e() {
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D f(String str) {
        n.g(str, "m");
        Log.e("SystemUI", str);
        return D.f10906a;
    }
}
