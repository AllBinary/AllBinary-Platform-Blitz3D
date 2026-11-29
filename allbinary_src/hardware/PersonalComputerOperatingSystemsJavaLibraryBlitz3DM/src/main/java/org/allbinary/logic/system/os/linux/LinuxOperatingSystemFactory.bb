; jpackage org.allbinary.logic.system.os.linux
; jclass LinuxOperatingSystemFactory extends Object
; jfield LinuxOperatingSystemFactory logUtil
Global LinuxOperatingSystemFactory__sinit% = 0
Global LinuxOperatingSystemFactory__sv_instance% = 0
Function LinuxOperatingSystemFactory__sget_instance%()
    LinuxOperatingSystemFactory__clinit()
    Return LinuxOperatingSystemFactory__sv_instance
    Return 0
End Function
Function LinuxOperatingSystemFactory__sset_instance%(v%)
    LinuxOperatingSystemFactory__clinit()
    LinuxOperatingSystemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LinuxOperatingSystemFactory__clinit%()
    If (LinuxOperatingSystemFactory__sinit <> 0) Then
        Return 0
    EndIf
    LinuxOperatingSystemFactory__sinit = 1
    Object__clinit()
    LinuxOperatingSystemFactory__sv_instance = LinuxOperatingSystemFactory__new_0()
    Return 0
    Return 0
End Function
Function LinuxOperatingSystemFactory__initFields%(this%)
    LinuxOperatingSystemFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LinuxOperatingSystemFactory__s_getInstance_0%()
    LinuxOperatingSystemFactory__clinit()
    Return LinuxOperatingSystemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LinuxOperatingSystemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxOperatingSystemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function LinuxOperatingSystemFactory__new_0%()
    Local this%
    LinuxOperatingSystemFactory__clinit()
    this = jnew(jcid_LinuxOperatingSystemFactory, jsize_LinuxOperatingSystemFactory)
    LinuxOperatingSystemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinuxOperatingSystemFactory__m_getOperatingSystemInstance_0%(this%)
    Local l_operatingSystems%, l_osName%, l_operatingSystemInterface%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_operatingSystems = OperatingSystems__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osName = jm_getName_0(SystemProperties__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_operatingSystemInterface = 0
        If (jm_compareTo_1__hS(l_osName, jgetf_LINUX(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = LinuxOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_isUnknownSpecificOSAllowed_0(l_operatingSystems) <> 0) Then
                l_operatingSystemInterface = LinuxOS__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_ad828a803b2fd734), l_osName)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return l_operatingSystemInterface
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(LinuxOperatingSystemFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return NoOperatingSystem__sget_NO_OPERATING_SYSTEM()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_ad828a803b2fd734 "Specific Linux OS Not Supported: "

