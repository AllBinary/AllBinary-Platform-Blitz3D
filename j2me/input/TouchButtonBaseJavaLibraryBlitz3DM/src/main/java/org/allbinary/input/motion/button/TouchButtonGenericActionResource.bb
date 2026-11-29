; jpackage org.allbinary.input.motion.button
; jclass TouchButtonGenericActionResource extends TouchButtonResource
Global TouchButtonGenericActionResource__sinit% = 0
Global TouchButtonGenericActionResource__sv_instance% = 0
Function TouchButtonGenericActionResource__sget_instance%()
    TouchButtonGenericActionResource__clinit()
    Return TouchButtonGenericActionResource__sv_instance
    Return 0
End Function
Function TouchButtonGenericActionResource__sset_instance%(v%)
    TouchButtonGenericActionResource__clinit()
    TouchButtonGenericActionResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonGenericActionResource__clinit%()
    If (TouchButtonGenericActionResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonGenericActionResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonGenericActionResource__sv_instance = TouchButtonGenericActionResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonGenericActionResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonGenericActionResource__s_getInstance_0%()
    TouchButtonGenericActionResource__clinit()
    Return TouchButtonGenericActionResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonGenericActionResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_02ad661290d725b9), jr_str(jls_062dcc6c84229d13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonGenericActionResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonGenericActionResource__new_0%()
    Local this%
    TouchButtonGenericActionResource__clinit()
    this = jnew(jcid_TouchButtonGenericActionResource, jsize_TouchButtonGenericActionResource)
    TouchButtonGenericActionResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_02ad661290d725b9 "/touch_button_generic_action_64_by_64.png"
; jstr jls_062dcc6c84229d13 "/touch_button_generic_action_hint_64_by_64.png"

