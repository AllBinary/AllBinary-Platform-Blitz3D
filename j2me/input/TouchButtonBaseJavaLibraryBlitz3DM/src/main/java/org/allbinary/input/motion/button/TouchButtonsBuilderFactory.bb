; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsBuilderFactory extends Object
Global TouchButtonsBuilderFactory__sinit% = 0
Global TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY% = 0
Function TouchButtonsBuilderFactory__sget_NO_TOUCH_BUTTON_BUILDER_FACTORY%()
    TouchButtonsBuilderFactory__clinit()
    Return TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY
    Return 0
End Function
Function TouchButtonsBuilderFactory__sset_NO_TOUCH_BUTTON_BUILDER_FACTORY%(v%)
    TouchButtonsBuilderFactory__clinit()
    TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY = v
    Return v
    Return 0
End Function
Function TouchButtonsBuilderFactory__clinit%()
    If (TouchButtonsBuilderFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsBuilderFactory__sinit = 1
    Object__clinit()
    TouchButtonsBuilderFactory__sv_NO_TOUCH_BUTTON_BUILDER_FACTORY = TouchButtonsBuilderFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonsBuilderFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonsBuilderFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchButtonsBuilderFactory__initFields(this)
    Return 0
End Function
Function TouchButtonsBuilderFactory__new_0%()
    Local this%
    TouchButtonsBuilderFactory__clinit()
    this = jnew(jcid_TouchButtonsBuilderFactory, jsize_TouchButtonsBuilderFactory)
    TouchButtonsBuilderFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsBuilderFactory__m_getInstance_0%(this%)
    Return NoButtonsTouchInputFactory__s_getInstance_0()
    Return 0
    Return 0
End Function

