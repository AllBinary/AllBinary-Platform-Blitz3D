; jpackage org.allbinary.input.motion.button
; jclass TouchButtonFireResource extends TouchButtonResource
Global TouchButtonFireResource__sinit% = 0
Global TouchButtonFireResource__sv_instance% = 0
Function TouchButtonFireResource__sget_instance%()
    TouchButtonFireResource__clinit()
    Return TouchButtonFireResource__sv_instance
    Return 0
End Function
Function TouchButtonFireResource__sset_instance%(v%)
    TouchButtonFireResource__clinit()
    TouchButtonFireResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonFireResource__clinit%()
    If (TouchButtonFireResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonFireResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonFireResource__sv_instance = TouchButtonFireResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonFireResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonFireResource__s_getInstance_0%()
    TouchButtonFireResource__clinit()
    Return TouchButtonFireResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonFireResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_8c64bfd128cf3811), jr_str(jls_cc07c7ebc21750db))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonFireResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonFireResource__new_0%()
    Local this%
    TouchButtonFireResource__clinit()
    this = jnew(jcid_TouchButtonFireResource, jsize_TouchButtonFireResource)
    TouchButtonFireResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8c64bfd128cf3811 "/touch_button_fire_64_by_64.png"
; jstr jls_cc07c7ebc21750db "/touch_button_fire_hint_64_by_64.png"

