; jpackage org.allbinary.game.layer.hud.basic
; jclass LapWidget extends BasicHud
; jfield LapWidget LAP_STR OF_STR string
Global LapWidget__sinit% = 0
Function LapWidget__clinit%()
    If (LapWidget__sinit <> 0) Then
        Return 0
    EndIf
    LapWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function LapWidget__initFields%(this%)
    LapWidget__uset_LAP_STR(this, jr_str(jls_7fcc95aa8b88f17d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LapWidget__uset_OF_STR(this, jr_str(jls_7e7e076a81fa5dc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LapWidget__uset_string(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LapWidget__init_3%(this%, p_location%, p_direction%, p_basicColor%)
    Local l_location%, l_direction%, l_basicColor%
    l_location = p_location
    l_direction = p_direction
    l_basicColor = p_basicColor
    BasicHud__init_4(this, l_location, l_direction, 2, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LapWidget__initFields(this)
    LapWidget__uset_updateMaxHeight(this, 15)
    LapWidget__uset_updateMaxWidth(this, 40)
    Return 0
    Return 0
End Function
Function LapWidget__new_3%(p_location%, p_direction%, p_basicColor%)
    Local this%
    LapWidget__clinit()
    this = jnew(jcid_LapWidget, jsize_LapWidget)
    LapWidget__init_3(this, p_location, p_direction, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LapWidget__m_update_1__pO%(this%, p_lapInfo%)
    Local l_lapInfo%, l_stringBuffer%
    l_lapInfo = p_lapInfo
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LapWidget__uget_LAP_STR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getCurrentLap_0(l_lapInfo))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LapWidget__uget_OF_STR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getTotalLaps_0(l_lapInfo))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LapWidget__uset_string(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LapWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    BasicHud__m_paintString_2__hOS__xGraphics_String(this, l_graphics, LapWidget__uget_string(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7e7e076a81fa5dc6 " of "
; jstr jls_7fcc95aa8b88f17d "Lap "

