package p070ec;

import Lb.r;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.S;

/* JADX INFO: renamed from: ec.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2381x {

    /* JADX INFO: renamed from: ec.x$a */
    public static final class a implements InterfaceC2381x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f34786a = new a();

        private a() {
        }

        @Override // p070ec.InterfaceC2381x
        public S a(r rVar, String str, AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
            n.g(rVar, "proto");
            n.g(str, "flexibleId");
            n.g(abstractC2530d0, "lowerBound");
            n.g(abstractC2530d1, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    S a(r rVar, String str, AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1);
}
