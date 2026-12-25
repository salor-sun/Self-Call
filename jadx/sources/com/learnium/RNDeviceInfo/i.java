package com.learnium.RNDeviceInfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Class f33238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Class f33239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Class f33240h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f33241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f33242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f33243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f33244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f33245e;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: com.learnium.RNDeviceInfo.i$a$a, reason: collision with other inner class name */
        class RunnableC0435a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ int f33247q;

            RunnableC0435a(int i10) {
                this.f33247q = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f33247q);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            try {
                Log.d("InstallReferrerState", "OK");
                String str = (String) i.f33240h.getMethod("getInstallReferrer", null).invoke(i.f33238f.getMethod("getInstallReferrer", null).invoke(i.this.f33242b, null), null);
                SharedPreferences.Editor editorEdit = i.this.f33241a.edit();
                editorEdit.putString("installReferrer", str);
                editorEdit.apply();
                i.f33238f.getMethod("endConnection", null).invoke(i.this.f33242b, null);
            } catch (Exception e10) {
                System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e10.getMessage());
                e10.printStackTrace(System.err);
            }
        }

        public void c() {
            Log.d("RNInstallReferrerClient", "InstallReferrerService disconnected");
        }

        public void d(int i10) {
            if (i10 == 0) {
                i.this.f33244d.execute(new Runnable() { // from class: com.learnium.RNDeviceInfo.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f33237q.b();
                    }
                });
            } else if (i10 == 1) {
                Log.d("InstallReferrerState", "SERVICE_UNAVAILABLE");
            } else {
                if (i10 != 2) {
                    return;
                }
                Log.d("InstallReferrerState", "FEATURE_NOT_SUPPORTED");
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            try {
                if (name.equals("onInstallReferrerSetupFinished") && objArr != null) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof Integer) {
                        i.this.f33245e.post(new RunnableC0435a(((Integer) obj2).intValue()));
                        return null;
                    }
                }
                if (!name.equals("onInstallReferrerServiceDisconnected")) {
                    return null;
                }
                i.this.f33245e.post(new b());
                return null;
            } catch (Exception e10) {
                throw new RuntimeException("unexpected invocation exception: " + e10.getMessage());
            }
        }

        private a() {
        }
    }

    static {
        try {
            f33238f = p341y3.a.class;
            f33239g = p341y3.b.class;
            f33240h = p341y3.c.class;
        } catch (Exception unused) {
            System.err.println("RNInstallReferrerClient exception. 'installreferrer' APIs are unavailable.");
        }
    }

    i(final Context context) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f33244d = executorServiceNewSingleThreadExecutor;
        this.f33245e = new Handler(Looper.getMainLooper());
        this.f33241a = context.getSharedPreferences("react-native-device-info", 0);
        if (f33238f == null || f33239g == null || f33240h == null) {
            return;
        }
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.learnium.RNDeviceInfo.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f33235q.h(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Context context) {
        try {
            Object objInvoke = f33238f.getMethod("newBuilder", Context.class).invoke(null, context);
            this.f33242b = objInvoke.getClass().getMethod("build", null).invoke(objInvoke, null);
            this.f33243c = Proxy.newProxyInstance(f33239g.getClassLoader(), new Class[]{f33239g}, new a());
            f33238f.getMethod("startConnection", f33239g).invoke(this.f33242b, this.f33243c);
        } catch (Exception e10) {
            System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e10.getMessage());
            e10.printStackTrace(System.err);
        }
    }
}
