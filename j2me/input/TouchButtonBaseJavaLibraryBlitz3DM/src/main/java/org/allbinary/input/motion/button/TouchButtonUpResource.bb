; jpackage org.allbinary.input.motion.button
; jclass TouchButtonUpResource extends TouchButtonResource
Global TouchButtonUpResource__sinit% = 0
Global TouchButtonUpResource__sv_instance% = 0
Function TouchButtonUpResource__sget_instance%()
    TouchButtonUpResource__clinit()
    Return TouchButtonUpResource__sv_instance
    Return 0
End Function
Function TouchButtonUpResource__sset_instance%(v%)
    TouchButtonUpResource__clinit()
    TouchButtonUpResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonUpResource__clinit%()
    If (TouchButtonUpResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonUpResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonUpResource__sv_instance = TouchButtonUpResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonUpResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonUpResource__s_getInstance_0%()
    TouchButtonUpResource__clinit()
    Return TouchButtonUpResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonUpResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_80d31bd9b4a39b43), jr_str(jls_cf0bc661385b4a5c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonUpResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonUpResource__new_0%()
    Local this%
    TouchButtonUpResource__clinit()
    this = jnew(jcid_TouchButtonUpResource, jsize_TouchButtonUpResource)
    TouchButtonUpResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_80d31bd9b4a39b43 "/touch_button_up_arrow_64_by_64.png"
; jstr jls_cf0bc661385b4a5c "/touch_button_up_arrow_hint_64_by_64.png"

