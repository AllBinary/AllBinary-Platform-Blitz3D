; jpackage org.allbinary.midlet
; jclass MidletExitProcessorFactory extends Object
Global MidletExitProcessorFactory__sinit% = 0
Global MidletExitProcessorFactory__sv_instance% = 0
Function MidletExitProcessorFactory__sget_instance%()
    MidletExitProcessorFactory__clinit()
    Return MidletExitProcessorFactory__sv_instance
    Return 0
End Function
Function MidletExitProcessorFactory__sset_instance%(v%)
    MidletExitProcessorFactory__clinit()
    MidletExitProcessorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MidletExitProcessorFactory__clinit%()
    If (MidletExitProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    MidletExitProcessorFactory__sinit = 1
    Object__clinit()
    MidletExitProcessorFactory__sv_instance = MidletExitProcessorFactory__new_0()
    Return 0
    Return 0
End Function
Function MidletExitProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MidletExitProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MidletExitProcessorFactory__initFields(this)
    Return 0
End Function
Function MidletExitProcessorFactory__new_0%()
    Local this%
    MidletExitProcessorFactory__clinit()
    this = jnew(jcid_MidletExitProcessorFactory, jsize_MidletExitProcessorFactory)
    MidletExitProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MidletExitProcessorFactory__s_getInstance_0%()
    MidletExitProcessorFactory__clinit()
    Return MidletExitProcessorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function MidletExitProcessorFactory__m_getExitInstance_1__pO%(this%, p_midlet%)
    Local l_midlet%, jt_0%
    l_midlet = p_midlet
    jt_0 = (AppletUtil__s_isAppletLoader_1__hO__xMIDlet(l_midlet) <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isJ2ME_0() <> 0)
    EndIf
    If jt_0 Then
        Return Processor__s_getInstance_0()
    Else
        Return MidletExitProcessor__new_1(l_midlet)
    EndIf
    Return 0
    Return 0
End Function

