; jpackage org.allbinary.game.ag.layer.hud.basic.time
; jclass HudTimer extends Object
; jfield HudTimer startTime hundredthTime maxTime modifier hundrethsString totalDigits primitiveLongUtil MAX gameTickTimeDelayHelper
Global HudTimer__sinit% = 0
Function HudTimer__clinit%()
    If (HudTimer__sinit <> 0) Then
        Return 0
    EndIf
    HudTimer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HudTimer__initFields%(this%)
    Local jt_0%, jt_1%
    HudTimer__uset_startTime(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudTimer__uset_hundrethsString(this, jgetf_ZERO(PrimitiveLongSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudTimer__uset_totalDigits(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(3)
    jr_aput(jt_0, 0, 76)
    jr_aput(jt_0, 1, 79)
    jr_aput(jt_0, 2, 76)
    HudTimer__uset_MAX(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudTimer__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HudTimer__init_1%(this%, p_maxTime%)
    Local l_maxTime%
    l_maxTime = p_maxTime
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudTimer__initFields(this)
    HudTimer__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(l_maxTime))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudTimer__uset_maxTime(this, l_maxTime)
    Return 0
    Return 0
End Function
Function HudTimer__new_1%(p_maxTime%)
    Local this%
    HudTimer__clinit()
    this = jnew(jcid_HudTimer, jsize_HudTimer)
    HudTimer__init_1(this, p_maxTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HudTimer__m_start_0%(this%)
    HudTimer__uset_hundredthTime(this, 0)
    HudTimer__uset_startTime(this, jgetf_startTime(HudTimer__uget_gameTickTimeDelayHelper(this)))
    Return 0
    Return 0
End Function
Function HudTimer__m_get_0%(this%)
    Return HudTimer__uget_hundredthTime(this)
    Return 0
    Return 0
End Function
Function HudTimer__m_update_0%(this%)
    Local l_lastLowerTime%, l_currentTime%
    l_lastLowerTime = HudTimer__uget_hundredthTime(this)
    l_currentTime = ((((HudTimer__uget_modifier(this) + jgetf_startTime(HudTimer__uget_gameTickTimeDelayHelper(this)))) - HudTimer__uget_startTime(this)))
    If (l_currentTime < 0) Then
        l_currentTime = 0
    EndIf
    HudTimer__uset_hundredthTime(this, jldiv(l_currentTime, 100))
    If (HudTimer__uget_hundredthTime(this) >= HudTimer__uget_maxTime(this)) Then
        If (HudTimer__uget_startTime(this) > 0) Then
            HudTimer__uset_hundrethsString(this, HudTimer__uget_MAX(this))
        EndIf
    ElseIf (l_lastLowerTime <> HudTimer__uget_hundredthTime(this)) Then
        HudTimer__uset_hundrethsString(this, jm_getCharArray_1__hI(HudTimer__uget_primitiveLongUtil(this), HudTimer__uget_hundredthTime(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        HudTimer__uset_totalDigits(this, jm_getCurrentTotalDigits_0(HudTimer__uget_primitiveLongUtil(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HudTimer__m_reduce_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    HudTimer__uset_modifier(this, (HudTimer__uget_modifier(this) - l_value))
    Return 0
    Return 0
End Function
Function HudTimer__m_add_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    HudTimer__uset_modifier(this, (HudTimer__uget_modifier(this) + l_value))
    Return 0
    Return 0
End Function
Function HudTimer__m_getTimeChars_0%(this%)
    Return HudTimer__uget_hundrethsString(this)
    Return 0
    Return 0
End Function
Function HudTimer__m_getCurrentTotalDigits_0%(this%)
    Return HudTimer__uget_totalDigits(this)
    Return 0
    Return 0
End Function

