; jpackage org.allbinary.input.motion.button
; jclass TouchButtonDownResource extends TouchButtonResource
Global TouchButtonDownResource__sinit% = 0
Global TouchButtonDownResource__sv_instance% = 0
Function TouchButtonDownResource__sget_instance%()
    TouchButtonDownResource__clinit()
    Return TouchButtonDownResource__sv_instance
    Return 0
End Function
Function TouchButtonDownResource__sset_instance%(v%)
    TouchButtonDownResource__clinit()
    TouchButtonDownResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonDownResource__clinit%()
    If (TouchButtonDownResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonDownResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonDownResource__sv_instance = TouchButtonDownResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonDownResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonDownResource__s_getInstance_0%()
    TouchButtonDownResource__clinit()
    Return TouchButtonDownResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonDownResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_875936debd36429b), jr_str(jls_5bda90cbcc08699e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonDownResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonDownResource__new_0%()
    Local this%
    TouchButtonDownResource__clinit()
    this = jnew(jcid_TouchButtonDownResource, jsize_TouchButtonDownResource)
    TouchButtonDownResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_5bda90cbcc08699e "/touch_button_down_arrow_hint_64_by_64.png"
; jstr jls_875936debd36429b "/touch_button_down_arrow_64_by_64.png"

