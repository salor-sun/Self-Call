package Xa;

import Na.AbstractC1199u;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class k {
    private static final int a(String str) {
        int iF0;
        char c10 = File.separatorChar;
        int iF1 = p308vc.q.f0(str, c10, 0, false, 4, null);
        if (iF1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c10 || (iF0 = p308vc.q.f0(str, c10, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iF2 = p308vc.q.f0(str, c10, iF0 + 1, false, 4, null);
            return iF2 >= 0 ? iF2 + 1 : str.length();
        }
        if (iF1 > 0 && str.charAt(iF1 - 1) == ':') {
            return iF1 + 1;
        }
        if (iF1 == -1 && p308vc.q.W(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    public static final f b(File file) {
        List listL;
        p026bb.n.g(file, "<this>");
        String path = file.getPath();
        p026bb.n.d(path);
        int iA = a(path);
        String strSubstring = path.substring(0, iA);
        p026bb.n.f(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iA);
        p026bb.n.f(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            listL = AbstractC1199u.l();
        } else {
            List listI0 = p308vc.q.I0(strSubstring2, new char[]{File.separatorChar}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listI0, 10));
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            listL = arrayList;
        }
        return new f(new File(strSubstring), listL);
    }
}
