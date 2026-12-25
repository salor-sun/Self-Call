package p253s;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2969s f42752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC2968q f42753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractC2968q f42754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AbstractC2968q f42755d;

    public static final class a implements InterfaceC2969s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2976z f42756a;

        a(InterfaceC2976z interfaceC2976z) {
            this.f42756a = interfaceC2976z;
        }

        @Override // p253s.InterfaceC2969s
        public InterfaceC2976z get(int i10) {
            return this.f42756a;
        }
    }

    public u0(InterfaceC2969s interfaceC2969s) {
        this.f42752a = interfaceC2969s;
    }

    @Override // p253s.q0
    public long b(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        int iB = abstractC2968q.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            jMax = Math.max(jMax, this.f42752a.get(i10).e(abstractC2968q.a(i10), abstractC2968q2.a(i10), abstractC2968q3.a(i10)));
        }
        return jMax;
    }

    @Override // p253s.q0
    public AbstractC2968q c(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        if (this.f42754c == null) {
            this.f42754c = r.g(abstractC2968q3);
        }
        AbstractC2968q abstractC2968q4 = this.f42754c;
        if (abstractC2968q4 == null) {
            n.t("velocityVector");
            abstractC2968q4 = null;
        }
        int iB = abstractC2968q4.b();
        for (int i10 = 0; i10 < iB; i10++) {
            AbstractC2968q abstractC2968q5 = this.f42754c;
            if (abstractC2968q5 == null) {
                n.t("velocityVector");
                abstractC2968q5 = null;
            }
            abstractC2968q5.e(i10, this.f42752a.get(i10).d(j10, abstractC2968q.a(i10), abstractC2968q2.a(i10), abstractC2968q3.a(i10)));
        }
        AbstractC2968q abstractC2968q6 = this.f42754c;
        if (abstractC2968q6 != null) {
            return abstractC2968q6;
        }
        n.t("velocityVector");
        return null;
    }

    @Override // p253s.q0
    public AbstractC2968q d(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        if (this.f42753b == null) {
            this.f42753b = r.g(abstractC2968q);
        }
        AbstractC2968q abstractC2968q4 = this.f42753b;
        if (abstractC2968q4 == null) {
            n.t("valueVector");
            abstractC2968q4 = null;
        }
        int iB = abstractC2968q4.b();
        for (int i10 = 0; i10 < iB; i10++) {
            AbstractC2968q abstractC2968q5 = this.f42753b;
            if (abstractC2968q5 == null) {
                n.t("valueVector");
                abstractC2968q5 = null;
            }
            abstractC2968q5.e(i10, this.f42752a.get(i10).c(j10, abstractC2968q.a(i10), abstractC2968q2.a(i10), abstractC2968q3.a(i10)));
        }
        AbstractC2968q abstractC2968q6 = this.f42753b;
        if (abstractC2968q6 != null) {
            return abstractC2968q6;
        }
        n.t("valueVector");
        return null;
    }

    @Override // p253s.q0
    public AbstractC2968q g(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        if (this.f42755d == null) {
            this.f42755d = r.g(abstractC2968q3);
        }
        AbstractC2968q abstractC2968q4 = this.f42755d;
        if (abstractC2968q4 == null) {
            n.t("endVelocityVector");
            abstractC2968q4 = null;
        }
        int iB = abstractC2968q4.b();
        for (int i10 = 0; i10 < iB; i10++) {
            AbstractC2968q abstractC2968q5 = this.f42755d;
            if (abstractC2968q5 == null) {
                n.t("endVelocityVector");
                abstractC2968q5 = null;
            }
            abstractC2968q5.e(i10, this.f42752a.get(i10).b(abstractC2968q.a(i10), abstractC2968q2.a(i10), abstractC2968q3.a(i10)));
        }
        AbstractC2968q abstractC2968q6 = this.f42755d;
        if (abstractC2968q6 != null) {
            return abstractC2968q6;
        }
        n.t("endVelocityVector");
        return null;
    }

    public u0(InterfaceC2976z interfaceC2976z) {
        this(new a(interfaceC2976z));
    }
}
