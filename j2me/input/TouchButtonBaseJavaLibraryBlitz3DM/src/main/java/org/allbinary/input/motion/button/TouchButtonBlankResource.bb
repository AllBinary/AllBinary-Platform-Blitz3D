; jpackage org.allbinary.input.motion.button
; jclass TouchButtonBlankResource extends TouchButtonResource
Global TouchButtonBlankResource__sinit% = 0
Global TouchButtonBlankResource__sv_instance% = 0
Function TouchButtonBlankResource__sget_instance%()
    TouchButtonBlankResource__clinit()
    Return TouchButtonBlankResource__sv_instance
    Return 0
End Function
Function TouchButtonBlankResource__sset_instance%(v%)
    TouchButtonBlankResource__clinit()
    TouchButtonBlankResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonBlankResource__clinit%()
    If (TouchButtonBlankResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonBlankResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonBlankResource__sv_instance = TouchButtonBlankResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonBlankResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonBlankResource__s_getInstance_0%()
    TouchButtonBlankResource__clinit()
    Return TouchButtonBlankResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonBlankResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_c272da6cef596de7), jr_str(jls_df5cb6334cc6878e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonBlankResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonBlankResource__new_0%()
    Local this%
    TouchButtonBlankResource__clinit()
    this = jnew(jcid_TouchButtonBlankResource, jsize_TouchButtonBlankResource)
    TouchButtonBlankResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c272da6cef596de7 "/touch_button_64_by_64.png"
; jstr jls_df5cb6334cc6878e "/touch_button_hint_64_by_64.png"

