package com.pokerstars.mf;

import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRSideGameStatusType;
import com.pokerstars.mppoker.PKRSideGameType;
import com.pokerstars.mppoker.VectorGameManagerCard;
import com.pokerstars.mppoker.VectorLobbyListInfo;
import com.pokerstars.mpsrv.IError;
import java.util.List;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import vf.q;

public abstract class MfPokerDelegate {
    public MfPokerDelegate() {
        f0.M.post(new d4(this));
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(MfPokerDelegate mfPokerDelegate) {
        q.f40310c.a(mfPokerDelegate);
    }

    public void A() {
    }

    public void B(@NotNull String str) {
    }

    public void C(long j10, @NotNull Lobby.BrandedLobbyData brandedLobbyData) {
    }

    public void D(long j10, @NotNull String str) {
    }

    public void E(long j10, @NotNull String str) {
    }

    public void F(long j10, @NotNull String str) {
    }

    public void G(@NotNull Error error) {
    }

    public void H() {
    }

    public void I(long j10) {
    }

    public void J() {
    }

    public void K() {
    }

    public void L(long j10) {
    }

    public void M() {
    }

    public void N() {
    }

    public void O() {
    }

    public void P(long j10, boolean z10, boolean z11, @NotNull String str, @NotNull String str2, PKRSideGameType pKRSideGameType, PKRSideGameStatusType pKRSideGameStatusType) {
    }

    public void Q(Error error) {
    }

    public void R() {
    }

    public void S(long j10, @NotNull String str, @NotNull String str2, @NotNull String str3, long j11) {
    }

    public void T(@NotNull Error error) {
    }

    public final void b() {
        q.f40310c.c(this);
    }

    public void c(long j10, VectorLobbyListInfo vectorLobbyListInfo) {
    }

    public void d(long j10, @NotNull String str) {
    }

    public void e(Error error) {
    }

    public void f(@NotNull q3 q3Var, long j10) {
    }

    public void g() {
    }

    public void h(@NotNull IError iError) {
    }

    public void i(int i10, @NotNull List<String> list, List<String> list2, boolean z10) {
    }

    public void j() {
    }

    public void k(long j10, boolean z10) {
    }

    public void l(long j10, boolean z10) {
    }

    public void m(long j10, boolean z10) {
    }

    public void n(long j10, byte b10, VectorGameManagerCard vectorGameManagerCard) {
    }

    public void o(long j10) {
    }

    public void p(long j10, long j11) {
    }

    public void q(long j10) {
    }

    public void r(long j10) {
    }

    public void s(long j10, boolean z10) {
    }

    public void t(long j10, GameManager.Message message) {
    }

    public void u(long j10, boolean z10) {
    }

    public void v(long j10, String str, boolean z10) {
    }

    public void w(long j10, GameManager.Message message) {
    }

    public void x(Error error) {
    }

    public void y(long j10) {
    }

    public void z(Error error) {
    }
}
