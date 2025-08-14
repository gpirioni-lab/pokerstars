package com.pokerstars.mpbba.api;

import com.pokerstars.mpbba.api.utils.Finishable;

public interface StateFinishOnDismiss {
    Class<? extends Finishable> getStateToFinishOnDismiss();
}
