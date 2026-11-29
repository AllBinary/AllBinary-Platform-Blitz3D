; jpackage org.allbinary.thirdparty.store
; jclass NoThirdPartyStore extends ThirdPartyStore
Global NoThirdPartyStore__sinit% = 0
Function NoThirdPartyStore__clinit%()
    If (NoThirdPartyStore__sinit <> 0) Then
        Return 0
    EndIf
    NoThirdPartyStore__sinit = 1
    ThirdPartyStore__clinit()
    Return 0
    Return 0
End Function
Function NoThirdPartyStore__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoThirdPartyStore__init_0%(this%)
    ThirdPartyStore__init_1(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoThirdPartyStore__initFields(this)
    Return 0
    Return 0
End Function
Function NoThirdPartyStore__new_0%()
    Local this%
    NoThirdPartyStore__clinit()
    this = jnew(jcid_NoThirdPartyStore, jsize_NoThirdPartyStore)
    NoThirdPartyStore__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoThirdPartyStore__m_authorize_1__pO%(this%, p_clientInformationInterface%)
    Local l_clientInformationInterface%
    l_clientInformationInterface = p_clientInformationInterface
    jm_setAuthorized_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

