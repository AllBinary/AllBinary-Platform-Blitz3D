; jpackage org.allbinary.logic.system.os
; jclass OperatingSystemFactory extends Object
; jfield OperatingSystemFactory logUtil commonStrings genericOperatingSystem hasDetected
Global OperatingSystemFactory__sinit% = 0
Global OperatingSystemFactory__sv_instance% = 0
Function OperatingSystemFactory__sget_instance%()
    OperatingSystemFactory__clinit()
    Return OperatingSystemFactory__sv_instance
    Return 0
End Function
Function OperatingSystemFactory__sset_instance%(v%)
    OperatingSystemFactory__clinit()
    OperatingSystemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OperatingSystemFactory__clinit%()
    If (OperatingSystemFactory__sinit <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__sinit = 1
    Object__clinit()
    OperatingSystemFactory__sv_instance = OperatingSystemFactory__new_0()
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__initFields%(this%)
    OperatingSystemFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__uset_genericOperatingSystem(this, NoOperatingSystem__sget_NO_OPERATING_SYSTEM())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__uset_hasDetected(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__s_getInstance_0%()
    OperatingSystemFactory__clinit()
    Return OperatingSystemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OperatingSystemFactory__new_0%()
    Local this%
    OperatingSystemFactory__clinit()
    this = jnew(jcid_OperatingSystemFactory, jsize_OperatingSystemFactory)
    OperatingSystemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OperatingSystemFactory__m_getOperatingSystemInstance_0%(this%)
    Local l_operatingSystems%, l_systemProperties%, l_osName%, l_osArch%, l_osVersion%, l_log%
    Local jt_0%, l_e%
    Repeat
        l_operatingSystems = OperatingSystems__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_systemProperties = SystemProperties__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osName = jm_getName_0(l_systemProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osArch = jm_getArch_0(l_systemProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osVersion = jm_getVersion_0(l_systemProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (OperatingSystemFactory__uget_hasDetected(this) = 0) Then
            jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jr_concat(jr_str(jls_cc3d1cfc7318da77), l_osName), this, jgetf_GET_INSTANCE(OperatingSystemFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            OperatingSystemFactory__uset_hasDetected(this, 1)
            If (jm_indexOf_1__hS(l_osName, jgetf_LINUX(l_operatingSystems)) >= 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jr_str(jls_e3979606e329dcfc), this, jgetf_GET_INSTANCE(OperatingSystemFactory__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                OperatingSystemFactory__uset_genericOperatingSystem(this, jm_getOperatingSystemInstance_0(LinuxOperatingSystemFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_indexOf_1__hS(l_osName, jgetf_WINDOWS(l_operatingSystems)) >= 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jr_str(jls_4ab9ae9269ee4c8c), this, jgetf_GET_INSTANCE(OperatingSystemFactory__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                OperatingSystemFactory__uset_genericOperatingSystem(this, jm_getOperatingSystemInstance_0(WindowsOperatingSystemFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_indexOf_1__hS(l_osName, jgetf_SOLARIS(l_operatingSystems)) >= 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jr_str(jls_eeec17ab7905b0e1), this, jgetf_GET_INSTANCE(OperatingSystemFactory__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                OperatingSystemFactory__uset_genericOperatingSystem(this, jm_getOperatingSystemInstance_0(SolarisOperatingSystemFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_34fefd23771bbd9b)), l_osName))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_log = LogFactory__s_getInstanceF_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_d87190c27ee96681)), jm_toString_1__hO(StringUtil__s_getInstance_0(), OperatingSystemFactory__uget_genericOperatingSystem(this)))), this, jgetf_GET_INSTANCE(OperatingSystemFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_println(jm_toString_0(l_log))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putL_1__hO__xLog(OperatingSystemFactory__uget_logUtil(this), l_log)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return OperatingSystemFactory__uget_genericOperatingSystem(this)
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
            jm_put_4__hSOSU(OperatingSystemFactory__uget_logUtil(this), jgetf_EXCEPTION(OperatingSystemFactory__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(OperatingSystemFactory__uget_commonStrings(this)), l_e)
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
; jstr jls_34fefd23771bbd9b "OS Not Supported: "
; jstr jls_4ab9ae9269ee4c8c "Found a Windows OS"
; jstr jls_cc3d1cfc7318da77 "osName: "
; jstr jls_d87190c27ee96681 "OperatingSystem Info: "
; jstr jls_e3979606e329dcfc "Found a Linux OS"
; jstr jls_eeec17ab7905b0e1 "Found a Solaris OS"

