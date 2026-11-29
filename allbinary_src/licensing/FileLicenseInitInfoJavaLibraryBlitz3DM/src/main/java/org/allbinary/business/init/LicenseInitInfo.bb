; jpackage org.allbinary.business.init
; jclass LicenseInitInfo extends Object
; jfield LicenseInitInfo id serverVector
Global LicenseInitInfo__sinit% = 0
Function LicenseInitInfo__clinit%()
    If (LicenseInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    LicenseInitInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseInitInfo__initFields%(this%)
    LicenseInitInfo__uset_id(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfo__uset_serverVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function LicenseInitInfo__new_0%()
    Local this%
    LicenseInitInfo__clinit()
    this = jnew(jcid_LicenseInitInfo, jsize_LicenseInitInfo)
    LicenseInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseInitInfo__m_getLicenseId_0%(this%)
    Return LicenseInitInfo__uget_id(this)
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_getServer_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(jgetf_objectArray(LicenseInitInfo__uget_serverVector(this)), l_index)
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_getNumberOfServers_0%(this%)
    Return jm_size_0(LicenseInitInfo__uget_serverVector(this))
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_setLicenseId_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LicenseInitInfo__uset_id(this, l_value)
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_clearServers_0%(this%)
    LicenseInitInfo__uset_serverVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_setServer_2__pSI%(this%, p_value%, p_index%)
    Local l_value%, l_index%
    l_value = p_value
    l_index = p_index
    jm_addAt_2__hIS(LicenseInitInfo__uget_serverVector(this), l_index, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_addServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_add_1__hS(LicenseInitInfo__uget_serverVector(this), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_getServerList_0%(this%)
    Return LicenseInitInfo__uget_serverVector(this)
    Return 0
    Return 0
End Function
Function LicenseInitInfo__m_setServerList_1__pO%(this%, p_servers%)
    Local l_servers%
    l_servers = p_servers
    If (DebugFactory__s_getInstance_0() = NoDebug__s_getInstance_0()) Then
        LicenseInitInfo__uset_serverVector(this, l_servers)
    EndIf
    Return 0
    Return 0
End Function

