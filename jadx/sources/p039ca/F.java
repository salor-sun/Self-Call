package p039ca;

import android.net.Uri;
import android.os.Bundle;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public interface F {

    public static final class a implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Uri uri = (Uri) obj;
            if (uri != null) {
                return N.o(uri);
            }
            return null;
        }
    }

    public static final class b implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            return M.b(M.f27847a, obj, null, true, 2, null);
        }
    }

    public static final class c implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Object[] objArr = (Object[]) obj;
            if (objArr != null) {
                return N.i(objArr, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class d implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            boolean[] zArr = (boolean[]) obj;
            if (zArr != null) {
                return N.j(zArr, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class e implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Bundle bundle = (Bundle) obj;
            if (bundle != null) {
                return N.l(bundle, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class f implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            byte[] bArr = (byte[]) obj;
            if (bArr != null) {
                return FollyDynamicExtensionConverter.INSTANCE.put(bArr);
            }
            return null;
        }
    }

    public static final class g implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Collection collection = (Collection) obj;
            if (collection != null) {
                return N.s(collection);
            }
            return null;
        }
    }

    public static final class h implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            double[] dArr = (double[]) obj;
            if (dArr != null) {
                return N.e(dArr, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class i implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            p322wc.a aVar = (p322wc.a) obj;
            if (aVar != null) {
                return Double.valueOf(p322wc.a.H(aVar.L(), p322wc.d.SECONDS));
            }
            return null;
        }
    }

    public static final class j implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Enum r10 = (Enum) obj;
            if (r10 != null) {
                return N.n(r10);
            }
            return null;
        }
    }

    public static final class k implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            File file = (File) obj;
            if (file != null) {
                return N.p(file);
            }
            return null;
        }
    }

    public static final class l implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            float[] fArr = (float[]) obj;
            if (fArr != null) {
                return N.f(fArr, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class m implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            int[] iArr = (int[]) obj;
            if (iArr != null) {
                return N.g(iArr, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class n implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Long l10 = (Long) obj;
            if (l10 != null) {
                return Double.valueOf(l10.longValue());
            }
            return null;
        }
    }

    public static final class o implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                return N.u(map);
            }
            return null;
        }
    }

    public static final class p implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Pair pair = (Pair) obj;
            if (pair != null) {
                return N.d(pair, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class r implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            p025ba.i iVar = (p025ba.i) obj;
            if (iVar != null) {
                return iVar.a();
            }
            return null;
        }
    }

    public static final class s implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            Z9.c cVar = (Z9.c) obj;
            if (cVar != null) {
                return N.k(cVar, M.b.f27848a);
            }
            return null;
        }
    }

    public static final class t implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            URI uri = (URI) obj;
            if (uri != null) {
                return N.q(uri);
            }
            return null;
        }
    }

    public static final class u implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            URL url = (URL) obj;
            if (url != null) {
                return N.r(url);
            }
            return null;
        }
    }

    Object a(Object obj);

    public static final class q implements F {
        @Override // p039ca.F
        public Object a(Object obj) {
            return obj;
        }
    }
}
