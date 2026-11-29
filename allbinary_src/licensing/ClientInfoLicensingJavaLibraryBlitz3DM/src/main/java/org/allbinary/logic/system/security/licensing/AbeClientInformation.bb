; jpackage org.allbinary.logic.system.security.licensing
; jclass AbeClientInformation extends ClientInformation
; jfield AbeClientInformation logUtil
Global AbeClientInformation__sinit% = 0
Function AbeClientInformation__clinit%()
    If (AbeClientInformation__sinit <> 0) Then
        Return 0
    EndIf
    AbeClientInformation__sinit = 1
    ClientInformation__clinit()
    Return 0
    Return 0
End Function
Function AbeClientInformation__initFields%(this%)
    AbeClientInformation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClientInformation__init_4%(this%, p_name%, p_version%, p_specialName%, p_shortName%)
    Local l_name%, l_version%, l_specialName%, l_shortName%
    l_name = p_name
    l_version = p_version
    l_specialName = p_specialName
    l_shortName = p_shortName
    ClientInformation__init_4(this, l_name, l_version, l_specialName, l_shortName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformation__initFields(this)
    Return 0
    Return 0
End Function
Function AbeClientInformation__new_4%(p_name%, p_version%, p_specialName%, p_shortName%)
    Local this%
    AbeClientInformation__clinit()
    this = jnew(jcid_AbeClientInformation, jsize_AbeClientInformation)
    AbeClientInformation__init_4(this, p_name, p_version, p_specialName, p_shortName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeClientInformation__m_init_0%(this%)
    Local l_licenseInitInfo%, l_stringValidationUtil%, l_NONE%, l_commonStrings%, jt_0%, l_e%
    Local l_logUtil%
    Repeat
        jm_setOperatingSystemInterface_1__hU(this, jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_licenseInitInfo = jm_read_0(LicenseInitInfoUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLicenseId_1__hS(this, jm_getLicenseId_0(l_licenseInitInfo))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLicenseServers_1__hU(this, jm_getServerList_0(l_licenseInitInfo))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hU(l_stringValidationUtil, jm_getLicenseId_0(this)) <> 0) Then
            l_NONE = jr_str(jls_1fe7721c368608e6)
            jm_setLicenseId_1__hS(this, l_NONE)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hU(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b22e358e13fbe658)), jm_getSpecialName_0(this))), this, jgetf_CONSTRUCTOR(l_commonStrings))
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
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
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
; jstr jls_1fe7721c368608e6 "No License Id"
; jstr jls_b22e358e13fbe658 "Special Name: "

