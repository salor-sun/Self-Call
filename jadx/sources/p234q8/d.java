package p234q8;

import java.sql.Date;
import java.sql.Timestamp;
import p150k8.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f42036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p192n8.d f42037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p192n8.d f42038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f42039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f42040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f42041f;

    class a extends p192n8.d {
        a(Class cls) {
            super(cls);
        }
    }

    class b extends p192n8.d {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f42036a = z10;
        if (z10) {
            f42037b = new a(Date.class);
            f42038c = new b(Timestamp.class);
            f42039d = p234q8.a.f42030b;
            f42040e = p234q8.b.f42032b;
            f42041f = c.f42034b;
            return;
        }
        f42037b = null;
        f42038c = null;
        f42039d = null;
        f42040e = null;
        f42041f = null;
    }
}
