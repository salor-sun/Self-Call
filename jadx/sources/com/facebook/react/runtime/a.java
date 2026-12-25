package com.facebook.react.runtime;

import Ma.D;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f29895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f29896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile b f29897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile String f29898d;

    /* JADX INFO: renamed from: com.facebook.react.runtime.a$a, reason: collision with other inner class name */
    public interface InterfaceC0409a {
        Object get();
    }

    public enum b {
        Init,
        Creating,
        Success,
        Failure;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f29904v = Ta.a.a(a());
    }

    public a(Object obj) {
        this.f29895a = obj;
        this.f29896b = this.f29895a;
        this.f29897c = b.Init;
        this.f29898d = "";
    }

    public final synchronized Object a() {
        Object obj;
        obj = this.f29895a;
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return obj;
    }

    public final synchronized Object b() {
        Object objA;
        objA = a();
        e();
        return objA;
    }

    public final synchronized Object c() {
        return this.f29895a;
    }

    public final Object d(InterfaceC0409a interfaceC0409a) {
        boolean z10;
        Object objA;
        Object objA2;
        n.g(interfaceC0409a, "provider");
        synchronized (this) {
            b bVar = this.f29897c;
            b bVar2 = b.Success;
            if (bVar == bVar2) {
                return a();
            }
            if (this.f29897c == b.Failure) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.f29898d);
            }
            b bVar3 = this.f29897c;
            b bVar4 = b.Creating;
            boolean z11 = false;
            if (bVar3 != bVar4) {
                this.f29897c = bVar4;
                z10 = true;
            } else {
                z10 = false;
            }
            D d10 = D.f10906a;
            if (z10) {
                try {
                    this.f29895a = interfaceC0409a.get();
                    synchronized (this) {
                        this.f29897c = bVar2;
                        n.e(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        objA = a();
                    }
                    return objA;
                } catch (RuntimeException e10) {
                    synchronized (this) {
                        this.f29897c = b.Failure;
                        this.f29898d = String.valueOf(e10.getMessage());
                        n.e(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        D d11 = D.f10906a;
                        throw new RuntimeException("BridgelessAtomicRef: Failed to create object.", e10);
                    }
                }
            }
            synchronized (this) {
                while (this.f29897c == b.Creating) {
                    try {
                        n.e(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } catch (InterruptedException unused) {
                        z11 = true;
                    }
                }
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                if (this.f29897c == b.Failure) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.f29898d);
                }
                objA2 = a();
            }
            return objA2;
        }
    }

    public final synchronized void e() {
        this.f29895a = this.f29896b;
        this.f29897c = b.Init;
        this.f29898d = "";
    }

    public /* synthetic */ a(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
