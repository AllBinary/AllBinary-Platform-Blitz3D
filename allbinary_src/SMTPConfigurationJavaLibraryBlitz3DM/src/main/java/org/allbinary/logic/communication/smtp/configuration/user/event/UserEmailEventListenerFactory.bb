; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventListenerFactory extends Object
Global UserEmailEventListenerFactory__sinit% = 0
Function UserEmailEventListenerFactory__clinit%()
    If (UserEmailEventListenerFactory__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventListenerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventListenerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventListenerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventListenerFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UserEmailEventListenerFactory__new_0%()
    Local this%
    UserEmailEventListenerFactory__clinit()
    this = jnew(jcid_UserEmailEventListenerFactory, jsize_UserEmailEventListenerFactory)
    UserEmailEventListenerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventListenerFactory__s_getInstance_3__pOOO%(p_abeClientInformation%, p_userEmailEventConfigurationInterface%, p_userInterface%)
    Local l_abeClientInformation%, l_userEmailEventConfigurationInterface%, l_userInterface%
    Local l_params%, l_classes%
    UserEmailEventListenerFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_userEmailEventConfigurationInterface = p_userEmailEventConfigurationInterface
    l_userInterface = p_userInterface
    l_params = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_classes = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_classes, 0, jr_str(jls_da57625b9f374c1b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_params, 0, l_userInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getInstance_4__hOSAA(AbeFactory__s_getInstance_0(), l_abeClientInformation, jm_getEventListenerClassPath_0(l_userEmailEventConfigurationInterface), l_classes, l_params)
    Return 0
    Return 0
End Function
; jstr jls_da57625b9f374c1b "UserInterface"

