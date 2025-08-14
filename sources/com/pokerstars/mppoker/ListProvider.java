package com.pokerstars.mppoker;

import androidx.annotation.NonNull;
import com.pokerstars.mppoker.Lobby;
import java.math.BigInteger;

public class ListProvider {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ListProvider(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ListProvider listProvider) {
        if (listProvider == null) {
            return 0;
        }
        return listProvider.swigCPtr;
    }

    protected static long swigRelease(ListProvider listProvider) {
        if (listProvider == null) {
            return 0;
        }
        if (listProvider.swigCMemOwn) {
            long j10 = listProvider.swigCPtr;
            listProvider.swigCMemOwn = false;
            listProvider.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public void clearItems() {
        mppokerJNI.ListProvider_clearItems(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_ListProvider(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public String getBuyInCurrency() {
        return mppokerJNI.ListProvider_getBuyInCurrency(this.swigCPtr, this);
    }

    @NonNull
    public GameItem getGameItem(long j10) {
        return new GameItem(mppokerJNI.ListProvider_getGameItem(this.swigCPtr, this, j10), true);
    }

    @NonNull
    public ItemListInfo getItemListInfo() {
        return new ItemListInfo(mppokerJNI.ListProvider_getItemListInfo(this.swigCPtr, this), true);
    }

    public long getItemsCount() {
        return mppokerJNI.ListProvider_getItemsCount(this.swigCPtr, this);
    }

    public String getTableDesc(long j10) {
        return mppokerJNI.ListProvider_getTableDesc(this.swigCPtr, this, j10);
    }

    @NonNull
    public TileItem getTileItem(long j10) {
        return new TileItem(mppokerJNI.ListProvider_getTileItem(this.swigCPtr, this, j10), true);
    }

    public long getTotalCount() {
        return mppokerJNI.ListProvider_getTotalCount(this.swigCPtr, this);
    }

    public void onItemOpenError(@NonNull Error error) {
        if (getClass() == ListProvider.class) {
            mppokerJNI.ListProvider_onItemOpenError(this.swigCPtr, this, Error.getCPtr(error), error);
            return;
        }
        mppokerJNI.ListProvider_onItemOpenErrorSwigExplicitListProvider(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void onItemOpened(long j10) {
        if (getClass() == ListProvider.class) {
            mppokerJNI.ListProvider_onItemOpened(this.swigCPtr, this, j10);
        } else {
            mppokerJNI.ListProvider_onItemOpenedSwigExplicitListProvider(this.swigCPtr, this, j10);
        }
    }

    public void onItemsReloaded(long j10, @NonNull ItemListInfo itemListInfo) {
        if (getClass() == ListProvider.class) {
            mppokerJNI.ListProvider_onItemsReloaded(this.swigCPtr, this, j10, ItemListInfo.getCPtr(itemListInfo), itemListInfo);
            return;
        }
        mppokerJNI.ListProvider_onItemsReloadedSwigExplicitListProvider(this.swigCPtr, this, j10, ItemListInfo.getCPtr(itemListInfo), itemListInfo);
    }

    public void onItemsUpdated(VectorUInt32 vectorUInt32) {
        if (getClass() == ListProvider.class) {
            mppokerJNI.ListProvider_onItemsUpdated(this.swigCPtr, this, VectorUInt32.getCPtr(vectorUInt32), vectorUInt32);
            return;
        }
        mppokerJNI.ListProvider_onItemsUpdatedSwigExplicitListProvider(this.swigCPtr, this, VectorUInt32.getCPtr(vectorUInt32), vectorUInt32);
    }

    public long openItem(long j10) {
        return mppokerJNI.ListProvider_openItem(this.swigCPtr, this, j10);
    }

    public long requestItems(long j10) {
        return mppokerJNI.ListProvider_requestItems__SWIG_0(this.swigCPtr, this, j10);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mppokerJNI.ListProvider_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mppokerJNI.ListProvider_change_ownership(this, this.swigCPtr, true);
    }

    public long requestItems(long j10, Filter filter) {
        return mppokerJNI.ListProvider_requestItems__SWIG_1(this.swigCPtr, this, j10, Filter.getCPtr(filter), filter);
    }

    public static class Filter {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Filter(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Filter filter) {
            if (filter == null) {
                return 0;
            }
            return filter.swigCPtr;
        }

        protected static long swigRelease(Filter filter) {
            if (filter == null) {
                return 0;
            }
            if (filter.swigCMemOwn) {
                long j10 = filter.swigCPtr;
                filter.swigCMemOwn = false;
                filter.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public void copyFrom(Filter filter) {
            mppokerJNI.ListProvider_Filter_copyFrom(this.swigCPtr, this, getCPtr(filter), filter);
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ListProvider_Filter(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void fromString(@NonNull String str) {
            mppokerJNI.ListProvider_Filter_fromString(this.swigCPtr, this, str);
        }

        public VectorGameCategoryType getGameCategoryTypes() {
            long ListProvider_Filter_gameCategoryTypes_get = mppokerJNI.ListProvider_Filter_gameCategoryTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_gameCategoryTypes_get == 0) {
                return null;
            }
            return new VectorGameCategoryType(ListProvider_Filter_gameCategoryTypes_get, false);
        }

        public VectorTournSpeedTypes getGameSpeeds() {
            long ListProvider_Filter_gameSpeeds_get = mppokerJNI.ListProvider_Filter_gameSpeeds_get(this.swigCPtr, this);
            if (ListProvider_Filter_gameSpeeds_get == 0) {
                return null;
            }
            return new VectorTournSpeedTypes(ListProvider_Filter_gameSpeeds_get, false);
        }

        public VectorGameType getGameTypes() {
            long ListProvider_Filter_gameTypes_get = mppokerJNI.ListProvider_Filter_gameTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_gameTypes_get == 0) {
                return null;
            }
            return new VectorGameType(ListProvider_Filter_gameTypes_get, false);
        }

        public boolean getIgnoreEmptyFields() {
            return mppokerJNI.ListProvider_Filter_ignoreEmptyFields_get(this.swigCPtr, this);
        }

        public long getMaxBuyIn() {
            return mppokerJNI.ListProvider_Filter_maxBuyIn_get(this.swigCPtr, this);
        }

        public int getMaxNumberOfPlayers() {
            return mppokerJNI.ListProvider_Filter_maxNumberOfPlayers_get(this.swigCPtr, this);
        }

        public VectorMaxTableSizeType getMaxTableSizeTypes() {
            long ListProvider_Filter_maxTableSizeTypes_get = mppokerJNI.ListProvider_Filter_maxTableSizeTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_maxTableSizeTypes_get == 0) {
                return null;
            }
            return new VectorMaxTableSizeType(ListProvider_Filter_maxTableSizeTypes_get, false);
        }

        public long getMinBuyIn() {
            return mppokerJNI.ListProvider_Filter_minBuyIn_get(this.swigCPtr, this);
        }

        public int getMinNumberOfPlayers() {
            return mppokerJNI.ListProvider_Filter_minNumberOfPlayers_get(this.swigCPtr, this);
        }

        public VectorTournVariantType getNegateTournVariantTypes() {
            long ListProvider_Filter_negateTournVariantTypes_get = mppokerJNI.ListProvider_Filter_negateTournVariantTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_negateTournVariantTypes_get == 0) {
                return null;
            }
            return new VectorTournVariantType(ListProvider_Filter_negateTournVariantTypes_get, false);
        }

        public int getStartingWithin() {
            return mppokerJNI.ListProvider_Filter_startingWithin_get(this.swigCPtr, this);
        }

        public VectorTableHasAnteType getTableHasAnteTypes() {
            long ListProvider_Filter_tableHasAnteTypes_get = mppokerJNI.ListProvider_Filter_tableHasAnteTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_tableHasAnteTypes_get == 0) {
                return null;
            }
            return new VectorTableHasAnteType(ListProvider_Filter_tableHasAnteTypes_get, false);
        }

        public VectorTableHasCapType getTableHasCapTypes() {
            long ListProvider_Filter_tableHasCapTypes_get = mppokerJNI.ListProvider_Filter_tableHasCapTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_tableHasCapTypes_get == 0) {
                return null;
            }
            return new VectorTableHasCapType(ListProvider_Filter_tableHasCapTypes_get, false);
        }

        public VectorTableVariantType getTableVariantTypes() {
            long ListProvider_Filter_tableVariantTypes_get = mppokerJNI.ListProvider_Filter_tableVariantTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_tableVariantTypes_get == 0) {
                return null;
            }
            return new VectorTableVariantType(ListProvider_Filter_tableVariantTypes_get, false);
        }

        public VectorTournStateType getTournStateTypes() {
            long ListProvider_Filter_tournStateTypes_get = mppokerJNI.ListProvider_Filter_tournStateTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_tournStateTypes_get == 0) {
                return null;
            }
            return new VectorTournStateType(ListProvider_Filter_tournStateTypes_get, false);
        }

        public VectorTournVariantType getTournVariantTypes() {
            long ListProvider_Filter_tournVariantTypes_get = mppokerJNI.ListProvider_Filter_tournVariantTypes_get(this.swigCPtr, this);
            if (ListProvider_Filter_tournVariantTypes_get == 0) {
                return null;
            }
            return new VectorTournVariantType(ListProvider_Filter_tournVariantTypes_get, false);
        }

        public void setGameCategoryTypes(VectorGameCategoryType vectorGameCategoryType) {
            mppokerJNI.ListProvider_Filter_gameCategoryTypes_set(this.swigCPtr, this, VectorGameCategoryType.getCPtr(vectorGameCategoryType), vectorGameCategoryType);
        }

        public void setGameSpeeds(VectorTournSpeedTypes vectorTournSpeedTypes) {
            mppokerJNI.ListProvider_Filter_gameSpeeds_set(this.swigCPtr, this, VectorTournSpeedTypes.getCPtr(vectorTournSpeedTypes), vectorTournSpeedTypes);
        }

        public void setGameTypes(VectorGameType vectorGameType) {
            mppokerJNI.ListProvider_Filter_gameTypes_set(this.swigCPtr, this, VectorGameType.getCPtr(vectorGameType), vectorGameType);
        }

        public void setIgnoreEmptyFields(boolean z10) {
            mppokerJNI.ListProvider_Filter_ignoreEmptyFields_set(this.swigCPtr, this, z10);
        }

        public void setMaxBuyIn(long j10) {
            mppokerJNI.ListProvider_Filter_maxBuyIn_set(this.swigCPtr, this, j10);
        }

        public void setMaxNumberOfPlayers(int i10) {
            mppokerJNI.ListProvider_Filter_maxNumberOfPlayers_set(this.swigCPtr, this, i10);
        }

        public void setMaxTableSizeTypes(VectorMaxTableSizeType vectorMaxTableSizeType) {
            mppokerJNI.ListProvider_Filter_maxTableSizeTypes_set(this.swigCPtr, this, VectorMaxTableSizeType.getCPtr(vectorMaxTableSizeType), vectorMaxTableSizeType);
        }

        public void setMinBuyIn(long j10) {
            mppokerJNI.ListProvider_Filter_minBuyIn_set(this.swigCPtr, this, j10);
        }

        public void setMinNumberOfPlayers(int i10) {
            mppokerJNI.ListProvider_Filter_minNumberOfPlayers_set(this.swigCPtr, this, i10);
        }

        public void setNegateTournVariantTypes(VectorTournVariantType vectorTournVariantType) {
            mppokerJNI.ListProvider_Filter_negateTournVariantTypes_set(this.swigCPtr, this, VectorTournVariantType.getCPtr(vectorTournVariantType), vectorTournVariantType);
        }

        public void setStartingWithin(int i10) {
            mppokerJNI.ListProvider_Filter_startingWithin_set(this.swigCPtr, this, i10);
        }

        public void setTableHasAnteTypes(VectorTableHasAnteType vectorTableHasAnteType) {
            mppokerJNI.ListProvider_Filter_tableHasAnteTypes_set(this.swigCPtr, this, VectorTableHasAnteType.getCPtr(vectorTableHasAnteType), vectorTableHasAnteType);
        }

        public void setTableHasCapTypes(VectorTableHasCapType vectorTableHasCapType) {
            mppokerJNI.ListProvider_Filter_tableHasCapTypes_set(this.swigCPtr, this, VectorTableHasCapType.getCPtr(vectorTableHasCapType), vectorTableHasCapType);
        }

        public void setTableVariantTypes(VectorTableVariantType vectorTableVariantType) {
            mppokerJNI.ListProvider_Filter_tableVariantTypes_set(this.swigCPtr, this, VectorTableVariantType.getCPtr(vectorTableVariantType), vectorTableVariantType);
        }

        public void setTournStateTypes(VectorTournStateType vectorTournStateType) {
            mppokerJNI.ListProvider_Filter_tournStateTypes_set(this.swigCPtr, this, VectorTournStateType.getCPtr(vectorTournStateType), vectorTournStateType);
        }

        public void setTournVariantTypes(VectorTournVariantType vectorTournVariantType) {
            mppokerJNI.ListProvider_Filter_tournVariantTypes_set(this.swigCPtr, this, VectorTournVariantType.getCPtr(vectorTournVariantType), vectorTournVariantType);
        }

        public String toString() {
            return mppokerJNI.ListProvider_Filter_toString(this.swigCPtr, this);
        }

        public Filter() {
            this(mppokerJNI.new_ListProvider_Filter(), true);
        }
    }

    public static class ItemListInfo {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected ItemListInfo(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(ItemListInfo itemListInfo) {
            if (itemListInfo == null) {
                return 0;
            }
            return itemListInfo.swigCPtr;
        }

        protected static long swigRelease(ItemListInfo itemListInfo) {
            if (itemListInfo == null) {
                return 0;
            }
            if (itemListInfo.swigCMemOwn) {
                long j10 = itemListInfo.swigCPtr;
                itemListInfo.swigCMemOwn = false;
                itemListInfo.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_ListProvider_ItemListInfo(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public Filter getAvailableRanges() {
            long ListProvider_ItemListInfo_availableRanges_get = mppokerJNI.ListProvider_ItemListInfo_availableRanges_get(this.swigCPtr, this);
            if (ListProvider_ItemListInfo_availableRanges_get == 0) {
                return null;
            }
            return new Filter(ListProvider_ItemListInfo_availableRanges_get, false);
        }

        public long getItemsCount() {
            return mppokerJNI.ListProvider_ItemListInfo_itemsCount_get(this.swigCPtr, this);
        }

        public long getTotalCount() {
            return mppokerJNI.ListProvider_ItemListInfo_totalCount_get(this.swigCPtr, this);
        }

        public void setAvailableRanges(Filter filter) {
            mppokerJNI.ListProvider_ItemListInfo_availableRanges_set(this.swigCPtr, this, Filter.getCPtr(filter), filter);
        }

        public void setItemsCount(long j10) {
            mppokerJNI.ListProvider_ItemListInfo_itemsCount_set(this.swigCPtr, this, j10);
        }

        public void setTotalCount(long j10) {
            mppokerJNI.ListProvider_ItemListInfo_totalCount_set(this.swigCPtr, this, j10);
        }

        public ItemListInfo() {
            this(mppokerJNI.new_ListProvider_ItemListInfo(), true);
        }
    }

    public ListProvider(@NonNull PKRTileListType pKRTileListType, boolean z10, @NonNull PKRPMFilter pKRPMFilter) {
        this(mppokerJNI.new_ListProvider__SWIG_0(pKRTileListType.swigValue(), z10, pKRPMFilter.swigValue()), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(@NonNull PKRTileListType pKRTileListType, boolean z10) {
        this(mppokerJNI.new_ListProvider__SWIG_1(pKRTileListType.swigValue(), z10), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(@NonNull PKRTileListType pKRTileListType) {
        this(mppokerJNI.new_ListProvider__SWIG_2(pKRTileListType.swigValue()), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(VectorString vectorString) {
        this(mppokerJNI.new_ListProvider__SWIG_3(VectorString.getCPtr(vectorString), vectorString), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(Lobby.WizardRequestData wizardRequestData) {
        this(mppokerJNI.new_ListProvider__SWIG_4(Lobby.WizardRequestData.getCPtr(wizardRequestData), wizardRequestData), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(@NonNull String str) {
        this(mppokerJNI.new_ListProvider__SWIG_5(str), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(String str, boolean z10, @NonNull PKRPMFilter pKRPMFilter) {
        this(mppokerJNI.new_ListProvider__SWIG_6(str, z10, pKRPMFilter.swigValue()), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }

    public ListProvider(@NonNull PKRTileListType pKRTileListType, BigInteger bigInteger) {
        this(mppokerJNI.new_ListProvider__SWIG_7(pKRTileListType.swigValue(), bigInteger), true);
        mppokerJNI.ListProvider_director_connect(this, this.swigCPtr, true, true);
    }
}
