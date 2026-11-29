; jpackage org.allbinary.input.motion.button
; jclass TouchButtonTurnRightResource extends TouchButtonResource
Global TouchButtonTurnRightResource__sinit% = 0
Global TouchButtonTurnRightResource__sv_instance% = 0
Function TouchButtonTurnRightResource__sget_instance%()
    TouchButtonTurnRightResource__clinit()
    Return TouchButtonTurnRightResource__sv_instance
    Return 0
End Function
Function TouchButtonTurnRightResource__sset_instance%(v%)
    TouchButtonTurnRightResource__clinit()
    TouchButtonTurnRightResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonTurnRightResource__clinit%()
    If (TouchButtonTurnRightResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonTurnRightResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonTurnRightResource__sv_instance = TouchButtonTurnRightResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonTurnRightResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonTurnRightResource__s_getInstance_0%()
    TouchButtonTurnRightResource__clinit()
    Return TouchButtonTurnRightResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonTurnRightResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_d648a420952b0373), jr_str(jls_cddb291082eb3c06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonTurnRightResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonTurnRightResource__new_0%()
    Local this%
    TouchButtonTurnRightResource__clinit()
    this = jnew(jcid_TouchButtonTurnRightResource, jsize_TouchButtonTurnRightResource)
    TouchButtonTurnRightResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_cddb291082eb3c06 "/touch_button_turn_right_arrow_hint_64_by_64.png"
; jstr jls_d648a420952b0373 "/touch_button_turn_right_arrow_64_by_64.png"

