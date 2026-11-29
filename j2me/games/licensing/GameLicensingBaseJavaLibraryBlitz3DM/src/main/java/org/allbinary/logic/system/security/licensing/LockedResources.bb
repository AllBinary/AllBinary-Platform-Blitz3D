; jpackage org.allbinary.logic.system.security.licensing
; jclass LockedResources extends Object
; jfield LockedResources LOCKED_DEMO_GAME_FEATURE_RESOURCE
Global LockedResources__sinit% = 0
Global LockedResources__sv_instance% = 0
Function LockedResources__sget_instance%()
    LockedResources__clinit()
    Return LockedResources__sv_instance
    Return 0
End Function
Function LockedResources__sset_instance%(v%)
    LockedResources__clinit()
    LockedResources__sv_instance = v
    Return v
    Return 0
End Function
Function LockedResources__clinit%()
    If (LockedResources__sinit <> 0) Then
        Return 0
    EndIf
    LockedResources__sinit = 1
    Object__clinit()
    LockedResources__sv_instance = LockedResources__new_0()
    Return 0
    Return 0
End Function
Function LockedResources__initFields%(this%)
    LockedResources__uset_LOCKED_DEMO_GAME_FEATURE_RESOURCE(this, jr_str(jls_24df70d2a2e2b2d0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LockedResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LockedResources__initFields(this)
    Return 0
End Function
Function LockedResources__new_0%()
    Local this%
    LockedResources__clinit()
    this = jnew(jcid_LockedResources, jsize_LockedResources)
    LockedResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockedResources__s_getInstance_0%()
    LockedResources__clinit()
    Return LockedResources__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_24df70d2a2e2b2d0 "/locked_demo_game_feature_64_by_64.png"

