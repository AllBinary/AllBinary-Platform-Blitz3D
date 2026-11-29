; jpackage org.allbinary.game.configuration.feature
; jclass TouchFeatureFactory extends Object
; jfield TouchFeatureFactory TOUCH_ENABLED SHOW_SCREEN_BUTTONS AUTO_HIDE_SHOW_SCREEN_BUTTONS HIDE_SCREEN_BUTTONS
Global TouchFeatureFactory__sinit% = 0
Global TouchFeatureFactory__sv_instance% = 0
Function TouchFeatureFactory__sget_instance%()
    TouchFeatureFactory__clinit()
    Return TouchFeatureFactory__sv_instance
    Return 0
End Function
Function TouchFeatureFactory__sset_instance%(v%)
    TouchFeatureFactory__clinit()
    TouchFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TouchFeatureFactory__clinit%()
    If (TouchFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchFeatureFactory__sinit = 1
    Object__clinit()
    TouchFeatureFactory__sv_instance = TouchFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchFeatureFactory__initFields%(this%)
    TouchFeatureFactory__uset_TOUCH_ENABLED(this, TouchFeature__new_1(jr_str(jls_26eac7ba8c9beecb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchFeatureFactory__uset_SHOW_SCREEN_BUTTONS(this, TouchFeature__new_1(jr_str(jls_498f79c4c5bbde77)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchFeatureFactory__uset_AUTO_HIDE_SHOW_SCREEN_BUTTONS(this, TouchFeature__new_1(jr_str(jls_8c0fa0be5c7ad706)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchFeatureFactory__uset_HIDE_SCREEN_BUTTONS(this, TouchFeature__new_1(jr_str(jls_62a5e490880a92ee)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchFeatureFactory__s_getInstance_0%()
    TouchFeatureFactory__clinit()
    Return TouchFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TouchFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchFeatureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TouchFeatureFactory__new_0%()
    Local this%
    TouchFeatureFactory__clinit()
    this = jnew(jcid_TouchFeatureFactory, jsize_TouchFeatureFactory)
    TouchFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_26eac7ba8c9beecb "Touch Enabled"
; jstr jls_498f79c4c5bbde77 "Show"
; jstr jls_62a5e490880a92ee "Hide"
; jstr jls_8c0fa0be5c7ad706 "Auto Hide (One Level)"

