; jpackage org.allbinary.input.motion.button
; jclass TouchButtonTurnLeftResource extends TouchButtonResource
Global TouchButtonTurnLeftResource__sinit% = 0
Global TouchButtonTurnLeftResource__sv_instance% = 0
Function TouchButtonTurnLeftResource__sget_instance%()
    TouchButtonTurnLeftResource__clinit()
    Return TouchButtonTurnLeftResource__sv_instance
    Return 0
End Function
Function TouchButtonTurnLeftResource__sset_instance%(v%)
    TouchButtonTurnLeftResource__clinit()
    TouchButtonTurnLeftResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonTurnLeftResource__clinit%()
    If (TouchButtonTurnLeftResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonTurnLeftResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonTurnLeftResource__sv_instance = TouchButtonTurnLeftResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonTurnLeftResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonTurnLeftResource__s_getInstance_0%()
    TouchButtonTurnLeftResource__clinit()
    Return TouchButtonTurnLeftResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonTurnLeftResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_99c57abdabef1ad6), jr_str(jls_8f7addfb25891881))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonTurnLeftResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonTurnLeftResource__new_0%()
    Local this%
    TouchButtonTurnLeftResource__clinit()
    this = jnew(jcid_TouchButtonTurnLeftResource, jsize_TouchButtonTurnLeftResource)
    TouchButtonTurnLeftResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8f7addfb25891881 "/touch_button_turn_left_arrow_hint_64_by_64.png"
; jstr jls_99c57abdabef1ad6 "/touch_button_turn_left_arrow_64_by_64.png"

