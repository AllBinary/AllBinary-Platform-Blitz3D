; jpackage org.allbinary.thirdparty.store
; jclass ThirdPartyStore extends Object
; jfield ThirdPartyStore authorized name
Global ThirdPartyStore__sinit% = 0
Function ThirdPartyStore__clinit%()
    If (ThirdPartyStore__sinit <> 0) Then
        Return 0
    EndIf
    ThirdPartyStore__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ThirdPartyStore__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThirdPartyStore__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThirdPartyStore__initFields(this)
    ThirdPartyStore__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function ThirdPartyStore__new_1%(p_name%)
    Local this%
    ThirdPartyStore__clinit()
    this = jnew(jcid_ThirdPartyStore, jsize_ThirdPartyStore)
    ThirdPartyStore__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThirdPartyStore__m_authorize_1__pO%(this%, p_clientInformationInterface%)
    Local l_clientInformationInterface%
    l_clientInformationInterface = p_clientInformationInterface
    Return 0
    Return 0
End Function
Function ThirdPartyStore__m_isAuthorized_0%(this%)
    Return ThirdPartyStore__uget_authorized(this)
    Return 0
    Return 0
End Function
Function ThirdPartyStore__m_setAuthorized_1__pZ%(this%, p_authorized%)
    Local l_authorized%
    l_authorized = p_authorized
    ThirdPartyStore__uset_authorized(this, l_authorized)
    Return 0
    Return 0
End Function
Function ThirdPartyStore__m_getName_0%(this%)
    Return ThirdPartyStore__uget_name(this)
    Return 0
    Return 0
End Function

