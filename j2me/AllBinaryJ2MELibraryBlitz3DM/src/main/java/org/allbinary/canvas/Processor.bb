; jpackage org.allbinary.canvas
; jclass Processor extends Object
Global Processor__sinit% = 0
Global Processor__sv_SINGLETON% = 0
Function Processor__sget_SINGLETON%()
    Processor__clinit()
    Return Processor__sv_SINGLETON
    Return 0
End Function
Function Processor__sset_SINGLETON%(v%)
    Processor__clinit()
    Processor__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function Processor__clinit%()
    If (Processor__sinit <> 0) Then
        Return 0
    EndIf
    Processor__sinit = 1
    Object__clinit()
    Processor__sv_SINGLETON = Processor__new_0()
    Return 0
    Return 0
End Function
Function Processor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Processor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Processor__initFields(this)
    Return 0
End Function
Function Processor__new_0%()
    Local this%
    Processor__clinit()
    this = jnew(jcid_Processor, jsize_Processor)
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Processor__s_getInstance_0%()
    Processor__clinit()
    Return Processor__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function Processor__m_process_0%(this%)
    Return 0
    Return 0
End Function
Function Processor__m_processt_1__pL%(this%, p_timeDelta%)
    Local l_timeDelta%
    l_timeDelta = p_timeDelta
    Return 0
    Return 0
End Function

