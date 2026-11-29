; jpackage org.allbinary.logic.system.security.licensing
; jclass AbeNoLicense extends Object implements AbeLicenseInterface
; jfield AbeNoLicense serverVector
Global AbeNoLicense__sinit% = 0
Global AbeNoLicense__sv_abeNoLicense% = 0
Function AbeNoLicense__sget_abeNoLicense%()
    AbeNoLicense__clinit()
    Return AbeNoLicense__sv_abeNoLicense
    Return 0
End Function
Function AbeNoLicense__sset_abeNoLicense%(v%)
    AbeNoLicense__clinit()
    AbeNoLicense__sv_abeNoLicense = v
    Return v
    Return 0
End Function
Function AbeNoLicense__clinit%()
    If (AbeNoLicense__sinit <> 0) Then
        Return 0
    EndIf
    AbeNoLicense__sinit = 1
    Object__clinit()
    AbeNoLicense__sv_abeNoLicense = AbeNoLicense__new_0()
    Return 0
    Return 0
End Function
Function AbeNoLicense__initFields%(this%)
    AbeNoLicense__uset_serverVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeNoLicense__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeNoLicense__initFields(this)
    Return 0
    Return 0
End Function
Function AbeNoLicense__new_0%()
    Local this%
    AbeNoLicense__clinit()
    this = jnew(jcid_AbeNoLicense, jsize_AbeNoLicense)
    AbeNoLicense__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeNoLicense__s_getInstance_0%()
    AbeNoLicense__clinit()
    Return AbeNoLicense__sget_abeNoLicense()
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_hasKey_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_getKey_1__pS%(this%, p_keyName%)
    Local l_keyName%
    l_keyName = p_keyName
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_getLicenseId_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_getSpecial_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_getServers_0%(this%)
    Return AbeNoLicense__uget_serverVector(this)
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_isValid_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AbeNoLicense__m_getLicenseType_0%(this%)
    Return jgetf_UNKNOWN(LicenseTypeFactory__s_getInstance_0())
    Return 0
    Return 0
End Function

