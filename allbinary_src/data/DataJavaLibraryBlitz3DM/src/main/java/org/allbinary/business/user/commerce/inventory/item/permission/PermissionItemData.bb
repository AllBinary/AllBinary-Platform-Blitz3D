; jpackage org.allbinary.business.user.commerce.inventory.item.permission
; jclass PermissionItemData extends Object
Global PermissionItemData__sinit% = 0
Global PermissionItemData__sv_WHO% = 0
Function PermissionItemData__sget_WHO%()
    PermissionItemData__clinit()
    Return PermissionItemData__sv_WHO
    Return 0
End Function
Function PermissionItemData__sset_WHO%(v%)
    PermissionItemData__clinit()
    PermissionItemData__sv_WHO = v
    Return v
    Return 0
End Function
Global PermissionItemData__sv_WHAT% = 0
Function PermissionItemData__sget_WHAT%()
    PermissionItemData__clinit()
    Return PermissionItemData__sv_WHAT
    Return 0
End Function
Function PermissionItemData__sset_WHAT%(v%)
    PermissionItemData__clinit()
    PermissionItemData__sv_WHAT = v
    Return v
    Return 0
End Function
Global PermissionItemData__sv_TYPE% = 0
Function PermissionItemData__sget_TYPE%()
    PermissionItemData__clinit()
    Return PermissionItemData__sv_TYPE
    Return 0
End Function
Function PermissionItemData__sset_TYPE%(v%)
    PermissionItemData__clinit()
    PermissionItemData__sv_TYPE = v
    Return v
    Return 0
End Function
Global PermissionItemData__sv_START_TIME% = 0
Function PermissionItemData__sget_START_TIME%()
    PermissionItemData__clinit()
    Return PermissionItemData__sv_START_TIME
    Return 0
End Function
Function PermissionItemData__sset_START_TIME%(v%)
    PermissionItemData__clinit()
    PermissionItemData__sv_START_TIME = v
    Return v
    Return 0
End Function
Global PermissionItemData__sv_END_TIME% = 0
Function PermissionItemData__sget_END_TIME%()
    PermissionItemData__clinit()
    Return PermissionItemData__sv_END_TIME
    Return 0
End Function
Function PermissionItemData__sset_END_TIME%(v%)
    PermissionItemData__clinit()
    PermissionItemData__sv_END_TIME = v
    Return v
    Return 0
End Function
Global PermissionItemData__sv_REMOTE_ADDR% = 0
Function PermissionItemData__sget_REMOTE_ADDR%()
    PermissionItemData__clinit()
    Return PermissionItemData__sv_REMOTE_ADDR
    Return 0
End Function
Function PermissionItemData__sset_REMOTE_ADDR%(v%)
    PermissionItemData__clinit()
    PermissionItemData__sv_REMOTE_ADDR = v
    Return v
    Return 0
End Function
Function PermissionItemData__clinit%()
    If (PermissionItemData__sinit <> 0) Then
        Return 0
    EndIf
    PermissionItemData__sinit = 1
    Object__clinit()
    PermissionItemData__sv_WHO = jr_str(jls_e0f2ccdfa4e77631)
    PermissionItemData__sv_WHAT = jr_str(jls_ad89b487651730d2)
    PermissionItemData__sv_TYPE = jr_str(jls_c33b31fb1f074cc7)
    PermissionItemData__sv_START_TIME = jr_str(jls_9cce337216621656)
    PermissionItemData__sv_END_TIME = jr_str(jls_0f9191645c3f6e1b)
    PermissionItemData__sv_REMOTE_ADDR = jr_str(jls_93be1b0413da14c2)
    Return 0
    Return 0
End Function
Function PermissionItemData__initFields%(this%)
    Return 0
    Return 0
End Function
Function PermissionItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PermissionItemData__initFields(this)
    Return 0
End Function
Function PermissionItemData__new_0%()
    Local this%
    PermissionItemData__clinit()
    this = jnew(jcid_PermissionItemData, jsize_PermissionItemData)
    PermissionItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0f9191645c3f6e1b "PERMISSIONSITEM_END_TIME"
; jstr jls_93be1b0413da14c2 "PERMISSIONSITEM_REMOTE_ADDR"
; jstr jls_9cce337216621656 "PERMISSIONSITEM_START_TIME"
; jstr jls_ad89b487651730d2 "PERMISSIONSITEM_WHAT"
; jstr jls_c33b31fb1f074cc7 "PERMISSIONSITEM_TYPE"
; jstr jls_e0f2ccdfa4e77631 "PERMISSIONSITEM_WHO"

