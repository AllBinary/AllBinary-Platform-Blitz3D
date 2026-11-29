; jpackage org.allbinary.graphics.form
; jclass VerticalFormProcessor extends Processor
; jfield VerticalFormProcessor scrollCurrentSelectionForm
Global VerticalFormProcessor__sinit% = 0
Function VerticalFormProcessor__clinit%()
    If (VerticalFormProcessor__sinit <> 0) Then
        Return 0
    EndIf
    VerticalFormProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function VerticalFormProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function VerticalFormProcessor__init_1%(this%, p_scrollCurrentSelectionForm%)
    Local l_scrollCurrentSelectionForm%
    l_scrollCurrentSelectionForm = p_scrollCurrentSelectionForm
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VerticalFormProcessor__initFields(this)
    VerticalFormProcessor__uset_scrollCurrentSelectionForm(this, l_scrollCurrentSelectionForm)
    Return 0
    Return 0
End Function
Function VerticalFormProcessor__new_1%(p_scrollCurrentSelectionForm%)
    Local this%
    VerticalFormProcessor__clinit()
    this = jnew(jcid_VerticalFormProcessor, jsize_VerticalFormProcessor)
    VerticalFormProcessor__init_1(this, p_scrollCurrentSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VerticalFormProcessor__m_process_0%(this%)
    jm_processVerticalForm_0(VerticalFormProcessor__uget_scrollCurrentSelectionForm(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_processor(VerticalFormProcessor__uget_scrollCurrentSelectionForm(this), Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

