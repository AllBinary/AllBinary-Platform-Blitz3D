; jpackage org.allbinary.logic.system.security.licensing
; jclass ClientInformationFactory extends Object
Global ClientInformationFactory__sinit% = 0
Function ClientInformationFactory__clinit%()
    If (ClientInformationFactory__sinit <> 0) Then
        Return 0
    EndIf
    ClientInformationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ClientInformationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ClientInformationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ClientInformationFactory__initFields(this)
    Return 0
End Function
Function ClientInformationFactory__new_0%()
    Local this%
    ClientInformationFactory__clinit()
    this = jnew(jcid_ClientInformationFactory, jsize_ClientInformationFactory)
    ClientInformationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ClientInformationFactory__m_getInstance_0%(this%)
    Local l_logUtil%, l_commonStrings%, l_stringUtil%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(l_logUtil, jgetf_NOT_IMPLEMENTED(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ClientInformation__new_4(jgetf_NULL_STRING(l_stringUtil), jgetf_NULL_STRING(l_stringUtil), jgetf_NULL_STRING(l_stringUtil), jgetf_NULL_STRING(l_stringUtil))
    Return 0
    Return 0
End Function

