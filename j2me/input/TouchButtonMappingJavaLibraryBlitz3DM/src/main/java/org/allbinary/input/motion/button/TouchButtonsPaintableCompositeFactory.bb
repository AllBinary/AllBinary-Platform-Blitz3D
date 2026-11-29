; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsPaintableCompositeFactory extends Object
Global TouchButtonsPaintableCompositeFactory__sinit% = 0
Function TouchButtonsPaintableCompositeFactory__clinit%()
    If (TouchButtonsPaintableCompositeFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableCompositeFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableCompositeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableCompositeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchButtonsPaintableCompositeFactory__initFields(this)
    Return 0
End Function
Function TouchButtonsPaintableCompositeFactory__new_0%()
    Local this%
    TouchButtonsPaintableCompositeFactory__clinit()
    this = jnew(jcid_TouchButtonsPaintableCompositeFactory, jsize_TouchButtonsPaintableCompositeFactory)
    TouchButtonsPaintableCompositeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsPaintableCompositeFactory__s_getInstance_2__pOO%(p_inputMappingInterface%, p_basicColor%)
    Local l_inputMappingInterface%, l_basicColor%
    TouchButtonsPaintableCompositeFactory__clinit()
    l_inputMappingInterface = p_inputMappingInterface
    l_basicColor = p_basicColor
    Return TouchButtonsPaintableComposite__new_2(l_inputMappingInterface, l_basicColor)
    Return 0
    Return 0
End Function

