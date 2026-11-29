; jpackage org.allbinary.logic.system.hardware
; jclass HardwareFactory extends Object
; jfield HardwareFactory logUtil tsUtil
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
    HardwareFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HardwareFactory__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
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
Function HardwareFactory__m_getInstance_1__pO%(this%, p_os%)
    Local l_os%, l_operatingSystems%, jt_0%, l_e%, l_commonStrings%
    l_os = p_os
    Repeat
        l_operatingSystems = OperatingSystems__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_2__hSS(HardwareFactory__uget_tsUtil(this), jm_getName_0(l_os), jgetf_ANDROID(l_operatingSystems)) = 0) Then
            Return AndroidHardware__new_0()
        ElseIf (jm_compareTo_2__hSS(HardwareFactory__uget_tsUtil(this), jm_getName_0(l_os), jgetf_HARMONY(l_operatingSystems)) = 0) Then
            Return AndroidHardware__new_0()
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(HardwareFactory__uget_logUtil(this), jr_str(jls_390bcadf70e32d53), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return NoHardware__new_0()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_390bcadf70e32d53 "Ignoring Exception Returning NoHardware"
; jstr jls_ff49cfa6e6f6446e "No Hardware Imp for: "

