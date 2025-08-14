package com.pokerstars.mpbba.impl;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.impl.utils.NotificationsBundleUtils;
import com.pokerstars.mpsrv.ActionRequest;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Cashier;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.LastLoginInfo;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.OfflineEvents;
import com.pokerstars.mpsrv.PYRAccountReinstateType;
import com.pokerstars.mpsrv.PYRAccountValidationEventType;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.PYRLocationPermissionMissing;
import com.pokerstars.mpsrv.PYRMiniGameType;
import com.pokerstars.mpsrv.PYRRequestTrigger;
import com.pokerstars.mpsrv.PYRSWClientSWFlags;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.SessionStatus;
import com.pokerstars.mpsrv.Subscription;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.VectorLimitInfo;
import com.pokerstars.mpsrv.VectorString;
import java.math.BigInteger;

public abstract class AsyncRequestHandlerImpl {
    private AuthenticationListener authenticationListener = new AuthenticationListener();
    private AuthorizationListener authorizationListener = new AuthorizationListener();
    private CashierListener cashierListener = new CashierListener();
    private long freeSpinsRequestId;
    private long instantBonusRequestId;
    private long miniGamesRequestId;
    private PresentationRequestsNotificationListener presentationRequestsNotificationListener = new PresentationRequestsNotificationListener();
    private RegulatorListener regulatorListener = new RegulatorListener();
    private SubscriptionListener subscriptionListener = new SubscriptionListener();

