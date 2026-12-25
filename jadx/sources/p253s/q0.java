package p253s;

/* JADX INFO: loaded from: classes.dex */
public interface q0 {
    boolean a();

    long b(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3);

    AbstractC2968q c(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3);

    AbstractC2968q d(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3);

    default AbstractC2968q g(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return c(b(abstractC2968q, abstractC2968q2, abstractC2968q3), abstractC2968q, abstractC2968q2, abstractC2968q3);
    }
}
