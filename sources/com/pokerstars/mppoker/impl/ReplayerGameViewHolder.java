package com.pokerstars.mppoker.impl;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import com.pokerstars.mpcocos.CocosDirector;
import com.pokerstars.mppoker.R;
import java.util.HashMap;
import java.util.Map;
import org.cocos2dx.lib.ResizeLayout;

public class ReplayerGameViewHolder {
    private static final Map<Long, ReplayerGameViewHolder> replayerGameViewHolders = new HashMap();
    private boolean gameClosing = false;
    private ResizeLayout gameContainer;
    private boolean gameHidden = true;
    private final long gameId;
    private View gameMask;

    public ReplayerGameViewHolder(long j10) {
        this.gameId = j10;
    }

    public static void attachReplayerView(long j10, long j11, @NonNull Map<Long, GameViewHolder> map) {
        if (j11 != 0) {
            Map<Long, ReplayerGameViewHolder> map2 = replayerGameViewHolders;
            if (map2.get(Long.valueOf(j10)) == null) {
                map2.put(Long.valueOf(j10), new ReplayerGameViewHolder(j11));
                GameViewHolder gameViewHolder = map.get(Long.valueOf(j10));
                if (gameViewHolder != null) {
                    gameViewHolder.attachReplayer();
                }
            }
        }
    }

    public static void detachReplayerView(long j10, @NonNull Map<Long, GameViewHolder> map) {
        if (j10 != 0) {
            for (Map.Entry next : replayerGameViewHolders.entrySet()) {
                Long l10 = (Long) next.getKey();
                ReplayerGameViewHolder replayerGameViewHolder = (ReplayerGameViewHolder) next.getValue();
                if (l10 != null && replayerGameViewHolder != null && replayerGameViewHolder.getGameId() == j10) {
                    GameViewHolder gameViewHolder = map.get(l10);
                    if (gameViewHolder != null) {
                        gameViewHolder.detachReplayer();
                    }
                    replayerGameViewHolders.remove(l10);
                    return;
                }
            }
        }
    }

    public static ReplayerGameViewHolder getReplayerGameViewHolder(long j10) {
        return replayerGameViewHolders.get(Long.valueOf(j10));
    }

    private void hide(@NonNull Runnable runnable) {
        ResizeLayout resizeLayout = this.gameContainer;
        if (resizeLayout != null) {
            ViewParent parent = resizeLayout.getParent();
            float f10 = 0.0f;
            if (parent instanceof View) {
                f10 = ((float) ((View) parent).getHeight()) - 1.0f;
            }
            this.gameContainer.animate().setDuration(250).translationY(f10).withEndAction(runnable).start();
        }
    }

    public static void hideReplayerView(long j10, @NonNull Runnable runnable, @NonNull Map<Long, GameViewHolder> map) {
        if (j10 != 0) {
            for (Map.Entry next : replayerGameViewHolders.entrySet()) {
                Long l10 = (Long) next.getKey();
                ReplayerGameViewHolder replayerGameViewHolder = (ReplayerGameViewHolder) next.getValue();
                if (l10 != null && replayerGameViewHolder != null && replayerGameViewHolder.getGameId() == j10) {
                    replayerGameViewHolder.gameClosing = true;
                    replayerGameViewHolder.gameHidden = true;
                    if (map.get(l10) != null) {
                        replayerGameViewHolder.hide(runnable);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$attach$0(View view, MotionEvent motionEvent) {
        return false;
    }

    public static void shareReplayerHand(long j10, String str) {
        ResizeLayout resizeLayout;
        if (j10 != 0 && str != null && !str.isEmpty()) {
            for (Map.Entry<Long, ReplayerGameViewHolder> value : replayerGameViewHolders.entrySet()) {
                ReplayerGameViewHolder replayerGameViewHolder = (ReplayerGameViewHolder) value.getValue();
                if (replayerGameViewHolder.getGameId() == j10 && (resizeLayout = replayerGameViewHolder.gameContainer) != null) {
                    Context context = resizeLayout.getContext();
                    if (context != null) {
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.TEXT", str);
                        intent.setType("text/plain");
                        context.startActivity(Intent.createChooser(intent, (CharSequence) null));
                        return;
                    }
                    return;
                }
            }
        }
    }

    private void show() {
        ResizeLayout resizeLayout = this.gameContainer;
        if (resizeLayout != null) {
            resizeLayout.animate().setDuration(250).translationY(0.0f).start();
        }
    }

    public static void showReplayerView(long j10, @NonNull Map<Long, GameViewHolder> map) {
        if (j10 != 0) {
            for (Map.Entry next : replayerGameViewHolders.entrySet()) {
                Long l10 = (Long) next.getKey();
                ReplayerGameViewHolder replayerGameViewHolder = (ReplayerGameViewHolder) next.getValue();
                if (l10 != null && replayerGameViewHolder != null && replayerGameViewHolder.getGameId() == j10) {
                    if (!replayerGameViewHolder.gameClosing) {
                        replayerGameViewHolder.gameHidden = false;
                        if (map.get(l10) != null) {
                            replayerGameViewHolder.show();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void attach(@NonNull View view) {
        float f10;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            ResizeLayout resizeLayout = (ResizeLayout) viewGroup.findViewById(R.id.cocos_replayer_game_container);
            this.gameContainer = resizeLayout;
            if (resizeLayout != null) {
                if (this.gameHidden) {
                    f10 = ((float) view.getHeight()) - 1.0f;
                } else {
                    f10 = 0.0f;
                }
                resizeLayout.setTranslationY(f10);
                this.gameContainer.setVisibility(0);
                View view2 = new View(view.getContext());
                this.gameMask = view2;
                view2.setVisibility(0);
                this.gameMask.setAlpha(0.0f);
                this.gameMask.setFocusable(false);
                this.gameMask.setOnTouchListener(new y0());
                this.gameMask.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(this.gameMask, viewGroup.indexOfChild(this.gameContainer) + 1);
                CocosDirector.attachGame(this.gameId, this.gameContainer);
            }
        }
    }

    public void detach() {
        ResizeLayout resizeLayout = this.gameContainer;
        if (resizeLayout != null) {
            CocosDirector.detachGame(this.gameId, resizeLayout);
            this.gameContainer.setVisibility(8);
            this.gameContainer = null;
        }
        View view = this.gameMask;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.gameMask);
            }
            this.gameMask = null;
        }
    }

    public long getGameId() {
        return this.gameId;
    }
}
