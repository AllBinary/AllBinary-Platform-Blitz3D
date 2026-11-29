; jpackage org.allbinary.midlet
; jclass MidletExitProcessor extends Processor
; jfield MidletExitProcessor midlet
Global MidletExitProcessor__sinit% = 0
Function MidletExitProcessor__clinit%()
    If (MidletExitProcessor__sinit <> 0) Then
        Return 0
    EndIf
    MidletExitProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function MidletExitProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function MidletExitProcessor__init_1%(this%, p_midlet%)
    Local l_midlet%
    l_midlet = p_midlet
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MidletExitProcessor__initFields(this)
    MidletExitProcessor__uset_midlet(this, l_midlet)
    Return 0
    Return 0
End Function
Function MidletExitProcessor__new_1%(p_midlet%)
    Local this%
    MidletExitProcessor__clinit()
    this = jnew(jcid_MidletExitProcessor, jsize_MidletExitProcessor)
    MidletExitProcessor__init_1(this, p_midlet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MidletExitProcessor__m_process_0%(this%)
    jm_exit_0(MidletExitProcessor__uget_midlet(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

