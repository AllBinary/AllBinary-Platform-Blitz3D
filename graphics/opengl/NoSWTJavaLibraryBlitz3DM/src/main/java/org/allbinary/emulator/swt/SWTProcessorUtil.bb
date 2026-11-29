; jpackage org.allbinary.emulator.swt
; jclass SWTProcessorUtil extends Object
; jfield SWTProcessorUtil swtProcessor
Global SWTProcessorUtil__sinit% = 0
Global SWTProcessorUtil__sv_instance% = 0
Function SWTProcessorUtil__sget_instance%()
    SWTProcessorUtil__clinit()
    Return SWTProcessorUtil__sv_instance
    Return 0
End Function
Function SWTProcessorUtil__sset_instance%(v%)
    SWTProcessorUtil__clinit()
    SWTProcessorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function SWTProcessorUtil__clinit%()
    If (SWTProcessorUtil__sinit <> 0) Then
        Return 0
    EndIf
    SWTProcessorUtil__sinit = 1
    Object__clinit()
    SWTProcessorUtil__sv_instance = SWTProcessorUtil__new_0()
    Return 0
    Return 0
End Function
Function SWTProcessorUtil__initFields%(this%)
    SWTProcessorUtil__uset_swtProcessor(this, SWTProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTProcessorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SWTProcessorUtil__initFields(this)
    Return 0
End Function
Function SWTProcessorUtil__new_0%()
    Local this%
    SWTProcessorUtil__clinit()
    this = jnew(jcid_SWTProcessorUtil, jsize_SWTProcessorUtil)
    SWTProcessorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SWTProcessorUtil__s_getInstance_0%()
    SWTProcessorUtil__clinit()
    Return SWTProcessorUtil__sget_instance()
    Return 0
    Return 0
End Function

