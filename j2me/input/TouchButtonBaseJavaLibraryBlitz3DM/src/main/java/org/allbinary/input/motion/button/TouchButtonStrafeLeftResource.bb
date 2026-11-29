; jpackage org.allbinary.input.motion.button
; jclass TouchButtonStrafeLeftResource extends TouchButtonResource
Global TouchButtonStrafeLeftResource__sinit% = 0
Global TouchButtonStrafeLeftResource__sv_instance% = 0
Function TouchButtonStrafeLeftResource__sget_instance%()
    TouchButtonStrafeLeftResource__clinit()
    Return TouchButtonStrafeLeftResource__sv_instance
    Return 0
End Function
Function TouchButtonStrafeLeftResource__sset_instance%(v%)
    TouchButtonStrafeLeftResource__clinit()
    TouchButtonStrafeLeftResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonStrafeLeftResource__clinit%()
    If (TouchButtonStrafeLeftResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonStrafeLeftResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonStrafeLeftResource__sv_instance = TouchButtonStrafeLeftResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonStrafeLeftResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonStrafeLeftResource__s_getInstance_0%()
    TouchButtonStrafeLeftResource__clinit()
    Return TouchButtonStrafeLeftResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonStrafeLeftResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_f6a61e04128e8dcb), jr_str(jls_0488dc4599377121))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonStrafeLeftResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonStrafeLeftResource__new_0%()
    Local this%
    TouchButtonStrafeLeftResource__clinit()
    this = jnew(jcid_TouchButtonStrafeLeftResource, jsize_TouchButtonStrafeLeftResource)
    TouchButtonStrafeLeftResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0488dc4599377121 "/touch_button_strafe_left_arrow_hint_64_by_64.png"
; jstr jls_f6a61e04128e8dcb "/touch_button_strafe_left_arrow_64_by_64.png"

