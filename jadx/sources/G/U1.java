package G;

import Ac.AbstractC0653e;
import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import Q.AbstractC1227h;
import Q.AbstractC1231l;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class U1 {

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f5745A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private /* synthetic */ Object f5746B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ p012ab.a f5747C;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f5748u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f5749v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f5750w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f5751x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f5752y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f5753z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p012ab.a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f5747C = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D D(p225q.P p10, Object obj) {
            if (obj instanceof Q.W) {
                ((Q.W) obj).t(AbstractC1227h.a(4));
            }
            p10.h(obj);
            return Ma.D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:20:0x005a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x005c A[LOOP:0: B:7:0x0019->B:21:0x005c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:40:0x0091 A[SYNTHETIC] */
        public static final Ma.D E(p364zc.g gVar, Set set, AbstractC1231l abstractC1231l) {
            if (set instanceof I.e) {
                p225q.b0 b0VarA = ((I.e) set).a();
                Object[] objArr = b0VarA.f41724b;
                long[] jArr = b0VarA.f41723a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    loop0: while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    Object obj = objArr[(i10 << 3) + i12];
                                    if (!(obj instanceof Q.W) || ((Q.W) obj).m(AbstractC1227h.a(4))) {
                                        break loop0;
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i11 == 8) {
                                if (i10 != length) {
                                    i10++;
                                }
                            }
                        } else if (i10 != length) {
                            i10++;
                        }
                    }
                    gVar.d(set);
                }
            } else {
                Set set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    for (Object obj2 : set2) {
                        if (!(obj2 instanceof Q.W) || ((Q.W) obj2).m(AbstractC1227h.a(4))) {
                            gVar.d(set);
                        }
                    }
                }
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            return ((a) m(interfaceC0652d, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f5747C, eVar);
            aVar.f5746B = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e2 A[Catch: all -> 0x0055, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fa A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0119 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x013a  */
        /* JADX WARN: Path cross not found for [B:42:0x00fa, B:58:0x0139], limit reached: 75 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 335
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: G.U1.a.t(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000b->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public static final boolean b(p225q.P p10, Set set) {
        Object[] objArr = p10.f41724b;
        long[] jArr = p10.f41723a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && set.contains(objArr[(i10 << 3) + i12])) {
                            return true;
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return false;
    }

    public static final InterfaceC0651c c(p012ab.a aVar) {
        return AbstractC0653e.k(new a(aVar, null));
    }
}
