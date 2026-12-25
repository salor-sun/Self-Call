package com.facebook.react.common.mapbuffer;

import kotlin.enums.EnumEntries;
import p111hb.f;

/* JADX INFO: loaded from: classes.dex */
public interface a extends Iterable, p040cb.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0397a f29310i = C0397a.f29311a;

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.a$a, reason: collision with other inner class name */
    public static final class C0397a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ C0397a f29311a = new C0397a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f f29312b = new f(0, 65535);

        private C0397a() {
        }

        public final f a() {
            return f29312b;
        }
    }

    public enum b {
        BOOL,
        INT,
        DOUBLE,
        STRING,
        MAP,
        LONG;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f29320x = Ta.a.a(a());
    }

    public interface c {
        double a();

        long b();

        String c();

        int d();

        a e();

        boolean f();

        int getKey();

        b getType();
    }

    boolean e(int i10);

    boolean getBoolean(int i10);

    int getCount();

    double getDouble(int i10);

    int getInt(int i10);

    String getString(int i10);

    a u(int i10);
}
