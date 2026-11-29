; jpackage org.allbinary.logic.system.os.windows
; jclass WindowsOperatingSystemFactory extends Object
; jfield WindowsOperatingSystemFactory logUtil
Global WindowsOperatingSystemFactory__sinit% = 0
Global WindowsOperatingSystemFactory__sv_instance% = 0
Function WindowsOperatingSystemFactory__sget_instance%()
    WindowsOperatingSystemFactory__clinit()
    Return WindowsOperatingSystemFactory__sv_instance
    Return 0
End Function
Function WindowsOperatingSystemFactory__sset_instance%(v%)
    WindowsOperatingSystemFactory__clinit()
    WindowsOperatingSystemFactory__sv_instance = v
    Return v
    Return 0
End Function
Function WindowsOperatingSystemFactory__clinit%()
    If (WindowsOperatingSystemFactory__sinit <> 0) Then
        Return 0
    EndIf
    WindowsOperatingSystemFactory__sinit = 1
    Object__clinit()
    WindowsOperatingSystemFactory__sv_instance = WindowsOperatingSystemFactory__new_0()
    Return 0
    Return 0
End Function
Function WindowsOperatingSystemFactory__initFields%(this%)
    WindowsOperatingSystemFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WindowsOperatingSystemFactory__s_getInstance_0%()
    WindowsOperatingSystemFactory__clinit()
    Return WindowsOperatingSystemFactory__sget_instance()
    Return 0
    Return 0
End Function
Function WindowsOperatingSystemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WindowsOperatingSystemFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WindowsOperatingSystemFactory__new_0%()
    Local this%
    WindowsOperatingSystemFactory__clinit()
    this = jnew(jcid_WindowsOperatingSystemFactory, jsize_WindowsOperatingSystemFactory)
    WindowsOperatingSystemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WindowsOperatingSystemFactory__m_getOperatingSystemInstance_0%(this%)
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
        If (jm_compareTo_1__hS(l_osName, jgetf_WINDOWS_NT(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = WindowsOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_WINDOWS_10(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = WindowsOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_WINDOWS_11(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = WindowsOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_WINDOWS2000(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = WindowsOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_WINDOWS_XP(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = WindowsOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_WINDOWS_VISTA(l_operatingSystems)) = 0) Then
            l_operatingSystemInterface = WindowsOS__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_isUnknownSpecificOSAllowed_0(l_operatingSystems) <> 0) Then
                l_operatingSystemInterface = WindowsOS__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_40ed78568abf6096), l_osName)))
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
            jm_put_4__hSOSU(WindowsOperatingSystemFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_40ed78568abf6096 "Specific Windows OS Not Supported: "

