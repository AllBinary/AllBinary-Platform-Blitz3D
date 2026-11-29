; jpackage org.allbinary.logic.system.hardware
; jclass HardwareFactory extends Object
Global HardwareFactory__sinit% = 0
Global HardwareFactory__sv_instance% = 0
Function HardwareFactory__sget_instance%()
    HardwareFactory__clinit()
    Return HardwareFactory__sv_instance
    Return 0
End Function
Function HardwareFactory__sset_instance%(v%)
    HardwareFactory__clinit()
    HardwareFactory__sv_instance = v
    Return v
    Return 0
End Function
Function HardwareFactory__clinit%()
    If (HardwareFactory__sinit <> 0) Then
        Return 0
    EndIf
    HardwareFactory__sinit = 1
    Object__clinit()
    HardwareFactory__sv_instance = HardwareFactory__new_0()
    Return 0
    Return 0
End Function
Function HardwareFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HardwareFactory__s_getInstance_0%()
    HardwareFactory__clinit()
    Return HardwareFactory__sget_instance()
    Return 0
    Return 0
End Function
Function HardwareFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HardwareFactory__initFields(this)
    Return 0
    Return 0
End Function
Function HardwareFactory__new_0%()
    Local this%
    HardwareFactory__clinit()
    this = jnew(jcid_HardwareFactory, jsize_HardwareFactory)
    HardwareFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HardwareFactory__s_getInstance_1__pO%(p_os%)
    Local l_os%, l_operatingSystems%, jt_0%, l_e%
    HardwareFactory__clinit()
    l_os = p_os
    Repeat
        l_operatingSystems = OperatingSystems__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(l_os), jgetf_LINUX(l_operatingSystems)) = 0) Then
            Return LinuxHardware__new_0()
        ElseIf (jm_indexOf_1__hS(jm_getName_0(l_os), jgetf_WINDOWS(l_operatingSystems)) >= 0) Then
            Return WindowsHardware__new_0()
        EndIf
        jthrow(Exception__new_1(jr_concat(jr_str(jls_ff49cfa6e6f6446e), jm_getName_0(l_os))))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_ff49cfa6e6f6446e "No Hardware Imp for: "

