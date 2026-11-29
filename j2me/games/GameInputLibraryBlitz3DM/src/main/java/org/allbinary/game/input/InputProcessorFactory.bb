; jpackage org.allbinary.game.input
; jclass InputProcessorFactory extends Object
; jfield InputProcessorFactory inputProcessor
Global InputProcessorFactory__sinit% = 0
Global InputProcessorFactory__sv_instance% = 0
Function InputProcessorFactory__sget_instance%()
    InputProcessorFactory__clinit()
    Return InputProcessorFactory__sv_instance
    Return 0
End Function
Function InputProcessorFactory__sset_instance%(v%)
    InputProcessorFactory__clinit()
    InputProcessorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InputProcessorFactory__clinit%()
    If (InputProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputProcessorFactory__sinit = 1
    Object__clinit()
    InputProcessorFactory__sv_instance = InputProcessorFactory__new_0()
    Return 0
    Return 0
End Function
Function InputProcessorFactory__initFields%(this%)
    InputProcessorFactory__uset_inputProcessor(this, InputProcessor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InputProcessorFactory__initFields(this)
    Return 0
End Function
Function InputProcessorFactory__new_0%()
    Local this%
    InputProcessorFactory__clinit()
    this = jnew(jcid_InputProcessorFactory, jsize_InputProcessorFactory)
    InputProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputProcessorFactory__s_getInstance_0%()
    InputProcessorFactory__clinit()
    Return InputProcessorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InputProcessorFactory__m_getInputProcessor_0%(this%)
    Return InputProcessorFactory__uget_inputProcessor(this)
    Return 0
    Return 0
End Function