    /* renamed from: com.pokerstars.mpbba.impl.AsyncRequestHandlerImpl$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions;
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType;

        /* JADX WARNING: Can't wrap try/catch for region: R(170:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|(2:81|82)|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(171:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|(2:81|82)|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(172:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(173:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(174:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(175:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(176:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(177:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|(3:213|214|216)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(180:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(181:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(182:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(183:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(184:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(185:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(186:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(187:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(189:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(190:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(191:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(192:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|49|50|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(193:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|49|50|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Can't wrap try/catch for region: R(194:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|216) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:101:0x015c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:103:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:105:0x0174 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:107:0x0180 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:109:0x018c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:111:0x0198 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:113:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:115:0x01b0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:117:0x01bc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:119:0x01c8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:121:0x01d4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x01e0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:125:0x01ec */
        /* JADX WARNING: Missing exception handler attribute for start block: B:127:0x01f8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:129:0x0204 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:131:0x0210 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:133:0x021c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:139:0x0239 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:141:0x0243 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:143:0x024d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:145:0x0257 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:147:0x0261 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:149:0x026b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:151:0x0275 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:153:0x027f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:155:0x0289 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:157:0x0293 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:159:0x029d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:161:0x02a7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:163:0x02b1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:165:0x02bb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:167:0x02c5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:169:0x02d1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:171:0x02db */
        /* JADX WARNING: Missing exception handler attribute for start block: B:173:0x02e5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:175:0x02ef */
        /* JADX WARNING: Missing exception handler attribute for start block: B:177:0x02f9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:179:0x0303 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:181:0x030d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:183:0x0319 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:185:0x0325 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:187:0x0331 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:189:0x033d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:191:0x0349 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:193:0x0355 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:195:0x0361 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:197:0x036d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:199:0x0379 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:201:0x0385 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:203:0x0391 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:205:0x039d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:207:0x03a9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:209:0x03b5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:211:0x03c1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:213:0x03cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:87:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:89:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:93:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:99:0x0150 */
        static {
            /*
                com.pokerstars.mpsrv.PYRActionRequestType[] r0 = com.pokerstars.mpsrv.PYRActionRequestType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType = r0
                r1 = 1
                com.pokerstars.mpsrv.PYRActionRequestType r2 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_AccountRevalidation     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRActionRequestType r3 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_SelfExcludedNotice     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRActionRequestType r4 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_EmailValidation     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRActionRequestType r5 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_EULA     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpsrv.PYRActionRequestType r6 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_PendingFunds     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpsrv.PYRActionRequestType r7 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_RealMoneyForm     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpsrv.PYRActionRequestType r8 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ChangePassword     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                r7 = 8
                int[] r8 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.pokerstars.mpsrv.PYRActionRequestType r9 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_Message     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r8[r9] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                r8 = 9
                int[] r9 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x006c }
                com.pokerstars.mpsrv.PYRActionRequestType r10 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_MigrationWizard     // Catch:{ NoSuchFieldError -> 0x006c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r9[r10] = r8     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                r9 = 10
                int[] r10 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpsrv.PYRActionRequestType r11 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_WebMigration     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r10[r11] = r9     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                r10 = 11
                int[] r11 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.pokerstars.mpsrv.PYRActionRequestType r12 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_MigrationWithAccountCreation     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r11[r12] = r10     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                r11 = 12
                int[] r12 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.pokerstars.mpsrv.PYRActionRequestType r13 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ForceAccountCreation     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r12[r13] = r11     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                r12 = 13
                int[] r13 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x009c }
                com.pokerstars.mpsrv.PYRActionRequestType r14 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_MigrationDownload     // Catch:{ NoSuchFieldError -> 0x009c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r13[r14] = r12     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                r13 = 14
                int[] r14 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.pokerstars.mpsrv.PYRActionRequestType r15 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_CasinoSessionReminderSettings     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r15 = r15.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r14[r15] = r13     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                r14 = 15
                int[] r15 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.pokerstars.mpsrv.PYRActionRequestType r16 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_SelfExclusionForceCashout     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r16 = r16.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r15[r16] = r14     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                r15 = 16
                int[] r16 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.pokerstars.mpsrv.PYRActionRequestType r17 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ForceCashout     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r17 = r17.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r16[r17] = r15     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                r16 = 17
                int[] r17 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.pokerstars.mpsrv.PYRActionRequestType r18 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_GeoIpError     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r18 = r18.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r17[r18] = r16     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                r17 = 18
                int[] r18 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.pokerstars.mpsrv.PYRActionRequestType r19 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_Relogin     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r19 = r19.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r18[r19] = r17     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                r18 = 19
                int[] r19 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.pokerstars.mpsrv.PYRActionRequestType r20 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_LifeTimeDepositLimitDialog     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r20 = r20.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r19[r20] = r18     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                r19 = 20
                int[] r20 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.pokerstars.mpsrv.PYRActionRequestType r21 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ForceClientLogout     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r21 = r21.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r20[r21] = r19     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                r20 = 21
                int[] r21 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.pokerstars.mpsrv.PYRActionRequestType r22 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_LogoutAndShowMessage     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r22 = r22.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r21[r22] = r20     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                r21 = 22
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_AdminInfoMessage     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r22[r23] = r21     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ConfirmLimits     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r24 = 23
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_WeakPassword     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r24 = 24
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x012c }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_SMS_Validation     // Catch:{ NoSuchFieldError -> 0x012c }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r24 = 25
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_AgeVerification     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r24 = 26
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_DataIntegrityCheck     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r24 = 27
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_RGReminder     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r24 = 28
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x015c }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_CvlNotification     // Catch:{ NoSuchFieldError -> 0x015c }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r24 = 29
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ReactivateDormantAccount     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r24 = 30
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_BannedByRegualator     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r24 = 31
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ConfirmAccountDetails     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r24 = 32
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x018c }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ValueProposition     // Catch:{ NoSuchFieldError -> 0x018c }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r24 = 33
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_CompleteAccountVerification     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r24 = 34
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ShowRAMViaGenericMode     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r24 = 35
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ShowSWViaGenericMode     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r24 = 36
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_AMLVerified     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r24 = 37
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01c8 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_AccountSummary     // Catch:{ NoSuchFieldError -> 0x01c8 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c8 }
                r24 = 38
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01c8 }
            L_0x01c8:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01d4 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_PreventLogin     // Catch:{ NoSuchFieldError -> 0x01d4 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d4 }
                r24 = 39
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01d4 }
            L_0x01d4:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01e0 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_VerifyWithdrawalMethod     // Catch:{ NoSuchFieldError -> 0x01e0 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e0 }
                r24 = 40
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01e0 }
            L_0x01e0:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01ec }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_SENotification     // Catch:{ NoSuchFieldError -> 0x01ec }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ec }
                r24 = 41
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01ec }
            L_0x01ec:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x01f8 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ShowUkaYoungUserDialog     // Catch:{ NoSuchFieldError -> 0x01f8 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f8 }
                r24 = 42
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x01f8 }
            L_0x01f8:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0204 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ShowReinstateDialog     // Catch:{ NoSuchFieldError -> 0x0204 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0204 }
                r24 = 43
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0204 }
            L_0x0204:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0210 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_LugasActiveNotification     // Catch:{ NoSuchFieldError -> 0x0210 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0210 }
                r24 = 44
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0210 }
            L_0x0210:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x021c }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_NoActionRequired     // Catch:{ NoSuchFieldError -> 0x021c }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x021c }
                r24 = 45
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x021c }
            L_0x021c:
                int[] r22 = $SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType     // Catch:{ NoSuchFieldError -> 0x0228 }
                com.pokerstars.mpsrv.PYRActionRequestType r23 = com.pokerstars.mpsrv.PYRActionRequestType.PYRA_ChangePasswordReminder     // Catch:{ NoSuchFieldError -> 0x0228 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0228 }
                r24 = 46
                r22[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0228 }
            L_0x0228:
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions[] r15 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.values()
                int r15 = r15.length
                int[] r15 = new int[r15]
                $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions = r15
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r23 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.WEB_RMF     // Catch:{ NoSuchFieldError -> 0x0239 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0239 }
                r15[r23] = r1     // Catch:{ NoSuchFieldError -> 0x0239 }
            L_0x0239:
                int[] r1 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0243 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r15 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.MIGRATION     // Catch:{ NoSuchFieldError -> 0x0243 }
                int r15 = r15.ordinal()     // Catch:{ NoSuchFieldError -> 0x0243 }
                r1[r15] = r0     // Catch:{ NoSuchFieldError -> 0x0243 }
            L_0x0243:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x024d }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.DEPOSIT_LIMIT     // Catch:{ NoSuchFieldError -> 0x024d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x024d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x024d }
            L_0x024d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0257 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.CONTACT_SUPPORT     // Catch:{ NoSuchFieldError -> 0x0257 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0257 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0257 }
            L_0x0257:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0261 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.SEND_DOCUMENTS     // Catch:{ NoSuchFieldError -> 0x0261 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0261 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0261 }
            L_0x0261:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x026b }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.EMAIL_NOT_VERIFIED     // Catch:{ NoSuchFieldError -> 0x026b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x026b }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x026b }
            L_0x026b:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0275 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.CHEST_ANIMATION     // Catch:{ NoSuchFieldError -> 0x0275 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0275 }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x0275 }
            L_0x0275:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x027f }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.STARS_REWARDS_OPT_IN     // Catch:{ NoSuchFieldError -> 0x027f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x027f }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x027f }
            L_0x027f:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0289 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.STARS_REWARDS_INFO     // Catch:{ NoSuchFieldError -> 0x0289 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0289 }
                r0[r1] = r8     // Catch:{ NoSuchFieldError -> 0x0289 }
            L_0x0289:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0293 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_VIP     // Catch:{ NoSuchFieldError -> 0x0293 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0293 }
                r0[r1] = r9     // Catch:{ NoSuchFieldError -> 0x0293 }
            L_0x0293:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x029d }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_STARS_PIN     // Catch:{ NoSuchFieldError -> 0x029d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x029d }
                r0[r1] = r10     // Catch:{ NoSuchFieldError -> 0x029d }
            L_0x029d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02a7 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_ONE_TIME_PIN     // Catch:{ NoSuchFieldError -> 0x02a7 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02a7 }
                r0[r1] = r11     // Catch:{ NoSuchFieldError -> 0x02a7 }
            L_0x02a7:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02b1 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_CHEST_WITH_ID     // Catch:{ NoSuchFieldError -> 0x02b1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02b1 }
                r0[r1] = r12     // Catch:{ NoSuchFieldError -> 0x02b1 }
            L_0x02b1:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02bb }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_STARS_REWARDS_CHESTS_LIST     // Catch:{ NoSuchFieldError -> 0x02bb }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02bb }
                r0[r1] = r13     // Catch:{ NoSuchFieldError -> 0x02bb }
            L_0x02bb:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02c5 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.HANDLE_URL     // Catch:{ NoSuchFieldError -> 0x02c5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02c5 }
                r0[r1] = r14     // Catch:{ NoSuchFieldError -> 0x02c5 }
            L_0x02c5:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02d1 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_CASHIER     // Catch:{ NoSuchFieldError -> 0x02d1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02d1 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02d1 }
            L_0x02d1:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02db }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.NETVERIFY     // Catch:{ NoSuchFieldError -> 0x02db }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02db }
                r0[r1] = r16     // Catch:{ NoSuchFieldError -> 0x02db }
            L_0x02db:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02e5 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_MINI_GAME     // Catch:{ NoSuchFieldError -> 0x02e5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02e5 }
                r0[r1] = r17     // Catch:{ NoSuchFieldError -> 0x02e5 }
            L_0x02e5:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02ef }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_MIGRATION_DOWNLOAD_PAGE     // Catch:{ NoSuchFieldError -> 0x02ef }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02ef }
                r0[r1] = r18     // Catch:{ NoSuchFieldError -> 0x02ef }
            L_0x02ef:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x02f9 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_MIGRATION_CONFIRMATION_PAGE     // Catch:{ NoSuchFieldError -> 0x02f9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02f9 }
                r0[r1] = r19     // Catch:{ NoSuchFieldError -> 0x02f9 }
            L_0x02f9:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0303 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.AVC_RESULT     // Catch:{ NoSuchFieldError -> 0x0303 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0303 }
                r0[r1] = r20     // Catch:{ NoSuchFieldError -> 0x0303 }
            L_0x0303:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x030d }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_ICE     // Catch:{ NoSuchFieldError -> 0x030d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x030d }
                r0[r1] = r21     // Catch:{ NoSuchFieldError -> 0x030d }
            L_0x030d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0319 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.PROMO_AFTER_REGISTRATION     // Catch:{ NoSuchFieldError -> 0x0319 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0319 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0319 }
            L_0x0319:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0325 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.CASHIER_DEPOSIT     // Catch:{ NoSuchFieldError -> 0x0325 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0325 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0325 }
            L_0x0325:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0331 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.SIGN_UP     // Catch:{ NoSuchFieldError -> 0x0331 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0331 }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0331 }
            L_0x0331:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x033d }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.CASHIER_CASHOUT     // Catch:{ NoSuchFieldError -> 0x033d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x033d }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x033d }
            L_0x033d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0349 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.VERIFY_EMAIL     // Catch:{ NoSuchFieldError -> 0x0349 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0349 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0349 }
            L_0x0349:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0355 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_TWITCH     // Catch:{ NoSuchFieldError -> 0x0355 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0355 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0355 }
            L_0x0355:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0361 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_NEW_STARS_WEB_SCREEN     // Catch:{ NoSuchFieldError -> 0x0361 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0361 }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0361 }
            L_0x0361:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x036d }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.LOGIN     // Catch:{ NoSuchFieldError -> 0x036d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x036d }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x036d }
            L_0x036d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0379 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_ACCOUNT_MANAGEMENT_SCREEN     // Catch:{ NoSuchFieldError -> 0x0379 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0379 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0379 }
            L_0x0379:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0385 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.LOGOUT_AND_SHOW_MESSAGE     // Catch:{ NoSuchFieldError -> 0x0385 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0385 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0385 }
            L_0x0385:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x0391 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.GENERIC_MESSAGE     // Catch:{ NoSuchFieldError -> 0x0391 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0391 }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0391 }
            L_0x0391:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x039d }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_LIVE_PERSON     // Catch:{ NoSuchFieldError -> 0x039d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x039d }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x039d }
            L_0x039d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x03a9 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.CASHIER_HISTORY     // Catch:{ NoSuchFieldError -> 0x03a9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03a9 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03a9 }
            L_0x03a9:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x03b5 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.MIT_ID_SCREEN     // Catch:{ NoSuchFieldError -> 0x03b5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03b5 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03b5 }
            L_0x03b5:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x03c1 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_ID_SCAN     // Catch:{ NoSuchFieldError -> 0x03c1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03c1 }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03c1 }
            L_0x03c1:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x03cd }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_TIER_UP_DOWN     // Catch:{ NoSuchFieldError -> 0x03cd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03cd }
                r2 = 38
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03cd }
            L_0x03cd:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions     // Catch:{ NoSuchFieldError -> 0x03d9 }
                com.pokerstars.mpbba.impl.utils.Notifications$PresentationActions r1 = com.pokerstars.mpbba.impl.utils.Notifications.PresentationActions.OPEN_PLAID     // Catch:{ NoSuchFieldError -> 0x03d9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03d9 }
                r2 = 39
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03d9 }
            L_0x03d9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.AsyncRequestHandlerImpl.AnonymousClass1.<clinit>():void");
        }
    }

    private class AuthenticationListener extends Authentication.Listener {
        private AuthenticationListener() {
        }

        public void onAccountValidationReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10) {
            AsyncRequestHandlerImpl.this.onAccountValidationReminder(str, str2, str3, z10);
        }

        public void onActionRequested(@NonNull ActionRequest actionRequest) {
            VectorLimitInfo vectorLimitInfo;
            Logger.log(true, "AuthenticationListener.onActionRequested() " + actionRequest.getActionType().name());
            String title = actionRequest.getTitle();
            String message = actionRequest.getMessage();
            VectorString payload = actionRequest.getPayload();
            switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRActionRequestType[actionRequest.getActionType().ordinal()]) {
                case 1:
                    AsyncRequestHandlerImpl.this.onAccountValidation(title, message);
                    return;
                case 2:
                    AsyncRequestHandlerImpl.this.onSelfExclude(title, message);
                    return;
                case 3:
                    AsyncRequestHandlerImpl.this.onEmailValidation(title, message);
                    return;
                case 4:
                    AsyncRequestHandlerImpl.this.onEulaValidation(message);
                    return;
                case 5:
                    AsyncRequestHandlerImpl.this.onPendingFounds();
                    return;
                case 6:
                    AsyncRequestHandlerImpl.this.onRealMoneyForm((String) null, (Fragment) null);
                    return;
                case 7:
                    AsyncRequestHandlerImpl.this.onChangePassword();
                    return;
                case 8:
                    AsyncRequestHandlerImpl.this.onServerMessage(title, message);
                    return;
                case 9:
                    AsyncRequestHandlerImpl.this.onMigrationWarning(title, message, (Fragment) null);
                    return;
                case 10:
                    AsyncRequestHandlerImpl.this.onWebMigration((Fragment) null);
                    return;
                case 11:
                    AsyncRequestHandlerImpl.this.onMigrationWithAccountCreation(title, (Fragment) null);
                    return;
                case 12:
                    AsyncRequestHandlerImpl.this.onForceAccountCreation(title, message, (Fragment) null);
                    return;
                case 13:
                    AsyncRequestHandlerImpl.this.onOpenMigrationDownloadPage(title, message, Authentication.getDownloadSiteId(), (Fragment) null);
                    return;
                case 14:
                    AsyncRequestHandlerImpl.this.onCasinoSessionReminderSettings();
                    return;
                case 15:
                    AsyncRequestHandlerImpl.this.onSelfExcludeCashout(title, message);
                    return;
                case 16:
                    AsyncRequestHandlerImpl.this.onPlayerForceCashout();
                    return;
                case 18:
                    AsyncRequestHandlerImpl.this.onReloginRequest();
                    return;
                case 19:
                    AsyncRequestHandlerImpl.this.onLifeTimeDepositLimit(message);
                    return;
                case 20:
                    if (payload == null || payload.size() <= 0) {
                        AsyncRequestHandlerImpl.this.onForceClientLogout(title, message);
                        return;
                    }
                    AsyncRequestHandlerImpl.this.onOpenAccountManagementScreen((Fragment) null, WebRamFragment.getGenericSWBundle(payload.get(0), (long) PYRSWClientSWFlags.PYRSWC_Logout.ordinal(), false, false), Navigator.DialogPriority.TOP);
                    return;
                case 21:
                    AsyncRequestHandlerImpl.this.onLogoutAndShowMessage(title, message);
                    return;
                case 22:
                    AsyncRequestHandlerImpl.this.onAdminInfoMessage(title, message);
                    return;
                case 23:
                    AsyncRequestHandlerImpl.this.onConfirmLimits(message);
                    return;
                case 24:
                    AsyncRequestHandlerImpl.this.onWeakPassword();
                    return;
                case 25:
                    AsyncRequestHandlerImpl.this.onSmsValidation();
                    return;
                case 26:
                case 27:
                    AsyncRequestHandlerImpl.this.onRealMoneyForm(message, (Fragment) null);
                    return;
                case 28:
                    AsyncRequestHandlerImpl.this.onRGReminder(title, message);
                    return;
                case 29:
                    AsyncRequestHandlerImpl.this.onCvlNotification(title, message);
                    return;
                case 30:
                    AsyncRequestHandlerImpl.this.onReactivateDormantAccountMessage(title, message);
                    return;
                case 31:
                    AsyncRequestHandlerImpl.this.onBannedByRegualtor(message);
                    return;
                case 32:
                    AsyncRequestHandlerImpl.this.onConfirmAccountDetails((Fragment) null);
                    return;
                case 33:
                    AsyncRequestHandlerImpl.this.onValueProposition(actionRequest.getMessage(), (Fragment) null);
                    return;
                case 34:
                    AsyncRequestHandlerImpl.this.onCompleteAccountVerification(actionRequest.getMessage(), (Fragment) null);
                    return;
                case 35:
                    AsyncRequestHandlerImpl.this.onShowRAMViaGenericMode(actionRequest.getMessage(), (Fragment) null);
                    return;
                case 36:
                    if (payload != null && payload.size() >= 2) {
                        AsyncRequestHandlerImpl.this.onOpenAccountManagementScreen((Fragment) null, WebRamFragment.getGenericSWBundle(payload.get(0), AsyncRequestHandlerImpl.getStringToLong(payload.get(1)), true, false), Navigator.DialogPriority.ELEVATED);
                        return;
                    }
                    return;
                case 37:
                    AsyncRequestHandlerImpl.this.onOpenAccountManagementScreen((Fragment) null, WebRamFragment.addModeToBundle((Bundle) null, WebComponentsEnums.WebRamMode.AML_VERIFIED), Navigator.DialogPriority.REGULAR);
                    return;
                case 38:
                    AsyncRequestHandlerImpl.this.onAccountSummaryMessage(actionRequest.getMessage());
                    return;
                case 39:
                    AsyncRequestHandlerImpl.this.onPreventLogin(title, message);
                    return;
                case 40:
                    AsyncRequestHandlerImpl.this.onVerifyWithdrawalMethod((Fragment) null);
                    return;
                case 41:
                    if (payload != null && payload.size() >= 2) {
                        AsyncRequestHandlerImpl.this.onOpenAccountManagementScreen((Fragment) null, WebRamFragment.getSENotificationsBundle(payload.get(0), AsyncRequestHandlerImpl.getStringToLong(payload.get(1))), Navigator.DialogPriority.ELEVATED);
                        return;
                    }
                    return;
                case 42:
                    if (payload == null || payload.size() < 3) {
                        vectorLimitInfo = null;
                    } else {
                        vectorLimitInfo = new VectorLimitInfo();
                        String str = payload.get(2);
                        vectorLimitInfo.add(new LimitInfo(PYRLimitType.PYRLT_DailyNetDepositLimit, AsyncRequestHandlerImpl.getStringToLong(payload.get(0)), str));
                        vectorLimitInfo.add(new LimitInfo(PYRLimitType.PYRLT_MonthlyNetDepositLimit, AsyncRequestHandlerImpl.getStringToLong(payload.get(1)), str));
                    }
                    AsyncRequestHandlerImpl.this.onShowUkaYoungUserDialog(actionRequest.getTitle(), actionRequest.getMessage(), vectorLimitInfo, (Fragment) null);
                    return;
                case 43:
                    if (payload != null && payload.size() > 0) {
                        try {
                            AsyncRequestHandlerImpl.this.onShowReinstateDialog(PYRAccountReinstateType.swigToEnum(Integer.valueOf(Integer.parseInt(payload.get(0))).intValue()), (Fragment) null);
                            return;
                        } catch (NumberFormatException e10) {
                            LogUtils.logExceptionWithMessage(false, "Action request payload wrong format", e10);
                            return;
                        }
                    } else {
                        return;
                    }
                case 44:
                    AsyncRequestHandlerImpl.this.onShowLugasDialog();
                    return;
                case 46:
                    AsyncRequestHandlerImpl.this.onChangePasswordReminder(title, message);
                    return;
                default:
                    return;
            }
        }

        public void onAvcReminder(long j10, boolean z10, @NonNull String str, @NonNull PYRAccountValidationEventType pYRAccountValidationEventType) {
            AsyncRequestHandlerImpl.this.onAvcReminder(j10, z10, str, pYRAccountValidationEventType);
        }

        public void onLastLoginInfoUpdated(long j10, @NonNull LastLoginInfo lastLoginInfo) {
            if (j10 == 0 && lastLoginInfo.getMessage().length() > 0) {
                AsyncRequestHandlerImpl.this.onLastLogin("", lastLoginInfo.getMessage());
            }
        }

        public void onLogout(long j10) {
            AsyncRequestHandlerImpl.this.onGeoLocationPending("");
            AsyncRequestHandlerImpl.this.onLogout();
        }

        public void onLogoutMessage(long j10, @NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onLogoutMessage(str, str2);
        }

        public void onLogoutValidationReminder(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            AsyncRequestHandlerImpl.this.onLogoutValidationReminder(j10, str, str2, str3);
        }

        public void onMultiPurposeChestIssued() {
            AsyncRequestHandlerImpl.this.onMultiPurposeChestIssued();
        }

        public void onPlayerBlacklistedNotify(@NonNull Error error, @NonNull String str, @NonNull String str2, boolean z10) {
            AsyncRequestHandlerImpl.this.onPlayerBlacklistedNotify(error, str, str2, z10);
        }

        public void onReactivateDormantAccountError(@NonNull Error error) {
            AsyncRequestHandlerImpl.this.onServerMessage(error.getErrTitle(), error.getErrStr());
        }

        public void onSessionStatus(long j10, PYRRequestTrigger pYRRequestTrigger, @NonNull SessionStatus sessionStatus) {
            AsyncRequestHandlerImpl.this.onSessionStatus(j10, pYRRequestTrigger, sessionStatus);
        }

        public void onShowOfflineEvents(@NonNull OfflineEvents offlineEvents) {
            AsyncRequestHandlerImpl.this.onShowOfflineEvents(offlineEvents);
        }

        public void onUnsolicitedNotification() {
            AsyncRequestHandlerImpl.this.onUnsolicitedNotification();
        }
    }

    private class AuthorizationListener extends Authorization.Listener {
        private AuthorizationListener() {
        }

        public void onGeoLocationError(@NonNull PYRGeoLocationError pYRGeoLocationError, @NonNull String str) {
            AsyncRequestHandlerImpl.this.onGeoLocationPending("");
            AsyncRequestHandlerImpl.this.onGeoLocationError(pYRGeoLocationError, str);
        }

        public void onGeoLocationPending(@NonNull String str) {
            AsyncRequestHandlerImpl.this.onGeoLocationPending(str);
        }

        public void onGeoLocationSuccess() {
            AsyncRequestHandlerImpl.this.onGeoLocationPending("");
        }

        public void onLocationPermissionMissing(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
            AsyncRequestHandlerImpl.this.onGeoLocationPending("");
            AsyncRequestHandlerImpl.this.onLocationPermissionMissing(pYRLocationPermissionMissing);
        }
    }

    private class CashierListener extends Cashier.Listener {
        private CashierListener() {
        }

        public void onFreeSpinsAcceptError(@NonNull Error error) {
            if (AsyncRequestHandlerImpl.this.getFreeSpinsRequestId() == error.getRequestId()) {
                AsyncRequestHandlerImpl.this.onFreeSpinsAcceptError("", error.getErrStr());
            }
        }

        public void onFreeSpinsAwarded(int i10, @NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onFreeSpinsAwarded(i10, str, str2);
        }

        public void onFreeSpinsExpiring(int i10, @NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onFreeSpinsExpiring(i10, str, str2);
        }

        public void onInstantBonuseAcceptError(@NonNull Error error) {
            if (AsyncRequestHandlerImpl.this.getInstantBonusRequestId() == error.getRequestId()) {
                AsyncRequestHandlerImpl.this.onInstantBonuseAcceptError("", error.getErrStr());
            }
        }

        public void onInstantBonuseAwarded(int i10, @NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onInstantBonuseAwarded(i10, str, str2);
        }

        public void onInstantBonuseCleared(@NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onInstantBonuseCleared(str, str2);
        }

        public void onInstantBonuseExpiring(int i10, @NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onInstantBonuseExpiring(i10, str, str2);
        }

        public void onMiniGameTicketAcceptError(@NonNull Error error) {
            if (AsyncRequestHandlerImpl.this.getMiniGamesRequestId() == error.getRequestId()) {
                AsyncRequestHandlerImpl.this.onMiniGameTicketAcceptError("", error.getErrStr());
            }
        }

        public void onMiniGameTicketAwarded(BigInteger bigInteger, long j10, long j11, boolean z10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            AsyncRequestHandlerImpl.this.onMiniGameTicketAwarded(bigInteger, j10, j11, z10, str, str2, str3);
        }

        public void onMiniGameTicketExpiring(@Nullable BigInteger bigInteger, @NonNull String str, @NonNull String str2) {
            AsyncRequestHandlerImpl.this.onMiniGameTicketExpiring(bigInteger, str, str2);
        }
    }

    private class PresentationRequestsNotificationListener implements Notifications.Listener {
        private PresentationRequestsNotificationListener() {
        }

        public void onNotification(@Nullable Bundle bundle, @Nullable Fragment fragment) {
            Class cls = PYRLicense.class;
            if (bundle != null) {
                switch (AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$impl$utils$Notifications$PresentationActions[((Notifications.PresentationActions) BundleCompat.getSerializable(bundle, Notifications.PRESENTATION_ACTION_KEY, Notifications.PresentationActions.class, Notifications.PresentationActions.NONE)).ordinal()]) {
                    case 1:
                        AsyncRequestHandlerImpl.this.onRealMoneyForm((String) null, fragment);
                        return;
                    case 2:
                        AsyncRequestHandlerImpl.this.onHandleMigration(fragment);
                        return;
                    case 3:
                        AsyncRequestHandlerImpl.this.onDepositLimit();
                        return;
                    case 4:
                    case 5:
                        AsyncRequestHandlerImpl.this.onContactSupport(bundle.getString(Notifications.PARAMS_KEY), false, fragment);
                        return;
                    case 6:
                        AsyncRequestHandlerImpl.this.onEmailValidation("", Translation.getEmailValidationWarning());
                        return;
                    case 7:
                        AsyncRequestHandlerImpl.this.onChestAnimation();
                        return;
                    case 8:
                        AsyncRequestHandlerImpl.this.onStarsRewardsOptIn();
                        return;
                    case 9:
                        AsyncRequestHandlerImpl.this.onStarsRewardsInfo();
                        return;
                    case 10:
                        AsyncRequestHandlerImpl.this.onOpenVip(bundle.getString(Notifications.PARAMS_KEY), fragment);
                        return;
                    case 11:
                        AsyncRequestHandlerImpl.this.onOpenStarsPin(fragment);
                        return;
                    case 12:
                        AsyncRequestHandlerImpl.this.onOpenOneTimePin(fragment);
                        return;
                    case 13:
                        AsyncRequestHandlerImpl.this.onOpenChestAnimationWithChestId(bundle.getString(Notifications.PARAMS_KEY), fragment);
                        return;
                    case 14:
                        AsyncRequestHandlerImpl.this.onOpenStarsRewardsChestsList((Fragment) null);
                        return;
                    case 15:
                        String string = bundle.getString(Notifications.PARAMS_KEY);
                        if (!TextUtils.isEmpty(string)) {
                            AsyncRequestHandlerImpl.this.onHandleURL(string, fragment);
                            return;
                        }
                        return;
                    case 16:
                        AsyncRequestHandlerImpl.this.onShowWebCashier(bundle.getString(Notifications.PARAMS_KEY), fragment);
                        return;
                    case 18:
                        PYRMiniGameType pYRMiniGameType = PYRMiniGameType.PYRMT_None;
                        PYRMiniGameType pYRMiniGameType2 = (PYRMiniGameType) BundleCompat.getSerializable(bundle, Notifications.MINI_GAME_TYPE_KEY, PYRMiniGameType.class, pYRMiniGameType);
                        if (pYRMiniGameType2 != pYRMiniGameType) {
                            AsyncRequestHandlerImpl.this.onOpenMiniGame(bundle.getString(Notifications.PARAMS_KEY), pYRMiniGameType2, fragment);
                            return;
                        }
                        return;
                    case 19:
                        AsyncRequestHandlerImpl.this.onOpenMigrationDownloadPage((String) null, (String) null, (PYRLicense) BundleCompat.getSerializable(bundle, Notifications.PARAMS_KEY, cls), fragment);
                        return;
                    case 20:
                        AsyncRequestHandlerImpl.this.onOpenMigrationConfirmationPage((PYRLicense) BundleCompat.getSerializable(bundle, Notifications.PARAMS_KEY, cls), fragment);
                        return;
                    case 21:
                        boolean[] booleanArray = bundle.getBooleanArray(Notifications.PARAMS_KEY);
                        if (booleanArray != null) {
                            AsyncRequestHandlerImpl.this.onAvcResult(booleanArray[0], booleanArray[1], booleanArray[2]);
                            return;
                        }
                        return;
                    case 22:
                        AsyncRequestHandlerImpl.this.onOpenIce(bundle.getString(Notifications.PARAMS_KEY), fragment);
                        return;
                    case 23:
                        AsyncRequestHandlerImpl.this.onPromoAfterRegistration(fragment);
                        return;
                    case 24:
                        AsyncRequestHandlerImpl.this.onOpenCashierDeposit(fragment);
                        return;
                    case 25:
                        AsyncRequestHandlerImpl.this.onOpenSignUp(fragment);
                        return;
                    case 26:
                        AsyncRequestHandlerImpl.this.onOpenCashierCashout(fragment);
                        return;
                    case 27:
                        AsyncRequestHandlerImpl.this.onVerifyEmail(fragment);
                        return;
                    case 28:
                        AsyncRequestHandlerImpl.this.onOpenTwitch(fragment);
                        return;
                    case 29:
                        AsyncRequestHandlerImpl.this.onOpenNewStarsWebScreen(bundle.getString(Notifications.URL_KEY, ""), bundle.getString(Notifications.NAME_KEY, ""), fragment);
                        return;
                    case 30:
                        AsyncRequestHandlerImpl.this.onRequestLogin(fragment);
                        return;
                    case 31:
                        AsyncRequestHandlerImpl.this.onOpenAccountManagementScreen(fragment, bundle, Navigator.DialogPriority.REGULAR);
                        return;
                    case 32:
                        NotificationsBundleUtils.LogOutAndShowMessage logOutAndShowMessage = (NotificationsBundleUtils.LogOutAndShowMessage) BundleCompat.getSerializable(bundle, Notifications.PARAMS_KEY, NotificationsBundleUtils.LogOutAndShowMessage.class);
                        if (logOutAndShowMessage != null) {
                            AsyncRequestHandlerImpl.this.onLogoutAndShowMessage(logOutAndShowMessage.getTitle(), logOutAndShowMessage.getMessage());
                            return;
                        }
                        return;
                    case 33:
                        AsyncRequestHandlerImpl.this.onShowSimpleMessage((Notifications.MessageBoxNotificationData) BundleCompat.getSerializable(bundle, Notifications.PARAMS_KEY, Notifications.MessageBoxNotificationData.class, Notifications.DEFAULT_EMPTY_MESSAGE_BOX_DATA), fragment);
                        return;
                    case 34:
                        AsyncRequestHandlerImpl.this.onOpenLivePerson(bundle.getString(Notifications.PARAMS_KEY), fragment);
                        return;
                    case 35:
                        AsyncRequestHandlerImpl.this.onOpenCashierHistory(fragment);
                        return;
                    case 36:
                        AsyncRequestHandlerImpl.this.onShowMitId(fragment);
                        return;
                    case 37:
                        AsyncRequestHandlerImpl.this.onOpenIdScanVerification(bundle.getBoolean(Notifications.PARAMS_KEY, false));
                        return;
                    case 38:
                        AsyncRequestHandlerImpl.this.onOpenTierUpDown(bundle);
                        return;
                    case 39:
                        AsyncRequestHandlerImpl.this.onOpenPlaid(bundle.getString(Notifications.PARAMS_KEY), fragment);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    private class RegulatorListener extends Regulator.Listener {
        private RegulatorListener() {
        }

        public void onPeriodicSessionReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
            AsyncRequestHandlerImpl.this.onPeriodicSessionReminder(str, str2, str3, str4);
        }

        public void onSetChangePasswordReminderError(Error error) {
            Logger.reportError(error.getErrStr());
            AsyncRequestHandlerImpl.this.onServerMessage("", error.getErrStr());
        }

        public void onPeriodicSessionReminder(@NonNull String str) {
            AsyncRequestHandlerImpl.this.onPeriodicSessionReminder(str);
        }
    }

    private class SubscriptionListener extends Subscription.Listener {
        private SubscriptionListener() {
        }

        public void onMilestoneCounterUpdated(String str) {
            AsyncRequestHandlerImpl.this.onMilestoneCounterUpdated(str);
        }

        public void onMilestoneStatusUpdated(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            AsyncRequestHandlerImpl.this.onMilestoneStatusUpdated(j10, str, str2, str3);
        }
    }

    public AsyncRequestHandlerImpl() {
        Notifications.addListener(Notifications.NotificationType.PRESENTATION_REQUEST, this.presentationRequestsNotificationListener);
    }

    public static long getStringToLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e10) {
            LogUtils.logExceptionWithMessage(false, "Generic SW dialog flags bitmap or time wrong format", e10);
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        try {
            Notifications.removeListener(Notifications.NotificationType.PRESENTATION_REQUEST, this.presentationRequestsNotificationListener);
        } finally {
            super.finalize();
        }
    }

    public long getFreeSpinsRequestId() {
        return this.freeSpinsRequestId;
    }

    public long getInstantBonusRequestId() {
        return this.instantBonusRequestId;
    }

    public long getMiniGamesRequestId() {
        return this.miniGamesRequestId;
    }

    /* access modifiers changed from: protected */
    public abstract void onAccountSummaryMessage(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onAccountValidation(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onAccountValidationReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10);

    /* access modifiers changed from: protected */
    public abstract void onAdminInfoMessage(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onAvcReminder(long j10, boolean z10, @NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onAvcReminder(long j10, boolean z10, @NonNull String str, @NonNull PYRAccountValidationEventType pYRAccountValidationEventType);

    /* access modifiers changed from: protected */
    public abstract void onAvcReminderSW(long j10, boolean z10, @NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onAvcResult(boolean z10, boolean z11, boolean z12);

    /* access modifiers changed from: protected */
    public abstract void onBannedByRegualtor(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onCasinoSessionReminderSettings();

    /* access modifiers changed from: protected */
    public abstract void onChangePassword();

    /* access modifiers changed from: protected */
    public abstract void onChangePasswordReminder(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onChestAnimation();

    /* access modifiers changed from: protected */
    public abstract void onCompleteAccountVerification(@NonNull String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onConfirmAccountDetails(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onConfirmLimits(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onContactSupport(@Nullable String str, boolean z10, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onCvlNotification(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onDepositLimit();

    /* access modifiers changed from: protected */
    public abstract void onEmailValidation(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onEulaValidation(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onForceAccountCreation(@NonNull String str, @NonNull String str2, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onForceClientLogout(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onFreeSpinsAcceptError(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onFreeSpinsAwarded(int i10, @NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onFreeSpinsExpiring(int i10, @NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onGeoLocationError(@NonNull PYRGeoLocationError pYRGeoLocationError, @NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onGeoLocationPending(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onHandleMigration(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onHandleURL(@NonNull String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onInstantBonuseAcceptError(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onInstantBonuseAwarded(int i10, @NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onInstantBonuseCleared(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onInstantBonuseExpiring(int i10, @NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onLastLogin(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onLifeTimeDepositLimit(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onLocationPermissionMissing(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing);

    /* access modifiers changed from: protected */
    public abstract void onLogout();

    /* access modifiers changed from: protected */
    public abstract void onLogoutAndShowMessage(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onLogoutMessage(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onLogoutValidationReminder(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3);

    /* access modifiers changed from: protected */
    public abstract void onMigrationWarning(@NonNull String str, @NonNull String str2, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onMigrationWithAccountCreation(@NonNull String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onMilestoneCounterUpdated(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onMilestoneStatusUpdated(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3);

    /* access modifiers changed from: protected */
    public abstract void onMiniGameTicketAcceptError(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onMiniGameTicketAwarded(@NonNull BigInteger bigInteger, long j10, long j11, boolean z10, String str, String str2, String str3);

    /* access modifiers changed from: protected */
    public abstract void onMiniGameTicketExpiring(@Nullable BigInteger bigInteger, @NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onMultiPurposeChestIssued();

    /* access modifiers changed from: protected */
    public abstract void onOpenAccountManagementScreen(@Nullable Fragment fragment, @NonNull Bundle bundle, Navigator.DialogPriority dialogPriority);

    /* access modifiers changed from: protected */
    public abstract void onOpenCashierCashout(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenCashierDeposit(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenCashierHistory(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenChestAnimationWithChestId(@Nullable String str, Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenIce(@Nullable String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenIdScanVerification(boolean z10);

    /* access modifiers changed from: protected */
    public abstract void onOpenLivePerson(@Nullable String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenMigrationConfirmationPage(@Nullable PYRLicense pYRLicense, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenMigrationDownloadPage(@Nullable String str, @Nullable String str2, @Nullable PYRLicense pYRLicense, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenMiniGame(@Nullable String str, @Nullable PYRMiniGameType pYRMiniGameType, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenNewStarsWebScreen(@NonNull String str, @NonNull String str2, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenOneTimePin(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenPlaid(@Nullable String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenSignUp(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenStarsPin(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenStarsRewardsChestsList(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public void onOpenTierUpDown(@NonNull Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public abstract void onOpenTwitch(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onOpenVip(@Nullable String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onPendingFounds();

    /* access modifiers changed from: protected */
    public abstract void onPeriodicSessionReminder(@NonNull String str);

    /* access modifiers changed from: protected */
    public abstract void onPeriodicSessionReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4);

    /* access modifiers changed from: protected */
    public abstract void onPlayerBlacklistedNotify(@NonNull Error error, @NonNull String str, @NonNull String str2, boolean z10);

    /* access modifiers changed from: protected */
    public abstract void onPlayerForceCashout();

    /* access modifiers changed from: protected */
    public abstract void onPreventLogin(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onPromoAfterRegistration(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onRGReminder(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onReactivateDormantAccountMessage(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onRealMoneyForm(@Nullable String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onReloginRequest();

    /* access modifiers changed from: protected */
    public abstract void onRequestLogin(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onSelfExclude(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onSelfExcludeCashout(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onServerMessage(@NonNull String str, @NonNull String str2);

    /* access modifiers changed from: protected */
    public abstract void onSessionStatus(long j10, PYRRequestTrigger pYRRequestTrigger, @NonNull SessionStatus sessionStatus);

    /* access modifiers changed from: protected */
    public abstract void onShowLugasDialog();

    /* access modifiers changed from: protected */
    public abstract void onShowMitId(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onShowOfflineEvents(@NonNull OfflineEvents offlineEvents);

    /* access modifiers changed from: protected */
    public abstract void onShowRAMViaGenericMode(@NonNull String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onShowReinstateDialog(@NonNull PYRAccountReinstateType pYRAccountReinstateType, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onShowSimpleMessage(@NonNull Notifications.MessageBoxNotificationData messageBoxNotificationData, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onShowUkaYoungUserDialog(@NonNull String str, @NonNull String str2, @Nullable VectorLimitInfo vectorLimitInfo, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onShowWebCashier(@Nullable String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onSmsValidation();

    /* access modifiers changed from: protected */
    public abstract void onStarsRewardsInfo();

    /* access modifiers changed from: protected */
    public abstract void onStarsRewardsOptIn();

    /* access modifiers changed from: protected */
    public abstract void onUnsolicitedNotification();

    /* access modifiers changed from: protected */
    public abstract void onValueProposition(@NonNull String str, @Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onVerifyEmail(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onVerifyWithdrawalMethod(@Nullable Fragment fragment);

    /* access modifiers changed from: protected */
    public abstract void onWeakPassword();

    /* access modifiers changed from: protected */
    public abstract void onWebMigration(@Nullable Fragment fragment);

    public void setFreeSpinsRequestId(long j10) {
        this.freeSpinsRequestId = j10;
    }

    public void setInstantBonusRequestId(long j10) {
        this.instantBonusRequestId = j10;
    }

    public void setMiniGamesRequestId(long j10) {
        this.miniGamesRequestId = j10;
    }
}
