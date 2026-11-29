; jpackage org.allbinary.logic.communication.smtp.event.handler.factory
; jclass UserEmailEventHandlerSingletons extends Object
; jfield UserEmailEventHandlerSingletons logUtil commonStrings userEmailEventHandlerHashMap
Global UserEmailEventHandlerSingletons__sinit% = 0
Global UserEmailEventHandlerSingletons__sv_instance% = 0
Function UserEmailEventHandlerSingletons__sget_instance%()
    UserEmailEventHandlerSingletons__clinit()
    Return UserEmailEventHandlerSingletons__sv_instance
    Return 0
End Function
Function UserEmailEventHandlerSingletons__sset_instance%(v%)
    UserEmailEventHandlerSingletons__clinit()
    UserEmailEventHandlerSingletons__sv_instance = v
    Return v
    Return 0
End Function
Function UserEmailEventHandlerSingletons__clinit%()
    If (UserEmailEventHandlerSingletons__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventHandlerSingletons__sinit = 1
    Object__clinit()
    UserEmailEventHandlerSingletons__sv_instance = UserEmailEventHandlerSingletons__new_0()
    Return 0
    Return 0
End Function
Function UserEmailEventHandlerSingletons__initFields%(this%)
    UserEmailEventHandlerSingletons__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventHandlerSingletons__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventHandlerSingletons__uset_userEmailEventHandlerHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandlerSingletons__s_getInstance_0%()
    UserEmailEventHandlerSingletons__clinit()
    Return UserEmailEventHandlerSingletons__sget_instance()
    Return 0
    Return 0
End Function
Function UserEmailEventHandlerSingletons__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventHandlerSingletons__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventHandlerSingletons__uget_logUtil(this), jgetf_START(UserEmailEventHandlerSingletons__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(UserEmailEventHandlerSingletons__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandlerSingletons__new_0%()
    Local this%
    UserEmailEventHandlerSingletons__clinit()
    this = jnew(jcid_UserEmailEventHandlerSingletons, jsize_UserEmailEventHandlerSingletons)
    UserEmailEventHandlerSingletons__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventHandlerSingletons__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_userEmailEventNameData%, p_userInterface%)
    Local l_abeClientInformation%, l_userEmailEventNameData%, l_userInterface%, l_userEmailEventHandler%
    Local l_newUserEmailEventHandler%, l_vector%
    l_abeClientInformation = p_abeClientInformation
    l_userEmailEventNameData = p_userEmailEventNameData
    l_userInterface = p_userInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventHandlerSingletons__uget_logUtil(this), jgetf_START(UserEmailEventHandlerSingletons__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(UserEmailEventHandlerSingletons__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_userEmailEventHandler = jm_get_1__hO(UserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap(this), l_userEmailEventNameData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_userEmailEventHandler = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserEmailEventHandlerSingletons__uget_logUtil(this), jr_str(jls_1bbf44ac117f7c7e), this, jgetf_GET_INSTANCE(UserEmailEventHandlerSingletons__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_newUserEmailEventHandler = UserEmailEventHandler__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_vector = EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__hOOO(l_abeClientInformation, l_userEmailEventNameData, l_userInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addListener_1__hO(l_newUserEmailEventHandler, l_vector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addListener_1__hO(l_newUserEmailEventHandler, LogUserEmailEventListenerModule__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO(UserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap(this), l_userEmailEventNameData, l_newUserEmailEventHandler)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_newUserEmailEventHandler
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserEmailEventHandlerSingletons__uget_logUtil(this), jr_str(jls_367e4c509aeed788), this, jgetf_GET_INSTANCE(UserEmailEventHandlerSingletons__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_userEmailEventHandler
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1bbf44ac117f7c7e "Creating New Named UserEmailEventHandler"
; jstr jls_367e4c509aeed788 "Returning existing UserEmailEventHandler"

