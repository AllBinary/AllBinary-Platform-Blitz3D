; jpackage org.allbinary.logic.system.os
; jclass OperatingSystemFactory extends Object
; jfield OperatingSystemFactory logUtil genericOperatingSystem hasDetected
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
    Local l_commonStrings%, l_systemProperties%, l_osName%, jt_0%, l_e%
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_systemProperties = SystemProperties__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osName = jm_getName_0(l_systemProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (OperatingSystemFactory__uget_hasDetected(this) = 0) Then
            OperatingSystemFactory__uset_hasDetected(this, 1)
            If (jm_indexOf_1__hS(l_osName, jgetf_ANDROID(OperatingSystems__s_getInstance_0())) >= 0) Then
                jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jr_str(jls_fa3b64376264f81f), this, jgetf_GET_INSTANCE(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
                OperatingSystemFactory__uset_genericOperatingSystem(this, jm_getOperatingSystemInstance_0(AndroidOperatingSystemFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_edd77dedec3c513e)), jm_toString_0(OperatingSystemFactory__uget_genericOperatingSystem(this)))), this, jgetf_GET_INSTANCE(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_indexOf_1__hS(l_osName, jgetf_HARMONY(OperatingSystems__s_getInstance_0())) >= 0) Then
                jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jr_str(jls_8ec41bf0daaba9e0), this, jgetf_GET_INSTANCE(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
                OperatingSystemFactory__uset_genericOperatingSystem(this, jm_getOperatingSystemInstance_0(AndroidOperatingSystemFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(OperatingSystemFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_edd77dedec3c513e)), jm_toString_0(OperatingSystemFactory__uget_genericOperatingSystem(this)))), this, jgetf_GET_INSTANCE(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_34fefd23771bbd9b)), l_osName))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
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
        OperatingSystemFactory__uset_genericOperatingSystem(this, NoOperatingSystem__sget_NO_OPERATING_SYSTEM())
        jm_put_4__hSOSU(OperatingSystemFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OperatingSystemFactory__uget_genericOperatingSystem(this)
    Return 0
    Return 0
End Function
; jstr jls_34fefd23771bbd9b "OS Not Supported: "
; jstr jls_8ec41bf0daaba9e0 "Found a Harmony OS"
; jstr jls_edd77dedec3c513e "Operating System Info: "
; jstr jls_fa3b64376264f81f "Found a Android OS"

