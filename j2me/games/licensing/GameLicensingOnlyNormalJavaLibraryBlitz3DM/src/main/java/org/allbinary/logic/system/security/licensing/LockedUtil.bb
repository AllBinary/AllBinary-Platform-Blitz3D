; jpackage org.allbinary.logic.system.security.licensing
; jclass LockedUtil extends Object implements LockedUtilInterface
Global LockedUtil__sinit% = 0
Global LockedUtil__sv_instance% = 0
Function LockedUtil__sget_instance%()
    LockedUtil__clinit()
    Return LockedUtil__sv_instance
    Return 0
End Function
Function LockedUtil__sset_instance%(v%)
    LockedUtil__clinit()
    LockedUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LockedUtil__clinit%()
    If (LockedUtil__sinit <> 0) Then
        Return 0
    EndIf
    LockedUtil__sinit = 1
    Object__clinit()
    LockedUtil__sv_instance = LockedUtil__new_0()
    Return 0
    Return 0
End Function
Function LockedUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LockedUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LockedUtil__initFields(this)
    Return 0
End Function
Function LockedUtil__new_0%()
    Local this%
    LockedUtil__clinit()
    this = jnew(jcid_LockedUtil, jsize_LockedUtil)
    LockedUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockedUtil__s_getInstance_0%()
    LockedUtil__clinit()
    Return LockedUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LockedUtil__m_isLocked_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function LockedUtil__m_isLockedFeature_1__pO%(this%, p_lockableFeatrue%)
    Local l_lockableFeatrue%
    l_lockableFeatrue = p_lockableFeatrue
    Return 0
    Return 0
    Return 0
End Function

