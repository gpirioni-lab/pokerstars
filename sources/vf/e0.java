package vf;

import android.support.v4.media.session.PlaybackStateCompat;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.NGMaxTableSizeTypes;
import com.pokerstars.mppoker.NGTableHasAnteTypes;
import com.pokerstars.mppoker.NGTableHasCapTypes;
import com.pokerstars.mppoker.NGTableVariantTypes;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.NGTournVariantTypes;
import com.pokerstars.mppoker.PKRGameCategoryType;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.PKRPotStructure;
import com.pokerstars.mppoker.PKRPrizeUnit;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mppoker.PKRTileListType;
import com.pokerstars.mppoker.PKRTournGroupTypes;
import com.pokerstars.mppoker.PKRTournVariants;
import com.urbanairship.util.PlatformUtils;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.y;

public final class e0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e0 f40137a = new e0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Integer, String> f40138b = n0.l(y.a(0, "ante"), y.a(1, "cap"), y.a(2, "deep"), y.a(3, "deepante"), y.a(4, "hl"), y.a(5, "reentry"), y.a(6, "early_bird"), y.a(7, "tetris"));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<PKRTournVariants, String> f40139c = n0.l(y.a(PKRTournVariants.PKRTV_Regular, "regular"), y.a(PKRTournVariants.PKRTV_Rebuy, "rebuy"), y.a(PKRTournVariants.PKRTV_Knockout, "ko"), y.a(PKRTournVariants.PKRTV_Phase, "phase"), y.a(PKRTournVariants.PKRTV_Time, "time"), y.a(PKRTournVariants.PKRTV_Zoom, "zoom"), y.a(PKRTournVariants.PKRTV_Satellite, "sat"), y.a(PKRTournVariants.PKRTV_SitAndGo, "sng"), y.a(PKRTournVariants.PKRTV_SpinAndGo, "sag"), y.a(PKRTournVariants.PKRTV_SpinAndGoMax, "sagmax"), y.a(PKRTournVariants.PKRTV_TicketOrBuyin, "ticketorbuyin"), y.a(PKRTournVariants.PKRTV_OnDemand, "ondemand"), y.a(PKRTournVariants.PKRTV_SpinAndGoFlash, "sagflash"), y.a(PKRTournVariants.PKRTV_ProgressivePlus, "ppp"), y.a(PKRTournVariants.PKRTV_WinTheButton, "winthebutton"), y.a(PKRTournVariants.PKRTV_MysteryBounty, "mysterybounty"));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final j f40140d = new j();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final k f40141e = new k();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final c f40142f = new c();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Map<Long, String> f40143g = n0.l(y.a(64L, "sat"), y.a(2L, "rebuy"), y.a(Long.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH), "on-demand"), y.a(4L, "ko"), y.a(32L, "zoom"), y.a(16L, "time"), y.a(8L, "phase"));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final a f40144h = new a();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final b f40145i = new b();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final Set<PKRGameType> f40146j = t0.i(PKRGameType.PKRG_PLOmaha, PKRGameType.PKRG_EightGame, PKRGameType.PKRG_HORSE, PKRGameType.PKRG_HOSE, PKRGameType.PKRG_NLHoldem_PLOmaha, PKRGameType.PKRG_PLHoldem_PLOmaha, PKRGameType.PKRG_MixedHoldem, PKRGameType.PKRG_MixedOmahaHL, PKRGameType.PKRG_MixedOmaha, PKRGameType.PKRG_TripleStud, PKRGameType.PKRG_NLOmaha, PKRGameType.PKRG_LimitOmaha, PKRGameType.PKRG_NLOmahaHL, PKRGameType.PKRG_PLOmahaHL, PKRGameType.PKRG_LimitOmahaHL, PKRGameType.PKRG_PL5Omaha, PKRGameType.PKRG_NL5Omaha, PKRGameType.PKRG_NL5OmahaHL, PKRGameType.PKRG_PL5OmahaHL, PKRGameType.PKRG_Limit5OmahaHL, PKRGameType.PKRG_NLCourchevel, PKRGameType.PKRG_PLCourchevel, PKRGameType.PKRG_NLCourchevelHL, PKRGameType.PKRG_PLCourchevelHL, PKRGameType.PKRG_LimitCourchevelHL, PKRGameType.PKRG_7Stud, PKRGameType.PKRG_7StudHL, PKRGameType.PKRG_Razz, PKRGameType.PKRG_PLSplitOmaha, PKRGameType.PKRG_PLShowtimeOmaha, PKRGameType.PKRG_PLFusion, PKRGameType.PKRG_PL6Omaha, PKRGameType.PKRG_NLFusion, PKRGameType.PKRG_PLDeepWaterOmaha, PKRGameType.PKRG_PL5CardDraw, PKRGameType.PKRG_NL5CardDraw, PKRGameType.PKRG_Limit5CardDraw, PKRGameType.PKRG_Limit27TripleDraw, PKRGameType.PKRG_PL27TripleDraw, PKRGameType.PKRG_NL27TripleDraw, PKRGameType.PKRG_LimitBadugi, PKRGameType.PKRG_PLBadugi, PKRGameType.PKRG_PL27SingleDraw, PKRGameType.PKRG_NL27SingleDraw, PKRGameType.PKRG_Limit27SingleDraw, PKRGameType.PKRG_None);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final i f40147k = new i();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final h f40148l = new h();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final e f40149m = new e();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final d f40150n = new d();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final f f40151o = new f();
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final g f40152p = new g();

    public static final class a extends we.l<PKRGameType, String> {
        a() {
            c(PKRGameType.PKRG_NLHoldem, "nlholdem");
            c(PKRGameType.PKRG_PLOmaha, "plomaha");
            c(PKRGameType.PKRG_EightGame, "eightgame");
            c(PKRGameType.PKRG_HORSE, "horse");
            c(PKRGameType.PKRG_HOSE, "hose");
            c(PKRGameType.PKRG_NLHoldem_PLOmaha, "nlholdemplomaha");
            c(PKRGameType.PKRG_PLHoldem_PLOmaha, "plholdemplomaha");
            c(PKRGameType.PKRG_MixedHoldem, "mixedholdem");
            c(PKRGameType.PKRG_MixedOmahaHL, "mixedomahahl");
            c(PKRGameType.PKRG_MixedOmaha, "mixedomaha");
            c(PKRGameType.PKRG_TripleStud, "tripplestud");
            c(PKRGameType.PKRG_LimitHoldem, "limitholdem");
            c(PKRGameType.PKRG_PLHoldem, "plholdem");
            c(PKRGameType.PKRG_NLOmaha, "nlomaha");
            c(PKRGameType.PKRG_LimitOmaha, "limitomaha");
            c(PKRGameType.PKRG_NLOmahaHL, "nlomahahl");
            c(PKRGameType.PKRG_PLOmahaHL, "plomahahl");
            c(PKRGameType.PKRG_LimitOmahaHL, "limitomahahl");
            c(PKRGameType.PKRG_PL5Omaha, "pl5omaha");
            c(PKRGameType.PKRG_NL5Omaha, "nl5omaha");
            c(PKRGameType.PKRG_NL5OmahaHL, "nl5omahahl");
            c(PKRGameType.PKRG_PL5OmahaHL, "pl5omahahl");
            c(PKRGameType.PKRG_Limit5OmahaHL, "limit5omahahl");
            c(PKRGameType.PKRG_NLCourchevel, "nlcourchevel");
            c(PKRGameType.PKRG_PLCourchevel, "plcourchevel");
            c(PKRGameType.PKRG_NLCourchevelHL, "nlcourchevelhl");
            c(PKRGameType.PKRG_PLCourchevelHL, "plcourchevelhl");
            c(PKRGameType.PKRG_LimitCourchevelHL, "limitcourchevelhl");
            c(PKRGameType.PKRG_7Stud, "limit7stud");
            c(PKRGameType.PKRG_7StudHL, "limit7studhl");
            c(PKRGameType.PKRG_Razz, "razz");
            c(PKRGameType.PKRG_6PlusHoldemNL, "6plusholdemnl");
            c(PKRGameType.PKRG_TempestHoldemNL, "tempestnlhe");
            c(PKRGameType.PKRG_DeepWaterHoldemNL, "deepwaternlhe");
            c(PKRGameType.PKRG_NLSplitHoldem, "nlsplitholdem");
            c(PKRGameType.PKRG_PLSplitOmaha, "plsplitomaha");
            c(PKRGameType.PKRG_NLShowtimeHoldem, "nlshowtimeholdem");
            c(PKRGameType.PKRG_PLShowtimeOmaha, "plshowtimeomaha");
            c(PKRGameType.PKRG_PLFusion, "plfusion");
            c(PKRGameType.PKRG_NLSwapHoldem, "swapnlhe");
            c(PKRGameType.PKRG_PL6Omaha, "pl6omaha");
            c(PKRGameType.PKRG_NLFusion, "nlfusion");
            c(PKRGameType.PKRG_PLDeepWaterOmaha, "pldeepwateromaha");
            c(PKRGameType.PKRG_PL5CardDraw, "pl5carddraw");
            c(PKRGameType.PKRG_NL5CardDraw, "nl5carddraw");
            c(PKRGameType.PKRG_Limit5CardDraw, "limit5carddraw");
            c(PKRGameType.PKRG_Limit27TripleDraw, "limit27tripledraw");
            c(PKRGameType.PKRG_PL27TripleDraw, "pl27tripledraw");
            c(PKRGameType.PKRG_NL27TripleDraw, "nl27tripledraw");
            c(PKRGameType.PKRG_LimitBadugi, "limitbadugi");
            c(PKRGameType.PKRG_PLBadugi, "plbadugi");
            c(PKRGameType.PKRG_PL27SingleDraw, "pl27singledraw");
            c(PKRGameType.PKRG_NL27SingleDraw, "nl27singledraw");
            c(PKRGameType.PKRG_Limit27SingleDraw, "limit27singledraw");
            c(PKRGameType.PKRG_None, "");
        }
    }

    public static final class b extends we.l<PKRGameType, String> {
        b() {
            c(PKRGameType.PKRG_NLHoldem, "NLHE");
            c(PKRGameType.PKRG_PLOmaha, "PLO");
            c(PKRGameType.PKRG_EightGame, "8-GAME");
            c(PKRGameType.PKRG_HORSE, "HORSE");
            c(PKRGameType.PKRG_HOSE, "HOSE");
            c(PKRGameType.PKRG_NLHoldem_PLOmaha, "NLH/PLO");
            c(PKRGameType.PKRG_PLHoldem_PLOmaha, "PLH/PLO");
            c(PKRGameType.PKRG_MixedHoldem, "MIX");
            c(PKRGameType.PKRG_MixedOmahaHL, "MIX");
            c(PKRGameType.PKRG_MixedOmaha, "MIX");
            c(PKRGameType.PKRG_TripleStud, "STUD");
            c(PKRGameType.PKRG_LimitHoldem, "FLHE");
            c(PKRGameType.PKRG_PLHoldem, "PLHE");
            c(PKRGameType.PKRG_NLOmaha, "NLO");
            c(PKRGameType.PKRG_LimitOmaha, "FLO");
            c(PKRGameType.PKRG_NLOmahaHL, "NLO8");
            c(PKRGameType.PKRG_PLOmahaHL, "PLO8");
            c(PKRGameType.PKRG_LimitOmahaHL, "FLO8");
            c(PKRGameType.PKRG_PL5Omaha, "PLO");
            c(PKRGameType.PKRG_NL5Omaha, "NLO");
            c(PKRGameType.PKRG_NL5OmahaHL, "NLO8");
            c(PKRGameType.PKRG_PL5OmahaHL, "PLO8");
            c(PKRGameType.PKRG_Limit5OmahaHL, "FLO8");
            c(PKRGameType.PKRG_NLCourchevel, "COUR");
            c(PKRGameType.PKRG_PLCourchevel, "COUR");
            c(PKRGameType.PKRG_NLCourchevelHL, "COUR");
            c(PKRGameType.PKRG_PLCourchevelHL, "COUR");
            c(PKRGameType.PKRG_LimitCourchevelHL, "COUR");
            c(PKRGameType.PKRG_7Stud, "STUD");
            c(PKRGameType.PKRG_7StudHL, "STUD8");
            c(PKRGameType.PKRG_Razz, "RAZZ");
            c(PKRGameType.PKRG_6PlusHoldemNL, "6+");
            c(PKRGameType.PKRG_TempestHoldemNL, "NLHE");
            c(PKRGameType.PKRG_DeepWaterHoldemNL, "NLHE");
            c(PKRGameType.PKRG_NLSplitHoldem, "NLHE");
            c(PKRGameType.PKRG_PLSplitOmaha, "PLO");
            c(PKRGameType.PKRG_NLShowtimeHoldem, "NLHE");
            c(PKRGameType.PKRG_PLShowtimeOmaha, "PLO");
            c(PKRGameType.PKRG_PLFusion, "FUSION");
            c(PKRGameType.PKRG_NLSwapHoldem, "NLHE");
            c(PKRGameType.PKRG_PL6Omaha, "PLO");
            c(PKRGameType.PKRG_NLFusion, "FUSION");
            c(PKRGameType.PKRG_PLDeepWaterOmaha, "PLO");
            c(PKRGameType.PKRG_PL5CardDraw, "DRAW");
            c(PKRGameType.PKRG_NL5CardDraw, "DRAW");
            c(PKRGameType.PKRG_Limit5CardDraw, "DRAW");
            c(PKRGameType.PKRG_Limit27TripleDraw, "2-7");
            c(PKRGameType.PKRG_PL27TripleDraw, "2-7");
            c(PKRGameType.PKRG_NL27TripleDraw, "2-7");
            c(PKRGameType.PKRG_LimitBadugi, "BADUGI");
            c(PKRGameType.PKRG_PLBadugi, "BADUGI");
            c(PKRGameType.PKRG_PL27SingleDraw, "2-7");
            c(PKRGameType.PKRG_NL27SingleDraw, "2-7");
            c(PKRGameType.PKRG_Limit27SingleDraw, "2-7");
            c(PKRGameType.PKRG_None, "");
        }
    }

    public static final class c extends we.l<PKRTileListType, String> {
        c() {
            c(PKRTileListType.PKRL_HomeGames_All, "homegames_all");
            c(PKRTileListType.PKRL_HomeGames_Cash, "homegames_cash");
            c(PKRTileListType.PKRL_HomeGames_Mtt, "homegames_mtt");
            c(PKRTileListType.PKRL_AllGamesForTickets, "allgamesfortickets");
            c(PKRTileListType.PKRL_RecentlyPlayed_All, "recentlyplayed_all");
            c(PKRTileListType.PKRL_RecentlyPlayed_Cash, "recentlyplayed_cash");
            c(PKRTileListType.PKRL_RecentlyPlayed_Sng, "recentlyplayed_sng");
            c(PKRTileListType.PKRL_RecentlyPlayed_Tourn, "recentlyplayed_tourn");
            c(PKRTileListType.PKRL_CurrentlyPlaying_All, "currentlyplaying_all");
            c(PKRTileListType.PKRL_CurrentlyPlaying_Cash, "currentlyplaying_cash");
            c(PKRTileListType.PKRL_CurrentlyPlaying_SnG, "currentlyplaying_sng");
            c(PKRTileListType.PKRL_CurrentlyPlaying_Mtt, "currentlyplaying_mtt");
            c(PKRTileListType.PKRL_PPPEntries, "pppentries");
            c(PKRTileListType.PKRL_CashNLHE, "cashnlhe");
            c(PKRTileListType.PKRL_CashPLO, "cashplo");
            c(PKRTileListType.PKRL_CashCap, "cashcap");
            c(PKRTileListType.PKRL_CashAnte, "cashante");
            c(PKRTileListType.PKRL_CashZoomAll, "cashzoomall");
            c(PKRTileListType.PKRL_CashZoomHeadsUp, "cashzoomheadsup");
            c(PKRTileListType.PKRL_CashZoomRegular, "cashzoomregular");
            c(PKRTileListType.PKRL_CashZoomNLHE, "cashzoomnlhe");
            c(PKRTileListType.PKRL_CashZoomPLO, "cashzoomplo");
            c(PKRTileListType.PKRL_CashNewPlayers, "cashnewplayers");
            c(PKRTileListType.PKRL_CashAll, "cashall");
            c(PKRTileListType.PKRL_CashOther, "cashother");
            c(PKRTileListType.PKRL_CashMostPopular, "cashmostpopular");
            c(PKRTileListType.PKRL_Cash6PlusNLHE, "cash6plusnlhe");
            c(PKRTileListType.PKRL_CashStealth, "cashstealth");
            c(PKRTileListType.PKRL_SngNLHE, "sngnlhe");
            c(PKRTileListType.PKRL_SngSingleTableNLHE, "sngsingletablenlhe");
            c(PKRTileListType.PKRL_SngMultiTableNLHE, "sngmultitablenlhe");
            c(PKRTileListType.PKRL_SngHeadsUpNLHE, "sngheadsupnlhe");
            c(PKRTileListType.PKRL_SngPLO, "sngplo");
            c(PKRTileListType.PKRL_SagNLHE, "sagnlhe");
            c(PKRTileListType.PKRL_SagOmaha, "sagomaha");
            c(PKRTileListType.PKRL_SagMax, "sagmax");
            c(PKRTileListType.PKRL_SngKO, "sngko");
            c(PKRTileListType.PKRL_SngFifty50, "sngfifty50");
            c(PKRTileListType.PKRL_SngSatellites, "sngsatellites");
            c(PKRTileListType.PKRL_SngNewPlayers, "sngnewplayers");
            c(PKRTileListType.PKRL_SngAll, "sngall");
            c(PKRTileListType.PKRL_SngOther, "sngother");
            c(PKRTileListType.PKRL_SngHeadsUp, "sngheadsup");
            c(PKRTileListType.PKRL_Sng6PlusNLHE, "sng6plusnlhe");
            c(PKRTileListType.PKRL_SagFlashNLHE, "sagflashnlhe");
            c(PKRTileListType.PKRL_MttUpcoming, "mttupcoming");
            c(PKRTileListType.PKRL_MttNLHE, "mttnlhe");
            c(PKRTileListType.PKRL_MttPLO, "mttplo");
            c(PKRTileListType.PKRL_MttKO, "mttko");
            c(PKRTileListType.PKRL_MttRebuy, "mttrebuy");
            c(PKRTileListType.PKRL_MttPhased, "mttphased");
            c(PKRTileListType.PKRL_MttTime, "mtttime");
            c(PKRTileListType.PKRL_MttZoom, "mttzoom");
            c(PKRTileListType.PKRL_MttSatellites, "mttsatellites");
            c(PKRTileListType.PKRL_MttHeadsUp, "mttheadsup");
            c(PKRTileListType.PKRL_MttShootout, "mttshootout");
            c(PKRTileListType.PKRL_MttSplash, "mttsplash");
            c(PKRTileListType.PKRL_MttBubbleRush, "mttbubblerush");
            c(PKRTileListType.PKRL_MttWinTheButton, "mttwinthebutton");
            c(PKRTileListType.PKRL_MttMultistack, "mttmultistack");
            c(PKRTileListType.PKRL_MttFeatured, "mttfeatured");
            c(PKRTileListType.PKRL_MttNewPlayers, "mttnewplayers");
            c(PKRTileListType.PKRL_MttSaturday, "mttsaturday");
            c(PKRTileListType.PKRL_MttSunday, "mttsunday");
            c(PKRTileListType.PKRL_MttHots, "mtthots");
            c(PKRTileListType.PKRL_MttBigs, "mttbigs");
            c(PKRTileListType.PKRL_MttBounty, "mttbounty");
            c(PKRTileListType.PKRL_MttOmania, "mttomania");
            c(PKRTileListType.PKRL_MttLiveSatellite, "mttlivesatellite");
            c(PKRTileListType.PKRL_MttSundayMillion, "mttsundaymillion");
            c(PKRTileListType.PKRL_MttSundayStorm, "mttsundaystorm");
            c(PKRTileListType.PKRL_MttWomens, "mttwomens");
            c(PKRTileListType.PKRL_MttHighRollerClub, "mtthighrollerclub");
            c(PKRTileListType.PKRL_Mtt6PlusNLHE, "mtt6plusnlhe");
            c(PKRTileListType.PKRL_MttSCOOP, "mttscoop");
            c(PKRTileListType.PKRL_MttBattleRoyale, "mttbattleroyale");
            c(PKRTileListType.PKRL_MttSuperTuesday, "mttsupertuesday");
            c(PKRTileListType.PKRL_MttWednesdayWTB, "mttwednesdaywtb");
            c(PKRTileListType.PKRL_MttThursdayThrill, "mttthursdaythrill");
            c(PKRTileListType.PKRL_MttFastFriday, "mttfastfriday");
            c(PKRTileListType.PKRL_MttSaturdaySpeedway, "mttsaturdayspeedway");
            c(PKRTileListType.PKRL_MttWinterSeries, "mttwinterseries");
            c(PKRTileListType.PKRL_MttSummerSeries, "mttsummerseries");
            c(PKRTileListType.PKRL_MttPACOOP, "mttpacoop");
            c(PKRTileListType.PKRL_MttPASCOOP, "mttpascoop");
            c(PKRTileListType.PKRL_MixedGamesUnder1, "mixedgamesunder1");
            c(PKRTileListType.PKRL_MixedGamesUnder5, "mixedgamesunder5");
            c(PKRTileListType.PKRL_MixedQuick, "mixedquick");
            c(PKRTileListType.PKRL_MttPowerPathSteps, "mttpowerpathsteps");
            c(PKRTileListType.PKRL_MttPowerPathRedeem, "mttpowerpathredeem");
            c(PKRTileListType.PKRL_MttPromo1, "mttpromo1");
            c(PKRTileListType.PKRL_MttPromo2, "mttpromo2");
            c(PKRTileListType.PKRL_MttPromo3, "mttpromo3");
            c(PKRTileListType.PKRL_MttPromo4, "mttpromo4");
            c(PKRTileListType.PKRL_MttPromo5, "mttpromo5");
            c(PKRTileListType.PKRL_MttPromo6, "mttpromo6");
            c(PKRTileListType.PKRL_MttPromo7, "mttpromo7");
            c(PKRTileListType.PKRL_MttPromo8, "mttpromo8");
            c(PKRTileListType.PKRL_MttPromo9, "mttpromo9");
            c(PKRTileListType.PKRL_MttPromo10, "mttpromo10");
            c(PKRTileListType.PKRL_MttWednesdayStorm, "mttwednesdaystorm");
            c(PKRTileListType.PKRL_MttFridayNightFight, "mttfridaynightfight");
            c(PKRTileListType.PKRL_MttDeepStackSaturday, "mttdeepstacksaturday");
            c(PKRTileListType.PKRL_Shortcuts_Home, "shortcuts_home");
            c(PKRTileListType.PKRL_Shortcuts_Cash, "shortcuts_cash");
            c(PKRTileListType.PKRL_Shortcuts_SNG, "shortcuts_sng");
            c(PKRTileListType.PKRL_Shortcuts_MTT, "shortcuts_mtt");
            c(PKRTileListType.PKRL_TournamentSatellites, "tournamentSatellites");
        }
    }

    public static final class d extends we.l<PKRGameCategoryType, String> {
        d() {
            c(PKRGameCategoryType.PKRGC_Cash, "PKRGC_Cash");
            c(PKRGameCategoryType.PKRGC_MTT, "PKRGC_MTT");
            c(PKRGameCategoryType.PKRGC_SNG, "PKRGC_SNG");
            c(PKRGameCategoryType.PKRGC_SAG, "PKRGC_SAG");
            c(PKRGameCategoryType.PKRGC_Zoom, "PKRGC_Zoom");
            c(PKRGameCategoryType.PKRGC_SFN, "PKRGC_SFN");
            c(PKRGameCategoryType.PKRGC_Table, "PKRGC_Table");
            c(PKRGameCategoryType.PKRGC_PPP, "PKRGC_PPP");
        }
    }

    public static final class e extends we.l<NGTableHasAnteTypes, String> {
        e() {
            c(NGTableHasAnteTypes.NGTableHasAnte_None, "NGTableHasAnte_None");
            c(NGTableHasAnteTypes.NGTableHasAnte_Yes, "NGTableHasAnte_Yes");
            c(NGTableHasAnteTypes.NGTableHasAnte_No, "NGTableHasAnte_No");
        }
    }

    public static final class f extends we.l<NGTableHasCapTypes, String> {
        f() {
            c(NGTableHasCapTypes.NGTableHasCap_None, "NGTableHasCap_None");
            c(NGTableHasCapTypes.NGTableHasCap_Yes, "NGTableHasCap_Yes");
            c(NGTableHasCapTypes.NGTableHasCap_No, "NGTableHasCap_No");
        }
    }

    public static final class g extends we.l<NGMaxTableSizeTypes, String> {
        g() {
            c(NGMaxTableSizeTypes.NGMaxTableSize_TwoMax, "2max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_ThreeMax, "3max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_FourMax, "4max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_FiveMax, "5max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_SixMax, "6max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_SevenMax, "7max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_EightMax, "8max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_NineMax, "9max");
            c(NGMaxTableSizeTypes.NGMaxTableSize_TenMax, "10max");
        }
    }

    public static final class h extends we.l<NGTableVariantTypes, String> {
        h() {
            c(NGTableVariantTypes.NGTableVariant_None, "NGTableVariant_None");
            c(NGTableVariantTypes.NGTableVariant_Regular, "NGTableVariant_Regular");
            c(NGTableVariantTypes.NGTableVariant_Stealth, "NGTableVariant_Stealth");
        }
    }

    public static final class i extends we.l<NGTournSpeedTypes, String> {
        i() {
            c(NGTournSpeedTypes.NGTournSpeed_Regular, "regular");
            c(NGTournSpeedTypes.NGTournSpeed_Turbo, "turbo");
            c(NGTournSpeedTypes.NGTournSpeed_Hyper, "hyper");
            c(NGTournSpeedTypes.NGTournSpeed_Slow, "slow");
        }
    }

    public static final class j extends we.l<NGTournVariantTypes, String> {
        j() {
            c(NGTournVariantTypes.NGTournVariant_Regular, "regular");
            c(NGTournVariantTypes.NGTournVariant_Rebuy, "rebuy");
            c(NGTournVariantTypes.NGTournVariant_Knockout, "knockout");
            c(NGTournVariantTypes.NGTournVariant_Shootout, "shootout");
            c(NGTournVariantTypes.NGTournVariant_Phase, "phase");
            c(NGTournVariantTypes.NGTournVariant_Time, "time");
            c(NGTournVariantTypes.NGTournVariant_Zoom, "zoom");
            c(NGTournVariantTypes.NGTournVariant_Satellite, "satellite");
            c(NGTournVariantTypes.NGTournVariant_WinTheButton, "winthebutton");
            c(NGTournVariantTypes.NGTournVariant_ReEntry, "reentry");
            c(NGTournVariantTypes.NGTournVariant_NStack, "nstack");
            c(NGTournVariantTypes.NGTournVariant_SAGMax, "sagmax");
            c(NGTournVariantTypes.NGTournVariant_LiveSatellite, "livesatellite");
            c(NGTournVariantTypes.NGTournVariant_Fifty50, "fifty50");
            c(NGTournVariantTypes.NGTournVariant_SAGFlash, "sagflash");
            c(NGTournVariantTypes.NGTournVariant_HighRoller, "highroller");
        }
    }

    public static final class k extends we.l<PKRTableBuyInType, String> {
        k() {
            c(PKRTableBuyInType.PKRTBT_TableType, "tabletype");
            c(PKRTableBuyInType.PKRTBT_SeatFinder, "seatfinder");
            c(PKRTableBuyInType.PKRTBT_Zoom, "zoom");
            c(PKRTableBuyInType.PKRTBT_SNG_Regen, "sngregen");
            c(PKRTableBuyInType.PKRTBT_SAG, "sag");
            c(PKRTableBuyInType.PKRTBT_CashTable, "cashtable");
            c(PKRTableBuyInType.PKRTBT_ZoomTable, "zoomtable");
            c(PKRTableBuyInType.PKRTBT_PPPEntry, "pppentry");
            c(PKRTableBuyInType.PKRTBT_HomeGameTable, "homegametable");
            c(PKRTableBuyInType.PKRTBT_HomeGameTourn, "homegametourn");
            c(PKRTableBuyInType.PKRTBT_Unknown, "");
        }
    }

    public /* synthetic */ class l {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40153a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f40154b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f40155c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f40156d;

        /* renamed from: e  reason: collision with root package name */
        public static final /* synthetic */ int[] f40157e;

        /* renamed from: f  reason: collision with root package name */
        public static final /* synthetic */ int[] f40158f;

        /* JADX WARNING: Can't wrap try/catch for region: R(136:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|(2:97|98)|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|(2:123|124)|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|(2:145|146)|147|149|150|151|152|153|154|155|156|157|158|159|160|(2:161|162)|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(138:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|(2:97|98)|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|(2:123|124)|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|(2:145|146)|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(139:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|(2:123|124)|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|(2:145|146)|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(140:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|(2:145|146)|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(142:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(143:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(144:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|(2:109|110)|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(145:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(146:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(147:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(148:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(149:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|(2:45|46)|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(150:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Can't wrap try/catch for region: R(151:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|101|102|103|104|105|106|107|108|109|110|111|113|114|115|116|117|118|119|120|121|122|123|124|125|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|165) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:103:0x0192 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:105:0x019a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:107:0x01a2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:109:0x01aa */
        /* JADX WARNING: Missing exception handler attribute for start block: B:115:0x01c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:117:0x01cb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:119:0x01d3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:121:0x01db */
        /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x01e3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:129:0x01fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:131:0x0204 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:133:0x020c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:135:0x0214 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:137:0x021c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:139:0x0224 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:141:0x022c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:143:0x0234 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:145:0x023c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:151:0x0255 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:153:0x025d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:155:0x0265 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:157:0x026d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:159:0x0275 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:161:0x027d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0057 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0067 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x007f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00af */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00b9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x00d7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x00e1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x00eb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x00f5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x00ff */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x0109 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x0113 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:79:0x011d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x0127 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x0131 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:85:0x013b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:87:0x0145 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:89:0x014f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x0159 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:93:0x0163 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x016d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x0177 */
        static {
            /*
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.pokerstars.mppoker.PKRGameItemType r4 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.pokerstars.mppoker.PKRGameItemType r5 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.pokerstars.mppoker.PKRGameItemType r6 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.pokerstars.mppoker.PKRGameItemType r7 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                r7 = 7
                com.pokerstars.mppoker.PKRGameItemType r8 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Unknown     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f40153a = r0
                com.pokerstars.mppoker.PKRHandType[] r0 = com.pokerstars.mppoker.PKRHandType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_Badugi     // Catch:{ NoSuchFieldError -> 0x0057 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0057 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0057 }
            L_0x0057:
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_Holdem     // Catch:{ NoSuchFieldError -> 0x005f }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x005f }
                r0[r8] = r2     // Catch:{ NoSuchFieldError -> 0x005f }
            L_0x005f:
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_5Omaha     // Catch:{ NoSuchFieldError -> 0x0067 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
                r0[r8] = r3     // Catch:{ NoSuchFieldError -> 0x0067 }
            L_0x0067:
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_Omaha     // Catch:{ NoSuchFieldError -> 0x006f }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r0[r8] = r4     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_Draw     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r8] = r5     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_SingleDraw27     // Catch:{ NoSuchFieldError -> 0x007f }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r0[r8] = r6     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                com.pokerstars.mppoker.PKRHandType r8 = com.pokerstars.mppoker.PKRHandType.PKRH_Stud     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                r8 = 8
                com.pokerstars.mppoker.PKRHandType r9 = com.pokerstars.mppoker.PKRHandType.PKRH_Razz     // Catch:{ NoSuchFieldError -> 0x0091 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0091 }
                r0[r9] = r8     // Catch:{ NoSuchFieldError -> 0x0091 }
            L_0x0091:
                r9 = 9
                com.pokerstars.mppoker.PKRHandType r10 = com.pokerstars.mppoker.PKRHandType.PKRH_3Draw27     // Catch:{ NoSuchFieldError -> 0x009b }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r0[r10] = r9     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                r10 = 10
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_3DrawA5     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r0[r11] = r10     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_Courchevel     // Catch:{ NoSuchFieldError -> 0x00af }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00af }
                r12 = 11
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00af }
            L_0x00af:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_PL6Omaha     // Catch:{ NoSuchFieldError -> 0x00b9 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b9 }
                r12 = 12
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00b9 }
            L_0x00b9:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_SplitHoldem     // Catch:{ NoSuchFieldError -> 0x00c3 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c3 }
                r12 = 13
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00c3 }
            L_0x00c3:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_SplitOmaha     // Catch:{ NoSuchFieldError -> 0x00cd }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cd }
                r12 = 14
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00cd }
            L_0x00cd:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_ShowtimeHoldem     // Catch:{ NoSuchFieldError -> 0x00d7 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d7 }
                r12 = 15
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00d7 }
            L_0x00d7:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_ShowtimeOmaha     // Catch:{ NoSuchFieldError -> 0x00e1 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e1 }
                r12 = 16
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00e1 }
            L_0x00e1:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_Fusion     // Catch:{ NoSuchFieldError -> 0x00eb }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00eb }
                r12 = 17
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00eb }
            L_0x00eb:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_SixPlusHoldem     // Catch:{ NoSuchFieldError -> 0x00f5 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f5 }
                r12 = 18
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00f5 }
            L_0x00f5:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_DeepWaterHoldem     // Catch:{ NoSuchFieldError -> 0x00ff }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ff }
                r12 = 19
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x00ff }
            L_0x00ff:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_DeepWaterOmaha     // Catch:{ NoSuchFieldError -> 0x0109 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0109 }
                r12 = 20
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0109 }
            L_0x0109:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_SwapHoldem     // Catch:{ NoSuchFieldError -> 0x0113 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0113 }
                r12 = 21
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0113 }
            L_0x0113:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_TempestHoldem     // Catch:{ NoSuchFieldError -> 0x011d }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x011d }
                r12 = 22
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x011d }
            L_0x011d:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_Hose     // Catch:{ NoSuchFieldError -> 0x0127 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0127 }
                r12 = 23
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0127 }
            L_0x0127:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_Horse     // Catch:{ NoSuchFieldError -> 0x0131 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0131 }
                r12 = 24
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0131 }
            L_0x0131:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_EightGame     // Catch:{ NoSuchFieldError -> 0x013b }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x013b }
                r12 = 25
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x013b }
            L_0x013b:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_HoldemMixed     // Catch:{ NoSuchFieldError -> 0x0145 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0145 }
                r12 = 26
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0145 }
            L_0x0145:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_OmahaHiLoMixed     // Catch:{ NoSuchFieldError -> 0x014f }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x014f }
                r12 = 27
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x014f }
            L_0x014f:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_HoldemOmahaPl     // Catch:{ NoSuchFieldError -> 0x0159 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0159 }
                r12 = 28
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0159 }
            L_0x0159:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_TripleStud     // Catch:{ NoSuchFieldError -> 0x0163 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0163 }
                r12 = 29
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0163 }
            L_0x0163:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_HoldemNlOmaha     // Catch:{ NoSuchFieldError -> 0x016d }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x016d }
                r12 = 30
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x016d }
            L_0x016d:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_OmahaMixed     // Catch:{ NoSuchFieldError -> 0x0177 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0177 }
                r12 = 31
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0177 }
            L_0x0177:
                com.pokerstars.mppoker.PKRHandType r11 = com.pokerstars.mppoker.PKRHandType.PKRH_Unknown     // Catch:{ NoSuchFieldError -> 0x0181 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0181 }
                r12 = 32
                r0[r11] = r12     // Catch:{ NoSuchFieldError -> 0x0181 }
            L_0x0181:
                f40154b = r0
                com.pokerstars.mppoker.NGTournSpeedTypes[] r0 = com.pokerstars.mppoker.NGTournSpeedTypes.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.NGTournSpeedTypes r11 = com.pokerstars.mppoker.NGTournSpeedTypes.NGTournSpeed_Regular     // Catch:{ NoSuchFieldError -> 0x0192 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0192 }
                r0[r11] = r1     // Catch:{ NoSuchFieldError -> 0x0192 }
            L_0x0192:
                com.pokerstars.mppoker.NGTournSpeedTypes r11 = com.pokerstars.mppoker.NGTournSpeedTypes.NGTournSpeed_Turbo     // Catch:{ NoSuchFieldError -> 0x019a }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x019a }
                r0[r11] = r2     // Catch:{ NoSuchFieldError -> 0x019a }
            L_0x019a:
                com.pokerstars.mppoker.NGTournSpeedTypes r11 = com.pokerstars.mppoker.NGTournSpeedTypes.NGTournSpeed_Hyper     // Catch:{ NoSuchFieldError -> 0x01a2 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a2 }
                r0[r11] = r3     // Catch:{ NoSuchFieldError -> 0x01a2 }
            L_0x01a2:
                com.pokerstars.mppoker.NGTournSpeedTypes r11 = com.pokerstars.mppoker.NGTournSpeedTypes.NGTournSpeed_Slow     // Catch:{ NoSuchFieldError -> 0x01aa }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01aa }
                r0[r11] = r4     // Catch:{ NoSuchFieldError -> 0x01aa }
            L_0x01aa:
                com.pokerstars.mppoker.NGTournSpeedTypes r11 = com.pokerstars.mppoker.NGTournSpeedTypes.NGTournSpeed_Last     // Catch:{ NoSuchFieldError -> 0x01b2 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b2 }
                r0[r11] = r5     // Catch:{ NoSuchFieldError -> 0x01b2 }
            L_0x01b2:
                f40155c = r0
                com.pokerstars.mppoker.PKRPotStructure[] r0 = com.pokerstars.mppoker.PKRPotStructure.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRPotStructure r11 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_Limit     // Catch:{ NoSuchFieldError -> 0x01c3 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c3 }
                r0[r11] = r1     // Catch:{ NoSuchFieldError -> 0x01c3 }
            L_0x01c3:
                com.pokerstars.mppoker.PKRPotStructure r11 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_PotLimit     // Catch:{ NoSuchFieldError -> 0x01cb }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01cb }
                r0[r11] = r2     // Catch:{ NoSuchFieldError -> 0x01cb }
            L_0x01cb:
                com.pokerstars.mppoker.PKRPotStructure r11 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_NoLimit     // Catch:{ NoSuchFieldError -> 0x01d3 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d3 }
                r0[r11] = r3     // Catch:{ NoSuchFieldError -> 0x01d3 }
            L_0x01d3:
                com.pokerstars.mppoker.PKRPotStructure r11 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_PotNoLimit     // Catch:{ NoSuchFieldError -> 0x01db }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01db }
                r0[r11] = r4     // Catch:{ NoSuchFieldError -> 0x01db }
            L_0x01db:
                com.pokerstars.mppoker.PKRPotStructure r11 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_MultiGameMixed     // Catch:{ NoSuchFieldError -> 0x01e3 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e3 }
                r0[r11] = r5     // Catch:{ NoSuchFieldError -> 0x01e3 }
            L_0x01e3:
                com.pokerstars.mppoker.PKRPotStructure r11 = com.pokerstars.mppoker.PKRPotStructure.PKRPS_Unknown     // Catch:{ NoSuchFieldError -> 0x01eb }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01eb }
                r0[r11] = r6     // Catch:{ NoSuchFieldError -> 0x01eb }
            L_0x01eb:
                f40156d = r0
                com.pokerstars.mppoker.PKRPrizeUnit[] r0 = com.pokerstars.mppoker.PKRPrizeUnit.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PM     // Catch:{ NoSuchFieldError -> 0x01fc }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x01fc }
                r0[r11] = r1     // Catch:{ NoSuchFieldError -> 0x01fc }
            L_0x01fc:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_RM     // Catch:{ NoSuchFieldError -> 0x0204 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0204 }
                r0[r11] = r2     // Catch:{ NoSuchFieldError -> 0x0204 }
            L_0x0204:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Fpp     // Catch:{ NoSuchFieldError -> 0x020c }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x020c }
                r0[r11] = r3     // Catch:{ NoSuchFieldError -> 0x020c }
            L_0x020c:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Seat     // Catch:{ NoSuchFieldError -> 0x0214 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0214 }
                r0[r11] = r4     // Catch:{ NoSuchFieldError -> 0x0214 }
            L_0x0214:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Ticket     // Catch:{ NoSuchFieldError -> 0x021c }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x021c }
                r0[r11] = r5     // Catch:{ NoSuchFieldError -> 0x021c }
            L_0x021c:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Package     // Catch:{ NoSuchFieldError -> 0x0224 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0224 }
                r0[r11] = r6     // Catch:{ NoSuchFieldError -> 0x0224 }
            L_0x0224:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_SeatPlus     // Catch:{ NoSuchFieldError -> 0x022c }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x022c }
                r0[r11] = r7     // Catch:{ NoSuchFieldError -> 0x022c }
            L_0x022c:
                com.pokerstars.mppoker.PKRPrizeUnit r11 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_TicketPlus     // Catch:{ NoSuchFieldError -> 0x0234 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0234 }
                r0[r11] = r8     // Catch:{ NoSuchFieldError -> 0x0234 }
            L_0x0234:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PackagePlus     // Catch:{ NoSuchFieldError -> 0x023c }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x023c }
                r0[r8] = r9     // Catch:{ NoSuchFieldError -> 0x023c }
            L_0x023c:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Unknown     // Catch:{ NoSuchFieldError -> 0x0244 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0244 }
                r0[r8] = r10     // Catch:{ NoSuchFieldError -> 0x0244 }
            L_0x0244:
                f40157e = r0
                com.pokerstars.mppoker.PKRTournStatus[] r0 = com.pokerstars.mppoker.PKRTournStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRTournStatus r8 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published     // Catch:{ NoSuchFieldError -> 0x0255 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0255 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0255 }
            L_0x0255:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_SeatsAvail     // Catch:{ NoSuchFieldError -> 0x025d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x025d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x025d }
            L_0x025d:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Started     // Catch:{ NoSuchFieldError -> 0x0265 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0265 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0265 }
            L_0x0265:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Closed     // Catch:{ NoSuchFieldError -> 0x026d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x026d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x026d }
            L_0x026d:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Cancelled     // Catch:{ NoSuchFieldError -> 0x0275 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0275 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0275 }
            L_0x0275:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_RegistrationPaused     // Catch:{ NoSuchFieldError -> 0x027d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x027d }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x027d }
            L_0x027d:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Unknown     // Catch:{ NoSuchFieldError -> 0x0285 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0285 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x0285 }
            L_0x0285:
                f40158f = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.e0.l.<clinit>():void");
        }
    }

    private e0() {
    }

    @NotNull
    public static final PKRTileListType A(@NotNull String str) {
        PKRTileListType pKRTileListType = (PKRTileListType) f40142f.b(str);
        if (pKRTileListType != null) {
            return pKRTileListType;
        }
        return PKRTileListType.PKRL_Unknown;
    }

    public static final boolean B(@NotNull PKRGameItemType pKRGameItemType) {
        return PKRGameItemType.PKRIT_RingGame == pKRGameItemType || PKRGameItemType.PKRIT_Table == pKRGameItemType;
    }

    public static final boolean C(@NotNull PKRPotStructure pKRPotStructure, long j10, long j11) {
        if (pKRPotStructure == PKRPotStructure.PKRPS_Limit) {
            j10 = 0;
        }
        if (0 >= j10 || 100 >= j11 / j10) {
            return false;
        }
        return true;
    }

    public static final boolean D(@NotNull PKRGameItemType pKRGameItemType) {
        return PKRGameItemType.PKRIT_Tournament == pKRGameItemType;
    }

    public static final boolean E(@NotNull PKRPrizeUnit pKRPrizeUnit) {
        return pKRPrizeUnit == PKRPrizeUnit.PKRPU_PM || pKRPrizeUnit == PKRPrizeUnit.PKRPU_RM || pKRPrizeUnit == PKRPrizeUnit.PKRPU_Fpp;
    }

    public static final boolean F(@NotNull PKRGameItemType pKRGameItemType) {
        return PKRGameItemType.PKRIT_SitAndGo == pKRGameItemType;
    }

    public static final boolean G(@NotNull PKRGameItemType pKRGameItemType) {
        return F(pKRGameItemType) || D(pKRGameItemType);
    }

    @NotNull
    public static final String H(@NotNull PKRTileListType pKRTileListType) {
        String str = (String) f40142f.a(pKRTileListType);
        return str != null ? str : "";
    }

    @NotNull
    public static final String a(@NotNull GameItem gameItem) {
        int i10;
        PKRGameItemType type = gameItem.getType();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = l.f40153a[type.ordinal()];
        }
        switch (i10) {
            case 1:
            case 5:
                if (gameItem.getIsZoom()) {
                    return "zoom";
                }
                return "cash";
            case 2:
                return "sng";
            case 3:
                return "mtt";
            case 4:
                return "sag";
            case 6:
                return "ppp";
            default:
                return PlatformUtils.UNKNOWN;
        }
    }

    public static final String b(PKRGameType pKRGameType) {
        if (pKRGameType == null || !f40146j.contains(pKRGameType)) {
            return null;
        }
        return (String) f40145i.a(pKRGameType);
    }

    public static final PKRGameCategoryType d(@NotNull String str) {
        return (PKRGameCategoryType) f40150n.b(str);
    }

    @NotNull
    public static final String e(@NotNull PKRGameCategoryType pKRGameCategoryType) {
        String str = (String) f40150n.a(pKRGameCategoryType);
        return str == null ? "" : str;
    }

    @NotNull
    public static final String f(PKRGameItemType pKRGameItemType) {
        int i10;
        if (pKRGameItemType == null) {
            i10 = -1;
        } else {
            i10 = l.f40153a[pKRGameItemType.ordinal()];
        }
        switch (i10) {
            case -1:
            case 7:
                return "";
            case 1:
                return "ringgame";
            case 2:
                return "sitandgo";
            case 3:
                return "tournament";
            case 4:
                return "spinandgo";
            case 5:
                return "table";
            case 6:
                return "progressiveplus";
            default:
                throw new r();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0094, code lost:
        if (com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus == r14) goto L_0x0080;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String g(com.pokerstars.mppoker.PKRGameItemType r14, com.pokerstars.mppoker.NGTournSpeedTypes r15, java.lang.String r16, boolean r17) {
        /*
            r0 = 1
            if (r16 == 0) goto L_0x000c
            boolean r1 = kotlin.text.r.E(r16)
            if (r1 == 0) goto L_0x000a
            goto L_0x000c
        L_0x000a:
            r1 = 0
            goto L_0x000d
        L_0x000c:
            r1 = 1
        L_0x000d:
            if (r1 == 0) goto L_0x009e
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            java.lang.String r5 = ""
            r6 = -1
            if (r17 == 0) goto L_0x0050
            if (r15 != 0) goto L_0x001c
            r7 = -1
            goto L_0x0024
        L_0x001c:
            int[] r7 = vf.e0.l.f40155c
            int r8 = r15.ordinal()
            r7 = r7[r8]
        L_0x0024:
            if (r7 == r6) goto L_0x0042
            if (r7 == r0) goto L_0x0040
            if (r7 == r4) goto L_0x003d
            if (r7 == r3) goto L_0x003a
            if (r7 == r2) goto L_0x0037
            if (r7 != r1) goto L_0x0031
            goto L_0x0042
        L_0x0031:
            sk.r r0 = new sk.r
            r0.<init>()
            throw r0
        L_0x0037:
            java.lang.String r5 = "TXTCLI_Slow"
            goto L_0x0042
        L_0x003a:
            java.lang.String r5 = "TXTCLI_Hyper_Turbo"
            goto L_0x0042
        L_0x003d:
            java.lang.String r5 = "TXTCLI_Turbo"
            goto L_0x0042
        L_0x0040:
            java.lang.String r5 = "TXTCLI_Regular"
        L_0x0042:
            r6 = r5
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 62
            r13 = 0
            java.lang.String r0 = com.pokerstars.mf.z2.r(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L_0x00a0
        L_0x0050:
            if (r15 != 0) goto L_0x0054
            r7 = -1
            goto L_0x005c
        L_0x0054:
            int[] r7 = vf.e0.l.f40155c
            int r8 = r15.ordinal()
            r7 = r7[r8]
        L_0x005c:
            java.lang.String r8 = "Hyper"
            if (r7 == r6) goto L_0x0097
            if (r7 == r0) goto L_0x0091
            if (r7 == r4) goto L_0x0082
            if (r7 == r3) goto L_0x0080
            if (r7 == r2) goto L_0x0071
            if (r7 != r1) goto L_0x006b
            goto L_0x0097
        L_0x006b:
            sk.r r0 = new sk.r
            r0.<init>()
            throw r0
        L_0x0071:
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 62
            r8 = 0
            java.lang.String r1 = "TXTCLI_Slow"
            java.lang.String r5 = com.pokerstars.mf.z2.r(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0097
        L_0x0080:
            r5 = r8
            goto L_0x0097
        L_0x0082:
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 62
            r13 = 0
            java.lang.String r6 = "TXTCLI_Turbo"
            java.lang.String r5 = com.pokerstars.mf.z2.r(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L_0x0097
        L_0x0091:
            com.pokerstars.mppoker.PKRGameItemType r0 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus
            r1 = r14
            if (r0 != r1) goto L_0x0097
            goto L_0x0080
        L_0x0097:
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r5.toUpperCase(r0)
            goto L_0x00a0
        L_0x009e:
            r0 = r16
        L_0x00a0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.e0.g(com.pokerstars.mppoker.PKRGameItemType, com.pokerstars.mppoker.NGTournSpeedTypes, java.lang.String, boolean):java.lang.String");
    }

    public static /* synthetic */ String h(PKRGameItemType pKRGameItemType, NGTournSpeedTypes nGTournSpeedTypes, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return g(pKRGameItemType, nGTournSpeedTypes, str, z10);
    }

    @NotNull
    public static final PKRGameType i(@NotNull String str) {
        PKRGameType pKRGameType = (PKRGameType) f40144h.b(str);
        return pKRGameType == null ? PKRGameType.PKRG_None : pKRGameType;
    }

    @NotNull
    public static final String j(@NotNull PKRGameType pKRGameType) {
        String str = (String) f40144h.a(pKRGameType);
        return str == null ? "" : str;
    }

    @NotNull
    public static final NGTournVariantTypes k(@NotNull String str) {
        NGTournVariantTypes nGTournVariantTypes = (NGTournVariantTypes) f40140d.b(str);
        if (nGTournVariantTypes == null) {
            return NGTournVariantTypes.NGTournVariant_None;
        }
        return nGTournVariantTypes;
    }

    @NotNull
    public static final String l(@NotNull NGTournVariantTypes nGTournVariantTypes) {
        String str = (String) f40140d.a(nGTournVariantTypes);
        return str == null ? "" : str;
    }

    @NotNull
    public static final String m(PKRPotStructure pKRPotStructure) {
        int i10;
        if (pKRPotStructure == null) {
            i10 = -1;
        } else {
            i10 = l.f40156d[pKRPotStructure.ordinal()];
        }
        switch (i10) {
            case -1:
            case 6:
                return "";
            case 1:
                return "lmt";
            case 2:
                return "pl";
            case 3:
                return "nl";
            case 4:
                return "pnl";
            case 5:
                return "mix";
            default:
                throw new r();
        }
    }

    @NotNull
    public static final NGTableHasAnteTypes n(@NotNull String str) {
        NGTableHasAnteTypes nGTableHasAnteTypes = (NGTableHasAnteTypes) f40149m.b(str);
        if (nGTableHasAnteTypes == null) {
            return NGTableHasAnteTypes.NGTableHasAnte_None;
        }
        return nGTableHasAnteTypes;
    }

    @NotNull
    public static final String o(@NotNull NGTableHasAnteTypes nGTableHasAnteTypes) {
        String str = (String) f40149m.a(nGTableHasAnteTypes);
        return str == null ? "" : str;
    }

    @NotNull
    public static final NGTableHasCapTypes p(@NotNull String str) {
        NGTableHasCapTypes nGTableHasCapTypes = (NGTableHasCapTypes) f40151o.b(str);
        if (nGTableHasCapTypes == null) {
            return NGTableHasCapTypes.NGTableHasCap_None;
        }
        return nGTableHasCapTypes;
    }

    @NotNull
    public static final String q(@NotNull NGTableHasCapTypes nGTableHasCapTypes) {
        String str = (String) f40151o.a(nGTableHasCapTypes);
        return str == null ? "" : str;
    }

    @NotNull
    public static final NGMaxTableSizeTypes r(@NotNull String str) {
        NGMaxTableSizeTypes nGMaxTableSizeTypes = (NGMaxTableSizeTypes) f40152p.b(str);
        if (nGMaxTableSizeTypes == null) {
            return NGMaxTableSizeTypes.NGMaxTableSize_TenMax;
        }
        return nGMaxTableSizeTypes;
    }

    @NotNull
    public static final String s(@NotNull NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        String str = (String) f40152p.a(nGMaxTableSizeTypes);
        return str == null ? "" : str;
    }

    @NotNull
    public static final NGTableVariantTypes t(@NotNull String str) {
        NGTableVariantTypes nGTableVariantTypes = (NGTableVariantTypes) f40148l.b(str);
        if (nGTableVariantTypes == null) {
            return NGTableVariantTypes.NGTableVariant_None;
        }
        return nGTableVariantTypes;
    }

    @NotNull
    public static final String u(@NotNull NGTableVariantTypes nGTableVariantTypes) {
        String str = (String) f40148l.a(nGTableVariantTypes);
        return str == null ? "" : str;
    }

    @NotNull
    public static final String v(PKRTournGroupTypes pKRTournGroupTypes) {
        String str;
        if (pKRTournGroupTypes != null) {
            str = pKRTournGroupTypes.name();
        } else {
            str = null;
        }
        if (str == null || Intrinsics.a(PKRTournGroupTypes.PKRTGT_None.name(), str)) {
            return "";
        }
        return s.C0(str, "PKRTGT_").toLowerCase(Locale.ROOT);
    }

    @NotNull
    public static final NGTournSpeedTypes w(@NotNull String str) {
        NGTournSpeedTypes nGTournSpeedTypes = (NGTournSpeedTypes) f40147k.b(str);
        if (nGTournSpeedTypes == null) {
            return NGTournSpeedTypes.NGTournSpeed_Regular;
        }
        return nGTournSpeedTypes;
    }

    @NotNull
    public static final String x(@NotNull NGTournSpeedTypes nGTournSpeedTypes) {
        String str = (String) f40147k.a(nGTournSpeedTypes);
        return str == null ? "" : str;
    }

    @NotNull
    public final Map<Long, String> c() {
        return f40143g;
    }

    @NotNull
    public final Set<String> y(int i10) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry next : f40139c.entrySet()) {
            String str = (String) next.getValue();
            if ((((PKRTournVariants) next.getKey()).swigValue() & i10) != 0) {
                linkedHashSet.add(str);
            }
        }
        return linkedHashSet;
    }

    @NotNull
    public final Map<Integer, String> z() {
        return f40138b;
    }
}
