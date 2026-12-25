package p219p7;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p177m7.i;
import p191n7.a;
import p191n7.f;
import p205o7.InterfaceC2721d;
import p205o7.InterfaceC2728k;

/* JADX INFO: renamed from: p7.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2800g extends AbstractC2796c implements a.f {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C2797d f41317F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Set f41318G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Account f41319H;

    protected AbstractC2800g(Context context, Looper looper, int i10, C2797d c2797d, f.a aVar, f.b bVar) {
        this(context, looper, i10, c2797d, (InterfaceC2721d) aVar, (InterfaceC2728k) bVar);
    }

    private final Set h0(Set set) {
        Set setG0 = g0(set);
        Iterator it = setG0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setG0;
    }

    @Override // p219p7.AbstractC2796c
    protected final Set A() {
        return this.f41318G;
    }

    @Override // n7.a.f
    public Set l() {
        return i() ? this.f41318G : Collections.EMPTY_SET;
    }

    @Override // p219p7.AbstractC2796c
    public final Account s() {
        return this.f41319H;
    }

    @Override // p219p7.AbstractC2796c
    protected Executor u() {
        return null;
    }

    protected AbstractC2800g(Context context, Looper looper, int i10, C2797d c2797d, InterfaceC2721d interfaceC2721d, InterfaceC2728k interfaceC2728k) {
        this(context, looper, AbstractC2801h.a(context), i.k(), i10, c2797d, (InterfaceC2721d) AbstractC2807n.f(interfaceC2721d), (InterfaceC2728k) AbstractC2807n.f(interfaceC2728k));
    }

    protected AbstractC2800g(Context context, Looper looper, AbstractC2801h abstractC2801h, i iVar, int i10, C2797d c2797d, InterfaceC2721d interfaceC2721d, InterfaceC2728k interfaceC2728k) {
        super(context, looper, abstractC2801h, iVar, i10, interfaceC2721d == null ? null : new B(interfaceC2721d), interfaceC2728k != null ? new C(interfaceC2728k) : null, c2797d.h());
        this.f41317F = c2797d;
        this.f41319H = c2797d.a();
        this.f41318G = h0(c2797d.c());
    }

    protected Set g0(Set set) {
        return set;
    }
}
