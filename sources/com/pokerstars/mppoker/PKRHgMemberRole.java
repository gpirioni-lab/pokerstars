package com.pokerstars.mppoker;

public enum PKRHgMemberRole {
    PKReHrMemberRoleMember((String) mppokerJNI.PKReHrMemberRoleMember_get()),
    PKReHrMemberRoleFounder((String) mppokerJNI.PKReHrMemberRoleFounder_get()),
    PKReHrMemberRoleAdmin((String) mppokerJNI.PKReHrMemberRoleAdmin_get()),
    PKReHrMemberRoleShadowFounder((String) mppokerJNI.PKReHrMemberRoleShadowFounder_get()),
    PKReHrMemberRoleObserver((String) mppokerJNI.PKReHrMemberRoleObserver_get()),
    PKReHrMemberRoleApplied((String) mppokerJNI.PKReHrMemberRoleApplied_get()),
    PKReHrMemberRoleGuest((String) mppokerJNI.PKReHrMemberRoleGuest_get()),
    PKReHrMemberRoleSuspended((String) mppokerJNI.PKReHrMemberRoleSuspended_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRHgMemberRole swigToEnum(int i10) {
        PKRHgMemberRole[] pKRHgMemberRoleArr = (PKRHgMemberRole[]) PKRHgMemberRole.class.getEnumConstants();
        for (PKRHgMemberRole pKRHgMemberRole : pKRHgMemberRoleArr) {
            if (pKRHgMemberRole.swigValue == i10) {
                return pKRHgMemberRole;
            }
        }
        return pKRHgMemberRoleArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRHgMemberRole(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRHgMemberRole(PKRHgMemberRole pKRHgMemberRole) {
        int i10 = pKRHgMemberRole.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
