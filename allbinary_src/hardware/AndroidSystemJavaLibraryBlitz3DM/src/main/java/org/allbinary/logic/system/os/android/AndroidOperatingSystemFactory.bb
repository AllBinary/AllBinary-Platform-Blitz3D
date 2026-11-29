; jpackage org.allbinary.logic.system.os.android
; jclass AndroidOperatingSystemFactory extends Object
; jfield AndroidOperatingSystemFactory logUtil tsUtil
Global AndroidOperatingSystemFactory__sinit% = 0
Global AndroidOperatingSystemFactory__sv_instance% = 0
Function AndroidOperatingSystemFactory__sget_instance%()
    AndroidOperatingSystemFactory__clinit()
    Return AndroidOperatingSystemFactory__sv_instance
    Return 0
End Function
Function AndroidOperatingSystemFactory__sset_instance%(v%)
    AndroidOperatingSystemFactory__clinit()
    AndroidOperatingSystemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidOperatingSystemFactory__clinit%()
    If (AndroidOperatingSystemFactory__sinit <> 0) Then
        Return 0
    EndIf
    AndroidOperatingSystemFactory__sinit = 1
    Object__clinit()
    AndroidOperatingSystemFactory__sv_instance = AndroidOperatingSystemFactory__new_0()
    Return 0
    Return 0
End Function
Function AndroidOperatingSystemFactory__initFields%(this%)
    AndroidOperatingSystemFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOperatingSystemFactory__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidOperatingSystemFactory__s_getInstance_0%()
    AndroidOperatingSystemFactory__clinit()
    Return AndroidOperatingSystemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AndroidOperatingSystemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidOperatingSystemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AndroidOperatingSystemFactory__new_0%()
    Local this%
    AndroidOperatingSystemFactory__clinit()
    this = jnew(jcid_AndroidOperatingSystemFactory, jsize_AndroidOperatingSystemFactory)
    AndroidOperatingSystemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidOperatingSystemFactory__m_getOperatingSystemInstance_0%(this%)
    Local l_GenericOperatingSystem%, l_systemProperties%, l_osName%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_GenericOperatingSystem = 0
        l_systemProperties = SystemProperties__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osName = jm_getName_0(l_systemProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_2__hSS(AndroidOperatingSystemFactory__uget_tsUtil(this), l_osName, jgetf_ANDROID(OperatingSystems__s_getInstance_0())) = 0) Then
            l_GenericOperatingSystem = AndroidOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_isUnknownSpecificOSAllowed_0(OperatingSystems__s_getInstance_0()) <> 0) Then
                l_GenericOperatingSystem = AndroidOS__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_a395063d5e65c07e), l_osName)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return l_GenericOperatingSystem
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
        jm_put_4__hSOSU(AndroidOperatingSystemFactory__uget_logUtil(this), jr_str(jls_6c31fa8d5bc9dced), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return NoOperatingSystem__sget_NO_OPERATING_SYSTEM()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6c31fa8d5bc9dced "Failed to get OperatingSystem returning NoOperatingSystem"
; jstr jls_a395063d5e65c07e "Specific Android OS Not Supported: "

