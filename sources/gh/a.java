package gh;

import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.source.applicant.b;
import java.io.File;
import java.util.Map;
import kotlin.coroutines.d;

public final /* synthetic */ class a {
    public static /* synthetic */ Object a(b bVar, String str, String str2, File file, String str3, IdentitySide identitySide, Map map, DocumentType documentType, d dVar, int i10, Object obj) {
        IdentitySide identitySide2;
        Map map2;
        DocumentType documentType2;
        if (obj == null) {
            if ((i10 & 16) != 0) {
                identitySide2 = null;
            } else {
                identitySide2 = identitySide;
            }
            if ((i10 & 32) != 0) {
                map2 = n0.i();
            } else {
                map2 = map;
            }
            if ((i10 & 64) != 0) {
                documentType2 = null;
            } else {
                documentType2 = documentType;
            }
            return bVar.a(str, str2, file, str3, identitySide2, map2, documentType2, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadFile");
    }
}
