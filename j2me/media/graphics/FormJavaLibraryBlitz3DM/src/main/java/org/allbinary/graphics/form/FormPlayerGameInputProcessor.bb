; jpackage org.allbinary.graphics.form
; jclass FormPlayerGameInputProcessor extends Processor
; jfield FormPlayerGameInputProcessor playerGameInputCompositeInterface
Global FormPlayerGameInputProcessor__sinit% = 0
Function FormPlayerGameInputProcessor__clinit%()
    If (FormPlayerGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    FormPlayerGameInputProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function FormPlayerGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function FormPlayerGameInputProcessor__init_1%(this%, p_playerGameInputCompositeInterface%)
    Local l_playerGameInputCompositeInterface%
    l_playerGameInputCompositeInterface = p_playerGameInputCompositeInterface
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormPlayerGameInputProcessor__initFields(this)
    FormPlayerGameInputProcessor__uset_playerGameInputCompositeInterface(this, l_playerGameInputCompositeInterface)
    Return 0
    Return 0
End Function
Function FormPlayerGameInputProcessor__new_1%(p_playerGameInputCompositeInterface%)
    Local this%
    FormPlayerGameInputProcessor__clinit()
    this = jnew(jcid_FormPlayerGameInputProcessor, jsize_FormPlayerGameInputProcessor)
    FormPlayerGameInputProcessor__init_1(this, p_playerGameInputCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FormPlayerGameInputProcessor__m_process_0%(this%)
    jm_update_0(jm_getPlayerGameInput_0(FormPlayerGameInputProcessor__uget_playerGameInputCompositeInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

