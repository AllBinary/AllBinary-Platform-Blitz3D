; jpackage org.allbinary.logic.system.security.licensing.client
; jclass AbeLicenseClient extends Object
; jfield AbeLicenseClient logUtil commonStrings MINSERVERS
Global AbeLicenseClient__sinit% = 0
Function AbeLicenseClient__clinit%()
    If (AbeLicenseClient__sinit <> 0) Then
        Return 0
    EndIf
    AbeLicenseClient__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbeLicenseClient__initFields%(this%)
    AbeLicenseClient__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseClient__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseClient__uset_MINSERVERS(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeLicenseClient__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseClient__initFields(this)
    Return 0
    Return 0
End Function
Function AbeLicenseClient__new_0%()
    Local this%
    AbeLicenseClient__clinit()
    this = jnew(jcid_AbeLicenseClient, jsize_AbeLicenseClient)
    AbeLicenseClient__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeLicenseClient__m_get_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_xmlRpcAbeLicenseClient%, l_abeLicenseInterface%, l_licenseId%
    Local l_servers%, l_isNewLicenseId%, l_isBetterServerList%, l_stringValidationUtil%, jt_0%
    Local jt_1%, l_initInfo%, jt_2%, l_e%
    l_abeClientInformation = p_abeClientInformation
    Repeat
        jm_putF_3__hSOS(AbeLicenseClient__uget_logUtil(this), jgetf_START(AbeLicenseClient__uget_commonStrings(this)), this, jgetf_GET(AbeLicenseClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_xmlRpcAbeLicenseClient = XmlRpcAbeLicenseRetrievalClient__new_1(l_abeClientInformation)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abeLicenseInterface = jm_get_1__hN(l_xmlRpcAbeLicenseClient, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_licenseId = jm_getLicenseId_0(l_abeLicenseInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_servers = jm_getServers_0(l_abeLicenseInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isNewLicenseId = 0
        l_isBetterServerList = 0
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getLicenseId_0(l_abeClientInformation)) <> 0)
        If jt_0 Then
            jt_0 = (jm_isSameId_1__hS(l_abeClientInformation, l_licenseId) = 0)
        EndIf
        If jt_0 Then
            l_isNewLicenseId = 1
        EndIf
        jt_1 = (jm_size_0(l_servers) >= AbeLicenseClient__uget_MINSERVERS(this))
        If jt_1 Then
            jt_1 = (jm_isLargerOrDifferentServerList_1__hO(l_abeClientInformation, l_servers) <> 0)
        EndIf
        If jt_1 Then
            l_isBetterServerList = 1
        EndIf
        If ((l_isBetterServerList <> 0) Or (l_isNewLicenseId <> 0)) Then
            l_initInfo = jm_read_0(LicenseInitInfoUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setLicenseId_1__hS(l_initInfo, l_licenseId)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setServerList_1__hO(l_initInfo, l_servers)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_write_1__hO(LicenseInitInfoUtil__s_getInstance_0(), l_initInfo)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_init_0(l_abeClientInformation)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_putF_3__hSOS(AbeLicenseClient__uget_logUtil(this), jgetf_END(AbeLicenseClient__uget_commonStrings(this)), this, jgetf_GET(AbeLicenseClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_abeLicenseInterface
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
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

