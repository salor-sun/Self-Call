package androidx.startup;

import Z2.b;
import Z2.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f25962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f25963e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f25966c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f25965b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f25964a = new HashMap();

    a(Context context) {
        this.f25966c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objB;
        if (p018b3.a.h()) {
            try {
                p018b3.a.c(cls.getSimpleName());
            } catch (Throwable th) {
                p018b3.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f25964a.containsKey(cls)) {
            objB = this.f25964a.get(cls);
        } else {
            set.add(cls);
            try {
                Z2.a aVar = (Z2.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = aVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!this.f25964a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objB = aVar.b(this.f25966c);
                set.remove(cls);
                this.f25964a.put(cls, objB);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        p018b3.a.f();
        return objB;
    }

    public static a e(Context context) {
        if (f25962d == null) {
            synchronized (f25963e) {
                try {
                    if (f25962d == null) {
                        f25962d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f25962d;
    }

    void a() {
        try {
            try {
                p018b3.a.c("Startup");
                b(this.f25966c.getPackageManager().getProviderInfo(new ComponentName(this.f25966c.getPackageName(), InitializationProvider.class.getName()), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData);
                p018b3.a.f();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new c(e10);
            }
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f25966c.getString(b.f19504a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Z2.a.class.isAssignableFrom(cls)) {
                            this.f25965b.add(cls);
                        }
                    }
                }
                Iterator it = this.f25965b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f25963e) {
            try {
                objD = this.f25964a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f25965b.contains(cls);
    }
}
