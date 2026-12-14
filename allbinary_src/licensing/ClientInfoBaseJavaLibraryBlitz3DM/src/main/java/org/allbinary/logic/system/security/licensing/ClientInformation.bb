; jpackage org.allbinary.logic.system.security.licensing
; jclass ClientInformation extends Object implements AbeClientInformationInterface
; jfield ClientInformation operatingSystemInterface tsUtil name shortName version specialName hardSale licenseId licenseServers
Global ClientInformation__sinit% = 0
Function ClientInformation__clinit%()
    If (ClientInformation__sinit <> 0) Then
        Return 0
    EndIf
    ClientInformation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ClientInformation__initFields%(this%)
    ClientInformation__uset_operatingSystemInterface(this, NoOperatingSystem__sget_NO_OPERATING_SYSTEM())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClientInformation__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClientInformation__uset_hardSale(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClientInformation__uset_licenseId(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClientInformation__uset_licenseServers(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ClientInformation__init_4%(this%, p_name%, p_version%, p_specialName%, p_shortName%)
    Local l_name%, l_version%, l_specialName%, l_shortName%
    l_name = p_name
    l_version = p_version
    l_specialName = p_specialName
    l_shortName = p_shortName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClientInformation__initFields(this)
    ClientInformation__uset_name(this, l_name)
    ClientInformation__uset_version(this, l_version)
    ClientInformation__uset_specialName(this, l_specialName)
    ClientInformation__uset_shortName(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_shortName), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), l_version)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ClientInformation__new_4%(p_name%, p_version%, p_specialName%, p_shortName%)
    Local this%
    ClientInformation__clinit()
    this = jnew(jcid_ClientInformation, jsize_ClientInformation)
    ClientInformation__init_4(this, p_name, p_version, p_specialName, p_shortName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ClientInformation__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getOperatingSystemInterface_0%(this%)
    Return ClientInformation__uget_operatingSystemInterface(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getName_0%(this%)
    Return ClientInformation__uget_name(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getSpecialName_0%(this%)
    Return ClientInformation__uget_specialName(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getVersion_0%(this%)
    Return ClientInformation__uget_version(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getLicenseId_0%(this%)
    Return ClientInformation__uget_licenseId(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getLicenseServers_0%(this%)
    Return ClientInformation__uget_licenseServers(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getLicenseServer_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(jgetf_objectArray(ClientInformation__uget_licenseServers(this)), l_index)
    Return 0
    Return 0
End Function
Function ClientInformation__m_getNumberOfLicenseServers_0%(this%)
    Return jm_size_0(ClientInformation__uget_licenseServers(this))
    Return 0
    Return 0
End Function
Function ClientInformation__m_toHashtable_0%(this%)
    Local l_abeClientInformationData%, l_genericOperatingSystem%, l_clientInfoHashtable%, l_hardwareInterface%
    Local l_hardwareString%
    l_abeClientInformationData = AbeClientInformationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_genericOperatingSystem = jm_getOperatingSystemInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_clientInfoHashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_NAME(l_abeClientInformationData), ClientInformation__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_VERSION(l_abeClientInformationData), ClientInformation__uget_version(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_SPECIALNAME(l_abeClientInformationData), ClientInformation__uget_specialName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_clientInfoHashtable, jgetf_LICENSEID(l_abeClientInformationData), jm_getLicenseId_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_OSNAME(l_abeClientInformationData), jm_getName_0(l_genericOperatingSystem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_OSARCH(l_abeClientInformationData), jm_getArch_0(l_genericOperatingSystem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_clientInfoHashtable, jgetf_OSVERSION(l_abeClientInformationData), jm_getVersion_0(l_genericOperatingSystem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_OS(l_abeClientInformationData), jm_toString_0(l_genericOperatingSystem))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hardwareInterface = jm_getInstance_1__hO__xGenericOperatingSystem(SystemHardwareFactory__s_getInstance_0(), l_genericOperatingSystem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hardwareString = jm_toString_0(l_hardwareInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_clientInfoHashtable, jgetf_HARDWARE(l_abeClientInformationData), l_hardwareString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_clientInfoHashtable
    Return 0
    Return 0
End Function
Function ClientInformation__m_isSameId_1__pS%(this%, p_alicenseId%)
    Local l_alicenseId%
    l_alicenseId = p_alicenseId
    If (jm_compareTo_2__hOS(ClientInformation__uget_tsUtil(this), jm_getLicenseId_0(this), l_alicenseId) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ClientInformation__m_isLargerOrDifferentServerList_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_currentSize%, l_index%, jfirst_N89949%, l_newServerName%, l_index2%
    Local jfirst_N90031%, l_nextOldServerName%
    l_list = p_list
    l_size = (jm_size_0(l_list) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_currentSize = (jm_size_0(ClientInformation__uget_licenseServers(this)) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > l_currentSize) Then
        Return 1
    EndIf
    l_index = l_size
    jfirst_N89949 = 1
    Repeat
        If (Not jfirst_N89949) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N89949 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_newServerName = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = l_currentSize
        jfirst_N90031 = 1
        Repeat
            If (Not jfirst_N90031) Then
                l_index2 = (l_index2 - 1)
            EndIf
            jfirst_N90031 = 0
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            l_nextOldServerName = jr_aget(jgetf_objectArray(ClientInformation__uget_licenseServers(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_2__hSS(ClientInformation__uget_tsUtil(this), l_newServerName, l_nextOldServerName) <> 0) Then
                Return 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ClientInformation__m_setHardSale_1__pZ%(this%, p_hardSale%)
    Local l_hardSale%
    l_hardSale = p_hardSale
    ClientInformation__uset_hardSale(this, l_hardSale)
    Return 0
    Return 0
End Function
Function ClientInformation__m_isHardSale_0%(this%)
    Return ClientInformation__uget_hardSale(this)
    Return 0
    Return 0
End Function
Function ClientInformation__m_setOperatingSystemInterface_1__pO%(this%, p_operatingSystemInterface%)
    Local l_operatingSystemInterface%
    l_operatingSystemInterface = p_operatingSystemInterface
    ClientInformation__uset_operatingSystemInterface(this, l_operatingSystemInterface)
    Return 0
    Return 0
End Function
Function ClientInformation__m_setLicenseId_1__pS%(this%, p_licenseId%)
    Local l_licenseId%
    l_licenseId = p_licenseId
    ClientInformation__uset_licenseId(this, l_licenseId)
    Return 0
    Return 0
End Function
Function ClientInformation__m_setLicenseServers_1__pO%(this%, p_licenseServers%)
    Local l_licenseServers%
    l_licenseServers = p_licenseServers
    ClientInformation__uset_licenseServers(this, l_licenseServers)
    Return 0
    Return 0
End Function
Function ClientInformation__m_toShortString_0%(this%)
    Return ClientInformation__uget_shortName(this)
    Return 0
    Return 0
End Function

