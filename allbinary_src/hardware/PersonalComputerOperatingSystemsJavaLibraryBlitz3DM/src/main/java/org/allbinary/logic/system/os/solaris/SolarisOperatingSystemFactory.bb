; jpackage org.allbinary.logic.system.os.solaris
; jclass SolarisOperatingSystemFactory extends Object
; jfield SolarisOperatingSystemFactory logUtil
Global SolarisOperatingSystemFactory__sinit% = 0
Global SolarisOperatingSystemFactory__sv_instance% = 0
Function SolarisOperatingSystemFactory__sget_instance%()
    SolarisOperatingSystemFactory__clinit()
    Return SolarisOperatingSystemFactory__sv_instance
    Return 0
End Function
Function SolarisOperatingSystemFactory__sset_instance%(v%)
    SolarisOperatingSystemFactory__clinit()
    SolarisOperatingSystemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SolarisOperatingSystemFactory__clinit%()
    If (SolarisOperatingSystemFactory__sinit <> 0) Then
        Return 0
    EndIf
    SolarisOperatingSystemFactory__sinit = 1
    Object__clinit()
    SolarisOperatingSystemFactory__sv_instance = SolarisOperatingSystemFactory__new_0()
    Return 0
    Return 0
End Function
Function SolarisOperatingSystemFactory__initFields%(this%)
    SolarisOperatingSystemFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SolarisOperatingSystemFactory__s_getInstance_0%()
    SolarisOperatingSystemFactory__clinit()
    Return SolarisOperatingSystemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SolarisOperatingSystemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SolarisOperatingSystemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SolarisOperatingSystemFactory__new_0%()
    Local this%
    SolarisOperatingSystemFactory__clinit()
    this = jnew(jcid_SolarisOperatingSystemFactory, jsize_SolarisOperatingSystemFactory)
    SolarisOperatingSystemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SolarisOperatingSystemFactory__m_getOperatingSystemInstance_0%(this%)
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
        If (jm_compareTo_1__hS(l_osName, jgetf_SOLARIS(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = SolarisOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_isUnknownSpecificOSAllowed_0(l_operatingSystems) <> 0) Then
                l_operatingSystemInterface = SolarisOS__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_b0c3f1c7eaaa5b61), l_osName)))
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
            jm_put_4__hSOSU(SolarisOperatingSystemFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_b0c3f1c7eaaa5b61 "Specific Solaris OS Not Supported: "

