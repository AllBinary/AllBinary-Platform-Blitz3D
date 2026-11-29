; jpackage org.allbinary.input.motion.button
; jclass TouchButtonStartResource extends TouchButtonResource
Global TouchButtonStartResource__sinit% = 0
Global TouchButtonStartResource__sv_instance% = 0
Function TouchButtonStartResource__sget_instance%()
    TouchButtonStartResource__clinit()
    Return TouchButtonStartResource__sv_instance
    Return 0
End Function
Function TouchButtonStartResource__sset_instance%(v%)
    TouchButtonStartResource__clinit()
    TouchButtonStartResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonStartResource__clinit%()
    If (TouchButtonStartResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonStartResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonStartResource__sv_instance = TouchButtonStartResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonStartResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonStartResource__s_getInstance_0%()
    TouchButtonStartResource__clinit()
    Return TouchButtonStartResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonStartResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_8110e0563b2c8be6), jr_str(jls_5f4df39dc9b0f4b5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonStartResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonStartResource__new_0%()
    Local this%
    TouchButtonStartResource__clinit()
    this = jnew(jcid_TouchButtonStartResource, jsize_TouchButtonStartResource)
    TouchButtonStartResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_5f4df39dc9b0f4b5 "/touch_button_start_hint_64_by_64.png"
; jstr jls_8110e0563b2c8be6 "/touch_button_start_64_by_64.png"

