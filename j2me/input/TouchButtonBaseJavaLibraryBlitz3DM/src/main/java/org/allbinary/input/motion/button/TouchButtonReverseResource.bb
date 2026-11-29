; jpackage org.allbinary.input.motion.button
; jclass TouchButtonReverseResource extends TouchButtonResource
Global TouchButtonReverseResource__sinit% = 0
Global TouchButtonReverseResource__sv_instance% = 0
Function TouchButtonReverseResource__sget_instance%()
    TouchButtonReverseResource__clinit()
    Return TouchButtonReverseResource__sv_instance
    Return 0
End Function
Function TouchButtonReverseResource__sset_instance%(v%)
    TouchButtonReverseResource__clinit()
    TouchButtonReverseResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonReverseResource__clinit%()
    If (TouchButtonReverseResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonReverseResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonReverseResource__sv_instance = TouchButtonReverseResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonReverseResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonReverseResource__s_getInstance_0%()
    TouchButtonReverseResource__clinit()
    Return TouchButtonReverseResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonReverseResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_0dc7f5376f56e679), jr_str(jls_ba826c093d2d9123))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonReverseResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonReverseResource__new_0%()
    Local this%
    TouchButtonReverseResource__clinit()
    this = jnew(jcid_TouchButtonReverseResource, jsize_TouchButtonReverseResource)
    TouchButtonReverseResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0dc7f5376f56e679 "/touch_button_reverse_64_by_64.png"
; jstr jls_ba826c093d2d9123 "/touch_button_reverse_hint_64_by_64.png"

