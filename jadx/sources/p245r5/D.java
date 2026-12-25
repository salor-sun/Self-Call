package p245r5;

import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import com.facebook.imagepipeline.memory.c;
import com.facebook.imagepipeline.memory.d;
import com.facebook.imagepipeline.memory.e;
import com.facebook.imagepipeline.memory.f;
import java.lang.reflect.InvocationTargetException;
import p132j4.k;
import p133j5.z;
import p174m4.a;
import p174m4.i;
import p174m4.l;

/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f42353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f42354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f42355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f42356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f42357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f42358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f42359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f42360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f42361i;

    public D(B b10) {
        this.f42353a = (B) k.g(b10);
    }

    private f a() {
        if (this.f42354b == null) {
            try {
                this.f42354b = (f) AshmemMemoryChunkPool.class.getConstructor(p174m4.d.class, E.class, F.class).newInstance(this.f42353a.i(), this.f42353a.g(), this.f42353a.h());
            } catch (ClassNotFoundException unused) {
                this.f42354b = null;
            } catch (IllegalAccessException unused2) {
                this.f42354b = null;
            } catch (InstantiationException unused3) {
                this.f42354b = null;
            } catch (NoSuchMethodException unused4) {
                this.f42354b = null;
            } catch (InvocationTargetException unused5) {
                this.f42354b = null;
            }
        }
        return this.f42354b;
    }

    private f f(int i10) {
        if (i10 == 0) {
            return g();
        }
        if (i10 == 1) {
            return c();
        }
        if (i10 == 2) {
            return a();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    public i b() {
        byte b10;
        if (this.f42355c == null) {
            switch (this.f42353a.e()) {
                case "legacy_default_params":
                    b10 = 3;
                    break;
                case "legacy":
                    b10 = 4;
                    break;
                case "experimental":
                    b10 = 2;
                    break;
                case "dummy_with_tracking":
                    b10 = 1;
                    break;
                case "dummy":
                    b10 = 0;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                this.f42355c = new r();
            } else if (b10 == 1) {
                this.f42355c = new s();
            } else if (b10 == 2) {
                this.f42355c = new t(this.f42353a.b(), this.f42353a.a(), z.h(), this.f42353a.m() ? this.f42353a.i() : null);
            } else if (b10 != 3) {
                this.f42355c = new c(this.f42353a.i(), this.f42353a.c(), this.f42353a.d(), this.f42353a.l());
            } else {
                this.f42355c = new c(this.f42353a.i(), n.a(), this.f42353a.d(), this.f42353a.l());
            }
        }
        return this.f42355c;
    }

    public f c() {
        if (this.f42356d == null) {
            try {
                this.f42356d = (f) BufferMemoryChunkPool.class.getConstructor(p174m4.d.class, E.class, F.class).newInstance(this.f42353a.i(), this.f42353a.g(), this.f42353a.h());
            } catch (ClassNotFoundException unused) {
                this.f42356d = null;
            } catch (IllegalAccessException unused2) {
                this.f42356d = null;
            } catch (InstantiationException unused3) {
                this.f42356d = null;
            } catch (NoSuchMethodException unused4) {
                this.f42356d = null;
            } catch (InvocationTargetException unused5) {
                this.f42356d = null;
            }
        }
        return this.f42356d;
    }

    public d d() {
        if (this.f42357e == null) {
            this.f42357e = new d(this.f42353a.i(), this.f42353a.f());
        }
        return this.f42357e;
    }

    public int e() {
        return this.f42353a.f().f42368g;
    }

    public f g() {
        if (this.f42358f == null) {
            try {
                this.f42358f = (f) NativeMemoryChunkPool.class.getConstructor(p174m4.d.class, E.class, F.class).newInstance(this.f42353a.i(), this.f42353a.g(), this.f42353a.h());
            } catch (ClassNotFoundException e10) {
                p146k4.a.n("PoolFactory", "", e10);
                this.f42358f = null;
            } catch (IllegalAccessException e11) {
                p146k4.a.n("PoolFactory", "", e11);
                this.f42358f = null;
            } catch (InstantiationException e12) {
                p146k4.a.n("PoolFactory", "", e12);
                this.f42358f = null;
            } catch (NoSuchMethodException e13) {
                p146k4.a.n("PoolFactory", "", e13);
                this.f42358f = null;
            } catch (InvocationTargetException e14) {
                p146k4.a.n("PoolFactory", "", e14);
                this.f42358f = null;
            }
        }
        return this.f42358f;
    }

    public i h() {
        return i(!z.a() ? 1 : 0);
    }

    public i i(int i10) {
        if (this.f42359g == null) {
            f fVarF = f(i10);
            k.h(fVarF, "failed to get pool for chunk type: " + i10);
            this.f42359g = new y(fVarF, j());
        }
        return this.f42359g;
    }

    public l j() {
        if (this.f42360h == null) {
            this.f42360h = new l(k());
        }
        return this.f42360h;
    }

    public a k() {
        if (this.f42361i == null) {
            this.f42361i = new e(this.f42353a.i(), this.f42353a.j(), this.f42353a.k());
        }
        return this.f42361i;
    }
}
