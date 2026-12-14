; jpackage org.allbinary.game.layer.hud.basic
; jclass PositionWidget extends BasicHud
; jfield PositionWidget position positionString
Global PositionWidget__sinit% = 0
Function PositionWidget__clinit%()
    If (PositionWidget__sinit <> 0) Then
        Return 0
    EndIf
    PositionWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function PositionWidget__initFields%(this%)
    PositionWidget__uset_positionString(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PositionWidget__init_4%(this%, p_position%, p_location%, p_direction%, p_basicColor%)
    Local l_position%, l_location%, l_direction%, l_basicColor%
    l_position = p_position
    l_location = p_location
    l_direction = p_direction
    l_basicColor = p_basicColor
    BasicHud__init_4(this, l_location, l_direction, 2, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionWidget__initFields(this)
    PositionWidget__uset_updateMaxHeight(this, 10)
    PositionWidget__uset_updateMaxWidth(this, 40)
    Return 0
    Return 0
End Function
Function PositionWidget__new_4%(p_position%, p_location%, p_direction%, p_basicColor%)
    Local this%
    PositionWidget__clinit()
    this = jnew(jcid_PositionWidget, jsize_PositionWidget)
    PositionWidget__init_4(this, p_position, p_location, p_direction, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PositionWidget__m_get_0%(this%)
    Return PositionWidget__uget_position(this)
    Return 0
    Return 0
End Function
Function PositionWidget__m_set_1__pI%(this%, p_position%)
    Local l_position%
    l_position = p_position
    PositionWidget__uset_position(this, l_position)
    PositionWidget__uset_positionString(this, PositionWidget__s_toString_1__hI(jm_get_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PositionWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BasicHud__m_paintString_2__hOS__xGraphics_String(this, l_graphics, PositionWidget__uget_positionString(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PositionWidget__s_toString_1__pI%(p_position%)
    Local l_position%, l_stringBuffer%
    PositionWidget__clinit()
    l_position = p_position
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_strOfLong(l_position))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_position = 1) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_627fcdb6cc9a5e16))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_position = 2) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a69913f66f2cfd4b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_position = 3) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_eeec033a2c4d56d7))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1fdc0f893412ce55))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_1fdc0f893412ce55 "th"
; jstr jls_627fcdb6cc9a5e16 "st"
; jstr jls_a69913f66f2cfd4b "nd"
; jstr jls_eeec033a2c4d56d7 "rd"

