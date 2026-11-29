; jpackage org.allbinary.game.input.resource
; jclass TouchButtonUpgradeResource extends TouchButtonResource
Global TouchButtonUpgradeResource__sinit% = 0
Global TouchButtonUpgradeResource__sv_instance% = 0
Function TouchButtonUpgradeResource__sget_instance%()
    TouchButtonUpgradeResource__clinit()
    Return TouchButtonUpgradeResource__sv_instance
    Return 0
End Function
Function TouchButtonUpgradeResource__sset_instance%(v%)
    TouchButtonUpgradeResource__clinit()
    TouchButtonUpgradeResource__sv_instance = v
    Return v
    Return 0
End Function
Function TouchButtonUpgradeResource__clinit%()
    If (TouchButtonUpgradeResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonUpgradeResource__sinit = 1
    TouchButtonResource__clinit()
    TouchButtonUpgradeResource__sv_instance = TouchButtonUpgradeResource__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonUpgradeResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonUpgradeResource__s_getInstance_0%()
    TouchButtonUpgradeResource__clinit()
    Return TouchButtonUpgradeResource__sget_instance()
    Return 0
    Return 0
End Function
Function TouchButtonUpgradeResource__init_0%(this%)
    TouchButtonResource__init_2(this, jr_str(jls_8a8a262148cc29fb), jr_str(jls_82e56b6339bed158))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonUpgradeResource__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonUpgradeResource__new_0%()
    Local this%
    TouchButtonUpgradeResource__clinit()
    this = jnew(jcid_TouchButtonUpgradeResource, jsize_TouchButtonUpgradeResource)
    TouchButtonUpgradeResource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_82e56b6339bed158 "/touch_button_upgrade_hint_64_by_64.png"
; jstr jls_8a8a262148cc29fb "/touch_button_upgrade_64_by_64.png"

