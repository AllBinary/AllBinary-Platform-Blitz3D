; jpackage org.allbinary.logic.system.security.licensing
; jclass AbeClientLicense extends Object implements AbeLicenseInterface
; jfield AbeClientLicense hashtable id servers special licenseType
Global AbeClientLicense__sinit% = 0
Function AbeClientLicense__clinit%()
    If (AbeClientLicense__sinit <> 0) Then
        Return 0
    EndIf
    AbeClientLicense__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbeClientLicense__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbeClientLicense__init_1%(this%, p_hashtable%)
    Local l_hashtable%, l_abeClientInformationData%, l_keyValue%, l_vector%, l_size%, l_index%
    Local jfirst_N69126%, l_stringUtil%, l_licenseTypeString%
    l_hashtable = p_hashtable
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientLicense__initFields(this)
    AbeClientLicense__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abeClientInformationData = AbeClientInformationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyValue = jm_get_1__hS(l_hashtable, jgetf_KEY(l_abeClientInformationData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_keyValue <> 0) Then
        If jisa(jclass(l_keyValue), jcid_String) Then
            jm_put_2__hSO(AbeClientLicense__uget_hashtable(this), jgetf_KEY(l_abeClientInformationData), l_keyValue)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    AbeClientLicense__uset_id(this, jm_get_1__hS(l_hashtable, jgetf_LICENSEID(l_abeClientInformationData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_get_1__hS(l_hashtable, jgetf_LICENSESERVERS(l_abeClientInformationData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientLicense__uset_servers(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69126 = 1
    Repeat
        If (Not jfirst_N69126) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69126 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_add_1__hU(AbeClientLicense__uget_servers(this), jm_get_1__hI(l_vector, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSpecial_1__hS(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashtable, jgetf_SPECIAL(l_abeClientInformationData))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_licenseTypeString = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashtable, jgetf_LICENSE_TYPE(l_abeClientInformationData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientLicense__uset_licenseType(this, jm_getInstance_1__hS(LicenseTypeFactory__s_getInstance_0(), l_licenseTypeString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClientLicense__new_1%(p_hashtable%)
    Local this%
    AbeClientLicense__clinit()
    this = jnew(jcid_AbeClientLicense, jsize_AbeClientLicense)
    AbeClientLicense__init_1(this, p_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeClientLicense__s_hasRequiredKeys_1__pO%(p_resultHashtable%)
    Local l_resultHashtable%, l_abeClientInformationData%, jt_0%, jt_1%, jt_2%
    AbeClientLicense__clinit()
    l_resultHashtable = p_resultHashtable
    l_abeClientInformationData = AbeClientInformationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_containsKey_1__hS(l_resultHashtable, jgetf_LICENSEID(l_abeClientInformationData)) <> 0)
    If jt_0 Then
        jt_0 = (jm_containsKey_1__hS(l_resultHashtable, jgetf_LICENSESERVERS(l_abeClientInformationData)) <> 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_containsKey_1__hS(l_resultHashtable, jgetf_KEY(l_abeClientInformationData)) <> 0)
    EndIf
    jt_2 = jt_1
    If jt_2 Then
        jt_2 = (jm_containsKey_1__hS(l_resultHashtable, jgetf_LICENSE_TYPE(l_abeClientInformationData)) <> 0)
    EndIf
    If jt_2 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_hasKey_0%(this%)
    Return jm_isValid_0(this)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_getKey_1__pS%(this%, p_keyName%)
    Local l_keyName%
    l_keyName = p_keyName
    Return jm_get_1__hS(AbeClientLicense__uget_hashtable(this), l_keyName)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_getLicenseId_0%(this%)
    Return AbeClientLicense__uget_id(this)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_getServers_0%(this%)
    Return AbeClientLicense__uget_servers(this)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_isValid_0%(this%)
    Local l_stringValidationUtil%
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hO(l_stringValidationUtil, jm_getKey_1__hS(this, jgetf_KEY(AbeClientInformationData__s_getInstance_0()))) = 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_toString_0%(this%)
    Local l_stringBuffer%, l_BREAK%, l_serverVector%, l_size%, l_index%, jfirst_N70742%, l_nextServerString%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_BREAK = jr_str(jls_c5a0e9b5c299ec39)
    jm_append_1__hS(l_stringBuffer, jr_str(jls_078bd568571503cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getLicenseId_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_BREAK)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_276c1c827ae65656))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isValid_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_BREAK)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_0908cc77e0238612))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(AbeClientLicense__uget_hashtable(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_BREAK)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_serverVector = jm_getServers_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_serverVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70742 = 1
    Repeat
        If (Not jfirst_N70742) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70742 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextServerString = jm_get_1__hI(l_serverVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a99f5c34134aa5d2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_nextServerString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_BREAK)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_setSpecial_1__pS%(this%, p_special%)
    Local l_special%
    l_special = p_special
    AbeClientLicense__uset_special(this, l_special)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_getSpecial_0%(this%)
    Return AbeClientLicense__uget_special(this)
    Return 0
    Return 0
End Function
Function AbeClientLicense__m_getLicenseType_0%(this%)
    Return AbeClientLicense__uget_licenseType(this)
    Return 0
    Return 0
End Function
; jstr jls_078bd568571503cf "License Id: "
; jstr jls_0908cc77e0238612 "Keys: "
; jstr jls_276c1c827ae65656 "Is Valid: "
; jstr jls_a99f5c34134aa5d2 "Server: "
; jstr jls_c5a0e9b5c299ec39 "<br/>"

