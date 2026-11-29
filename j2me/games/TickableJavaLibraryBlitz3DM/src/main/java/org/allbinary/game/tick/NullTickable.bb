; jpackage org.allbinary.game.tick
; jclass NullTickable extends Object implements TickableInterface
; jfield NullTickable NAME
Global NullTickable__sinit% = 0
Global NullTickable__sv_SINGLETON% = 0
Function NullTickable__sget_SINGLETON%()
    NullTickable__clinit()
    Return NullTickable__sv_SINGLETON
    Return 0
End Function
Function NullTickable__sset_SINGLETON%(v%)
    NullTickable__clinit()
    NullTickable__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullTickable__clinit%()
    If (NullTickable__sinit <> 0) Then
        Return 0
    EndIf
    NullTickable__sinit = 1
    Object__clinit()
    NullTickable__sv_SINGLETON = NullTickable__new_0()
    Return 0
    Return 0
End Function
Function NullTickable__initFields%(this%)
    NullTickable__uset_NAME(this, jr_str(jls_27e3a016e8b01342))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullTickable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullTickable__initFields(this)
    Return 0
End Function
Function NullTickable__new_0%()
    Local this%
    NullTickable__clinit()
    this = jnew(jcid_NullTickable, jsize_NullTickable)
    NullTickable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullTickable__s_getInstance_0%()
    NullTickable__clinit()
    Return NullTickable__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NullTickable__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Return 0
    Return 0
End Function
Function NullTickable__m_getName_0%(this%)
    Return NullTickable__uget_NAME(this)
    Return 0
    Return 0
End Function
; jstr jls_27e3a016e8b01342 "NulLTickable"

