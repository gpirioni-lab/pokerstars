package com.pokerstars.mppoker;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpcocos.CocosDirector;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.impl.ChatTextLine;
import com.pokerstars.mppoker.impl.GameViewHolder;
import com.pokerstars.mppoker.impl.ReplayerGameViewHolder;
import com.pokerstars.mpsrv.Logger;
import java.util.HashMap;
import java.util.Map;

@SuppressLint({"UseSparseArrays"})
public class GameViewManager {
    private static GameManager.Listener gameManagerListener = new GameManager.Listener() {
        public void onGameItemUpdated(long j10) {
            GameViewManager.log("GameManager.Listener.onGameItemUpdated() " + j10);
            ViewGroup viewGroup = (ViewGroup) GameViewManager.pendingAttachGames.get(Long.valueOf(j10));
            if (viewGroup != null) {
                GameViewManager.attachGame(j10, viewGroup);
                GameViewManager.pendingAttachGames.remove(Long.valueOf(j10));
            }
        }
    };
    private static Map<Long, GameViewHolder> gameViewHolders = new HashMap();
    /* access modifiers changed from: private */
    public static Map<Long, ViewGroup> pendingAttachGames = new HashMap();

    private static void _askForStacks(long j10, String str, String str2, long j11, boolean z10) {
        log("_askForStacks() gameId " + j10 + " title " + str + " message " + str2 + " availableStacks " + j11 + " show " + z10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.askForStacks(str, str2, j11, z10);
        }
    }

    private static void _attachReplayerView(long j10, long j11) {
        ReplayerGameViewHolder.attachReplayerView(j10, j11, gameViewHolders);
    }

    private static boolean _canAttachReplayer(long j10) {
        return gameViewHolders.get(Long.valueOf(j10)) != null && ReplayerGameViewHolder.getReplayerGameViewHolder(j10) == null;
    }

    private static void _chatChanged(long j10, String str) {
        log("_chatChanged() gameId " + j10 + " str " + str);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.chatChanged(str);
        }
    }

    private static void _chatLinesChanged(long j10, ChatTextLine[] chatTextLineArr, @Nullable int[] iArr) {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("_chatLinesChanged() gameId ");
        sb2.append(j10);
        sb2.append(" lines ");
        sb2.append(chatTextLineArr.length);
        sb2.append(" obsoleteLines ");
        if (iArr != null) {
            obj = Integer.valueOf(iArr.length);
        } else {
            obj = "null";
        }
        sb2.append(obj);
        log(sb2.toString());
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.chatLinesChanged(chatTextLineArr, iArr);
        }
    }

    private static void _detachGame(long j10) {
        detachGame(j10);
    }

    private static void _detachReplayerView(long j10) {
        ReplayerGameViewHolder.detachReplayerView(j10, gameViewHolders);
    }

    private static void _hideReplayerView(long j10) {
        ReplayerGameViewHolder.hideReplayerView(j10, new a(j10), gameViewHolders);
    }

    /* access modifiers changed from: private */
    public static void _requestCloseGame(long j10) {
        CocosDirector.closeGame(j10, new b(j10));
    }

    private static void _setupChatView(long j10, float f10, float f11, float f12, float f13, boolean z10) {
        log("_setupChatView() gameId " + j10 + " x " + f10 + " y " + f11 + " width " + f12 + " height " + f13 + " show " + z10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.setupChatView(f10, f11, f12, f13, z10);
        }
    }

    private static void _shareReplayerHand(long j10, String str) {
        ReplayerGameViewHolder.shareReplayerHand(j10, str);
    }

    private static void _showChatView(long j10, boolean z10) {
        log("_showChatView() gameId " + j10 + " show " + z10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.showChatView(z10);
        }
    }

    private static void _showChatViewFullScreen(long j10) {
        log("_showChatViewFullScreen() gameId " + j10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.showChatViewFullScreen();
        }
    }

    private static void _showHandHistory(long j10, boolean z10) {
        log("_showHandHistory() gameId " + j10 + " show " + z10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.showHandHistory(z10, true);
        }
    }

    private static void _showReplayerView(long j10) {
        ReplayerGameViewHolder.showReplayerView(j10, gameViewHolders);
    }

    private static void _showTournDealView(long j10, boolean z10, String str) {
        log("_showTournDealView() gameId " + j10 + " show " + z10 + " webTag " + str);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.showTournDealView(j10, z10, str, true);
        }
    }

    private static void _sideGameExecuteJS(long j10, String str) {
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.sideGameExecuteJS(str);
        }
    }

    private static void _sideGameLoadURL(long j10, String str, boolean z10) {
        log("_sideGameLoadURL() gameId " + j10 + " url " + str);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.sideGameLoadUrl(str, true, z10);
        }
    }

    private static void _sideGameShow(long j10, boolean z10) {
        log("_sideGameShow() gameId " + j10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.sideGameShow(z10);
        }
    }

    private static void _sideGameToggle(long j10) {
        log("_sideGameToggle() gameId " + j10);
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.sideGameToggle();
        }
    }

    private static void _updateTableSize(long j10) {
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            gameViewHolder.updateTableSize();
        }
    }

    public static void attachGame(long j10, ViewGroup viewGroup) {
        if (GameManager.isGameItemReady(j10)) {
            GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
            if (gameViewHolder == null) {
                gameViewHolder = new GameViewHolder(j10);
                gameViewHolders.put(Long.valueOf(j10), gameViewHolder);
            }
            gameViewHolder.attach(viewGroup);
            return;
        }
        pendingAttachGames.put(Long.valueOf(j10), viewGroup);
    }

    /* access modifiers changed from: private */
    public static native void closeGameNative(long j10);

    public static boolean cocosProcessingTouches() {
        for (Map.Entry next : gameViewHolders.entrySet()) {
            if (((GameViewHolder) next.getValue()).isVisible() && CocosDirector.cocosProcessingTouches(((Long) next.getKey()).longValue())) {
                return true;
            }
        }
        return false;
    }

    public static void detachGame(long j10) {
        if (pendingAttachGames.get(Long.valueOf(j10)) == null) {
            GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
            if (gameViewHolder != null) {
                gameViewHolder.detach();
                gameViewHolders.remove(Long.valueOf(j10));
                return;
            }
            return;
        }
        pendingAttachGames.remove(Long.valueOf(j10));
    }

    public static void getGameScreenShot(long j10, @NonNull CocosDirector.CocosScreenShotListener cocosScreenShotListener) {
        CocosDirector.getGameScreenShot(j10, cocosScreenShotListener);
    }

    /* access modifiers changed from: private */
    public static void log(String str) {
        Logger.log(true, GameViewManager.class.getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str);
    }

    public static boolean onBackPressed(long j10) {
        GameViewHolder gameViewHolder = gameViewHolders.get(Long.valueOf(j10));
        if (gameViewHolder != null) {
            return gameViewHolder.onBackPressed();
        }
        return false;
    }
}
