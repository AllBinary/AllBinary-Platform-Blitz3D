; jpackage org.allbinary.graphics.form
; jclass HorizontalFormProcessor extends Processor
; jfield HorizontalFormProcessor scrollCurrentSelectionForm
Global HorizontalFormProcessor__sinit% = 0
Function HorizontalFormProcessor__clinit%()
    If (HorizontalFormProcessor__sinit <> 0) Then
        Return 0
    EndIf
    HorizontalFormProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function HorizontalFormProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function HorizontalFormProcessor__init_1%(this%, p_scrollCurrentSelectionForm%)
    Local l_scrollCurrentSelectionForm%
    l_scrollCurrentSelectionForm = p_scrollCurrentSelectionForm
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalFormProcessor__initFields(this)
    HorizontalFormProcessor__uset_scrollCurrentSelectionForm(this, l_scrollCurrentSelectionForm)
    Return 0
    Return 0
End Function
Function HorizontalFormProcessor__new_1%(p_scrollCurrentSelectionForm%)
    Local this%
    HorizontalFormProcessor__clinit()
    this = jnew(jcid_HorizontalFormProcessor, jsize_HorizontalFormProcessor)
    HorizontalFormProcessor__init_1(this, p_scrollCurrentSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HorizontalFormProcessor__m_process_0%(this%)
    jm_processHorizontalForm_0(HorizontalFormProcessor__uget_scrollCurrentSelectionForm(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_processor(HorizontalFormProcessor__uget_scrollCurrentSelectionForm(this), Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

