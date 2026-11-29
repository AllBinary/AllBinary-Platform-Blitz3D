; jpackage org.allbinary.game.input.analog
; jclass AnalogLocationInput extends Object
; jfield AnalogLocationInput playerId customGPoint rz rightTrigger leftTrigger
Global AnalogLocationInput__sinit% = 0
Global AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT% = 0
Function AnalogLocationInput__sget_NULL_ANALOG_LOCATION_INPUT%()
    AnalogLocationInput__clinit()
    Return AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT
    Return 0
End Function
Function AnalogLocationInput__sset_NULL_ANALOG_LOCATION_INPUT%(v%)
    AnalogLocationInput__clinit()
    AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT = v
    Return v
    Return 0
End Function
Function AnalogLocationInput__clinit%()
    If (AnalogLocationInput__sinit <> 0) Then
        Return 0
    EndIf
    AnalogLocationInput__sinit = 1
    Object__clinit()
    AnalogLocationInput__sv_NULL_ANALOG_LOCATION_INPUT = AnalogLocationInput__new_1(($FFFFFFFF))
    Return 0
    Return 0
End Function
Function AnalogLocationInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__init_1%(this%, p_playerId%)
    Local l_playerId%
    l_playerId = p_playerId
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogLocationInput__initFields(this)
    AnalogLocationInput__uset_playerId(this, l_playerId)
    AnalogLocationInput__uset_customGPoint(this, CustomGPoint__new_3(0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnalogLocationInput__new_1%(p_playerId%)
    Local this%
    AnalogLocationInput__clinit()
    this = jnew(jcid_AnalogLocationInput, jsize_AnalogLocationInput)
    AnalogLocationInput__init_1(this, p_playerId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnalogLocationInput__m_getPlayerId_0%(this%)
    Return AnalogLocationInput__uget_playerId(this)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_getCustomGPoint_0%(this%)
    Return AnalogLocationInput__uget_customGPoint(this)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_getRz_0%(this%)
    Return AnalogLocationInput__uget_rz(this)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_setRz_1__pI%(this%, p_rz%)
    Local l_rz%
    l_rz = p_rz
    AnalogLocationInput__uset_rz(this, l_rz)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_getRightTrigger_0%(this%)
    Return AnalogLocationInput__uget_rightTrigger(this)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_setRightTrigger_1__pI%(this%, p_rightTrigger%)
    Local l_rightTrigger%
    l_rightTrigger = p_rightTrigger
    AnalogLocationInput__uset_rightTrigger(this, l_rightTrigger)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_getLeftTrigger_0%(this%)
    Return AnalogLocationInput__uget_leftTrigger(this)
    Return 0
    Return 0
End Function
Function AnalogLocationInput__m_setLeftTrigger_1__pI%(this%, p_leftTrigger%)
    Local l_leftTrigger%
    l_leftTrigger = p_leftTrigger
    AnalogLocationInput__uset_leftTrigger(this, l_leftTrigger)
    Return 0
    Return 0
End Function

