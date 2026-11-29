; jpackage org.allbinary.game.input.resource
; jclass TouchButtonDowngradeResource extends TouchButtonResource
Global TouchButtonDowngradeResource__sinit% = 0
Global TouchButtonDowngradeResource__sv_instance% = 0
Function TouchButtonDowngradeResource__sget_instance%()
    TouchButtonDowngradeResource__clinit()
    Return TouchButtonDowngradeResource__sv_instance
    Return 0
End Function
Function TouchButtonDowngradeResource__sset_instance%(v%)
    TouchButtonDowngradeResource__clinit()
    TouchButtonDowngradeResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonDowngradeResource__clinit%()
    If (TouchButtonDowngradeResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonDowngradeResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonDowngradeResource__sv_instance = TouchButtonDowngradeResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonDowngradeResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonDowngradeResource__s_getInstance_0%()
    TouchButtonDowngradeResource__clinit()
    Return TouchButtonDowngradeResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonDowngradeResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_eb3da19591d2580e), jr_str(jls_f66f3a9f78fe8b0b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonDowngradeResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonDowngradeResource__new_0%()
    Local this%
    TouchButtonDowngradeResource__clinit()
    this = jnew(jcid_TouchButtonDowngradeResource, jsize_TouchButtonDowngradeResource)
    TouchButtonDowngradeResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_eb3da19591d2580e "/touch_button_downgrade_64_by_64.png"
; jstr jls_f66f3a9f78fe8b0b "/touch_button_downgrade_hint_64_by_64.png"

