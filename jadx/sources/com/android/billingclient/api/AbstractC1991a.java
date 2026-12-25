package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.concurrent.ExecutorService;
import p327x3.C3097b;
import p327x3.C3111p;
import p327x3.C3115u;
import p327x3.InterfaceC3098c;
import p327x3.InterfaceC3104i;
import p327x3.InterfaceC3105j;
import p327x3.InterfaceC3112q;
import p327x3.InterfaceC3113s;
import p327x3.InterfaceC3120z;

/* JADX INFO: renamed from: com.android.billingclient.api.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1991a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a, reason: collision with other inner class name */
    public static final class C0380a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile C1998h f28023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f28024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile p327x3.C f28025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile p327x3.E f28026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile InterfaceC3113s f28027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private volatile boolean f28028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile boolean f28029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f28030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f28031i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile boolean f28032j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private volatile boolean f28033k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile boolean f28034l;

        /* synthetic */ C0380a(Context context, p327x3.F f10) {
            this.f28024b = context;
        }

        private final boolean d() {
            try {
                Context context = this.f28024b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e10);
                return false;
            }
        }

        public AbstractC1991a a() {
            Context context = this.f28024b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f28025c == null) {
                if (this.f28026d != null || this.f28033k) {
                    throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling user choice billing or billing choice.");
                }
                if (this.f28028f || this.f28029g || this.f28030h || this.f28031i || this.f28032j) {
                    return d() ? new X(null, context, null, null, this) : new C1992b(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f28023a == null || !this.f28023a.a()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f28025c == null) {
                C1998h c1998h = this.f28023a;
                return d() ? new X((String) null, c1998h, context, (p327x3.Q) null, (Z) null, (ExecutorService) null, this) : new C1992b((String) null, c1998h, context, (p327x3.Q) null, (Z) null, (ExecutorService) null, this);
            }
            if (this.f28026d == null && this.f28027e == null) {
                C1998h c1998h2 = this.f28023a;
                p327x3.C c10 = this.f28025c;
                return d() ? new X((String) null, c1998h2, context, c10, (Z) null, (ExecutorService) null, this) : new C1992b((String) null, c1998h2, context, c10, (Z) null, (ExecutorService) null, this);
            }
            C1998h c1998h3 = this.f28023a;
            p327x3.C c11 = this.f28025c;
            p327x3.E e10 = this.f28026d;
            InterfaceC3113s interfaceC3113s = this.f28027e;
            return d() ? new X(null, c1998h3, context, c11, e10, interfaceC3113s, null, null, this) : new C1992b(null, c1998h3, context, c11, e10, interfaceC3113s, null, null, this);
        }

        public C0380a b(C1998h c1998h) {
            this.f28023a = c1998h;
            return this;
        }

        public C0380a c(p327x3.C c10) {
            this.f28025c = c10;
            return this;
        }
    }

    public static C0380a g(Context context) {
        return new C0380a(context, null);
    }

    public abstract void a(C3097b c3097b, InterfaceC3098c interfaceC3098c);

    public abstract void b(C3111p c3111p, InterfaceC3112q interfaceC3112q);

    public abstract void c();

    public abstract void d(C3115u c3115u, InterfaceC3105j interfaceC3105j);

    public abstract boolean e();

    public abstract C1995e f(Activity activity, C1994d c1994d);

    public abstract void h(C2000j c2000j, InterfaceC3120z interfaceC3120z);

    public abstract void i(p327x3.D d10, p327x3.B b10);

    public abstract void j(InterfaceC3104i interfaceC3104i);
}
