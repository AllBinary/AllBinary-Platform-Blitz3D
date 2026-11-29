; jpackage org.allbinary.game.input.mapping.event
; jclass InputMappingEvent extends AllBinaryEventObject
; jfield InputMappingEvent inputToGameKeyMapping
Global InputMappingEvent__sinit% = 0
Function InputMappingEvent__clinit%()
    If (InputMappingEvent__sinit <> 0) Then
        Return 0
    EndIf
    InputMappingEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function InputMappingEvent__initFields%(this%)
    InputMappingEvent__uset_inputToGameKeyMapping(this, InputToGameKeyMapping__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputMappingEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingEvent__initFields(this)
    Return 0
    Return 0
End Function
Function InputMappingEvent__new_1%(p_anyType%)
    Local this%
    InputMappingEvent__clinit()
    this = jnew(jcid_InputMappingEvent, jsize_InputMappingEvent)
    InputMappingEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputMappingEvent__m_setInputToGameKeyMapping_1__pO%(this%, p_inputToGameKeyMapping%)
    Local l_inputToGameKeyMapping%
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    InputMappingEvent__uset_inputToGameKeyMapping(this, l_inputToGameKeyMapping)
    Return 0
    Return 0
End Function
Function InputMappingEvent__m_getInputToGameKeyMapping_0%(this%)
    Return InputMappingEvent__uget_inputToGameKeyMapping(this)
    Return 0
    Return 0
End Function

