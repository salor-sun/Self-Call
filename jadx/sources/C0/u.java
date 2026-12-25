package C0;

import android.view.inputmethod.ExtractedText;
import p338y0.P0;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static final ExtractedText a(G g10) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = g10.h();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = g10.h().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = P0.j(g10.g());
        extractedText.selectionEnd = P0.i(g10.g());
        extractedText.flags = !p308vc.q.S(g10.h(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}
