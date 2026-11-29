; jpackage org.allbinary.game
; jclass NullIntermissionEnableListener extends Object implements IntermissionEnableListenerInterface
Global NullIntermissionEnableListener__sinit% = 0
Global NullIntermissionEnableListener__sv_SINGLETON% = 0
Function NullIntermissionEnableListener__sget_SINGLETON%()
    NullIntermissionEnableListener__clinit()
    Return NullIntermissionEnableListener__sv_SINGLETON
    Return 0
End Function
Function NullIntermissionEnableListener__sset_SINGLETON%(v%)
    NullIntermissionEnableListener__clinit()
    NullIntermissionEnableListener__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullIntermissionEnableListener__clinit%()
    If (NullIntermissionEnableListener__sinit <> 0) Then
        Return 0
    EndIf
    NullIntermissionEnableListener__sinit = 1
    Object__clinit()
    NullIntermissionEnableListener__sv_SINGLETON = NullIntermissionEnableListener__new_0()
    Return 0
    Return 0
End Function
Function NullIntermissionEnableListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullIntermissionEnableListener__s_getInstance_0%()
    NullIntermissionEnableListener__clinit()
    Return NullIntermissionEnableListener__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NullIntermissionEnableListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullIntermissionEnableListener__initFields(this)
    Return 0
    Return 0
End Function
Function NullIntermissionEnableListener__new_0%()
    Local this%
    NullIntermissionEnableListener__clinit()
    this = jnew(jcid_NullIntermissionEnableListener, jsize_NullIntermissionEnableListener)
    NullIntermissionEnableListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullIntermissionEnableListener__m_notifyIntermission_1__pZ%(this%, p_enable%)
    Local l_enable%
    l_enable = p_enable
    Return 0
    Return 0
End Function

