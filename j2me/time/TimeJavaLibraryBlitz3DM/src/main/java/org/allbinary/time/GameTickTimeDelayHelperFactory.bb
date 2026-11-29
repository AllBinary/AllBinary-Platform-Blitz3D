; jpackage org.allbinary.time
; jclass GameTickTimeDelayHelperFactory extends Object
Global GameTickTimeDelayHelperFactory__sinit% = 0
Global GameTickTimeDelayHelperFactory__sv_instance% = 0
Function GameTickTimeDelayHelperFactory__sget_instance%()
    GameTickTimeDelayHelperFactory__clinit()
    Return GameTickTimeDelayHelperFactory__sv_instance
    Return 0
End Function
Function GameTickTimeDelayHelperFactory__sset_instance%(v%)
    GameTickTimeDelayHelperFactory__clinit()
    GameTickTimeDelayHelperFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameTickTimeDelayHelperFactory__clinit%()
    If (GameTickTimeDelayHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameTickTimeDelayHelperFactory__sinit = 1
    Object__clinit()
    GameTickTimeDelayHelperFactory__sv_instance = GameTickTimeDelayHelper__new_1(($FFFFFFFF))
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelperFactory__s_getInstance_0%()
    GameTickTimeDelayHelperFactory__clinit()
    Return GameTickTimeDelayHelperFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickTimeDelayHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelperFactory__new_0%()
    Local this%
    GameTickTimeDelayHelperFactory__clinit()
    this = jnew(jcid_GameTickTimeDelayHelperFactory, jsize_GameTickTimeDelayHelperFactory)
    GameTickTimeDelayHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

