; jpackage org.allbinary.business.advertisement
; jclass BottomLimiter extends Object
; jfield BottomLimiter bottom deltaY lower higher
Global BottomLimiter__sinit% = 0
Global BottomLimiter__sv_instance% = 0
Function BottomLimiter__sget_instance%()
    BottomLimiter__clinit()
    Return BottomLimiter__sv_instance
    Return 0
End Function
Function BottomLimiter__sset_instance%(v%)
    BottomLimiter__clinit()
    BottomLimiter__sv_instance = v
    Return v
    Return 0
End Function
Function BottomLimiter__clinit%()
    If (BottomLimiter__sinit <> 0) Then
        Return 0
    EndIf
    BottomLimiter__sinit = 1
    Object__clinit()
    BottomLimiter__sv_instance = BottomLimiter__new_0()
    Return 0
    Return 0
End Function
Function BottomLimiter__initFields%(this%)
    Return 0
    Return 0
End Function
Function BottomLimiter__s_getInstance_0%()
    BottomLimiter__clinit()
    Return BottomLimiter__sget_instance()
    Return 0
    Return 0
End Function
Function BottomLimiter__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BottomLimiter__initFields(this)
    Return 0
    Return 0
End Function
Function BottomLimiter__new_0%()
    Local this%
    BottomLimiter__clinit()
    this = jnew(jcid_BottomLimiter, jsize_BottomLimiter)
    BottomLimiter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BottomLimiter__m_init_2__pII%(this%, p_lower%, p_higher%)
    Local l_lower%, l_higher%
    l_lower = p_lower
    l_higher = p_higher
    BottomLimiter__uset_lower(this, l_lower)
    BottomLimiter__uset_higher(this, l_higher)
    Return 0
    Return 0
End Function
Function BottomLimiter__m_update_0%(this%)
    Local l_displayInfo%, l_gameAdState%
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameAdState = jm_getCurrentInstance_0(GameAdStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isShowingAt_0(l_gameAdState) <> 0) Then
        BottomLimiter__uset_deltaY(this, BottomLimiter__uget_higher(this))
    Else
        BottomLimiter__uset_deltaY(this, BottomLimiter__uget_lower(this))
    EndIf
    BottomLimiter__uset_bottom(this, (jm_getLastHeight_0(l_displayInfo) - BottomLimiter__uget_deltaY(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomLimiter__m_getDeltaY_0%(this%)
    Return BottomLimiter__uget_deltaY(this)
    Return 0
    Return 0
End Function
Function BottomLimiter__m_getBottom_0%(this%)
    Return BottomLimiter__uget_bottom(this)
    Return 0
    Return 0
End Function

