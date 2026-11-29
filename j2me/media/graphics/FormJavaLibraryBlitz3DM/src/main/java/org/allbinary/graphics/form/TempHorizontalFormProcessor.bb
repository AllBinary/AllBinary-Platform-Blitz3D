; jpackage org.allbinary.graphics.form
; jclass TempHorizontalFormProcessor extends Processor
; jfield TempHorizontalFormProcessor scrollCurrentSelectionForm
Global TempHorizontalFormProcessor__sinit% = 0
Function TempHorizontalFormProcessor__clinit%()
    If (TempHorizontalFormProcessor__sinit <> 0) Then
        Return 0
    EndIf
    TempHorizontalFormProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function TempHorizontalFormProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function TempHorizontalFormProcessor__init_1%(this%, p_scrollCurrentSelectionForm%)
    Local l_scrollCurrentSelectionForm%
    l_scrollCurrentSelectionForm = p_scrollCurrentSelectionForm
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TempHorizontalFormProcessor__initFields(this)
    TempHorizontalFormProcessor__uset_scrollCurrentSelectionForm(this, l_scrollCurrentSelectionForm)
    Return 0
    Return 0
End Function
Function TempHorizontalFormProcessor__new_1%(p_scrollCurrentSelectionForm%)
    Local this%
    TempHorizontalFormProcessor__clinit()
    this = jnew(jcid_TempHorizontalFormProcessor, jsize_TempHorizontalFormProcessor)
    TempHorizontalFormProcessor__init_1(this, p_scrollCurrentSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TempHorizontalFormProcessor__m_process_0%(this%)
    jm_processTempHorizontalForm_0(TempHorizontalFormProcessor__uget_scrollCurrentSelectionForm(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_processor(TempHorizontalFormProcessor__uget_scrollCurrentSelectionForm(this), Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

