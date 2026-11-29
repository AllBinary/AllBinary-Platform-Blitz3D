; jpackage org.allbinary.input.motion.button
; jclass TouchButtonStrafeRightResource extends TouchButtonResource
Global TouchButtonStrafeRightResource__sinit% = 0
Global TouchButtonStrafeRightResource__sv_instance% = 0
Function TouchButtonStrafeRightResource__sget_instance%()
    TouchButtonStrafeRightResource__clinit()
    Return TouchButtonStrafeRightResource__sv_instance
    Return 0
End Function
Function TouchButtonStrafeRightResource__sset_instance%(v%)
    TouchButtonStrafeRightResource__clinit()
    TouchButtonStrafeRightResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonStrafeRightResource__clinit%()
    If (TouchButtonStrafeRightResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonStrafeRightResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonStrafeRightResource__sv_instance = TouchButtonStrafeRightResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonStrafeRightResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonStrafeRightResource__s_getInstance_0%()
    TouchButtonStrafeRightResource__clinit()
    Return TouchButtonStrafeRightResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonStrafeRightResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_fe3a426e3a551f54), jr_str(jls_7c4cfd6dcb566223))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonStrafeRightResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonStrafeRightResource__new_0%()
    Local this%
    TouchButtonStrafeRightResource__clinit()
    this = jnew(jcid_TouchButtonStrafeRightResource, jsize_TouchButtonStrafeRightResource)
    TouchButtonStrafeRightResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_7c4cfd6dcb566223 "/touch_button_strafe_right_arrow_hint_64_by_64.png"
; jstr jls_fe3a426e3a551f54 "/touch_button_strafe_right_arrow_64_by_64.png"

