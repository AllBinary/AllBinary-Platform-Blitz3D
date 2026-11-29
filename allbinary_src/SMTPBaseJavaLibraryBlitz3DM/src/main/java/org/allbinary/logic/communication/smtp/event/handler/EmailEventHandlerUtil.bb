; jpackage org.allbinary.logic.communication.smtp.event.handler
; jclass EmailEventHandlerUtil extends Object
; jfield EmailEventHandlerUtil logUtil
Global EmailEventHandlerUtil__sinit% = 0
Global EmailEventHandlerUtil__sv_instance% = 0
Function EmailEventHandlerUtil__sget_instance%()
    EmailEventHandlerUtil__clinit()
    Return EmailEventHandlerUtil__sv_instance
    Return 0
End Function
Function EmailEventHandlerUtil__sset_instance%(v%)
    EmailEventHandlerUtil__clinit()
    EmailEventHandlerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function EmailEventHandlerUtil__clinit%()
    If (EmailEventHandlerUtil__sinit <> 0) Then
        Return 0
    EndIf
    EmailEventHandlerUtil__sinit = 1
    Object__clinit()
    EmailEventHandlerUtil__sv_instance = EmailEventHandlerUtil__new_0()
    Return 0
    Return 0
End Function
Function EmailEventHandlerUtil__initFields%(this%)
    EmailEventHandlerUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailEventHandlerUtil__s_getInstance_0%()
    EmailEventHandlerUtil__clinit()
    Return EmailEventHandlerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function EmailEventHandlerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailEventHandlerUtil__initFields(this)
    Return 0
    Return 0
End Function
Function EmailEventHandlerUtil__new_0%()
    Local this%
    EmailEventHandlerUtil__clinit()
    this = jnew(jcid_EmailEventHandlerUtil, jsize_EmailEventHandlerUtil)
    EmailEventHandlerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailEventHandlerUtil__m_getEventHandler_3__pOOO%(this%, p_abeClientInformation%, p_userEmailEventNameData%, p_userVector%)
    Local l_abeClientInformation%, l_userEmailEventNameData%, l_userVector%, l_stringBuffer%
    Local l_userEmailEventHandler%, l_size%, l_index%, jfirst_N71244%, l_userInterface%, l_vector%
    l_abeClientInformation = p_abeClientInformation
    l_userEmailEventNameData = p_userEmailEventNameData
    l_userVector = p_userVector
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4eb1daeacbc021e2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_userVector))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_63c6cb667af23ae8))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(EmailEventHandlerUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_55cbcb62e145053d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_userEmailEventHandler = UserEmailEventHandler__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO(l_userEmailEventHandler, LogUserEmailEventListenerModule__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_userVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71244 = 1
    Repeat
        If (Not jfirst_N71244) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71244 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_userInterface = jm_get_1__hI(l_userVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_vector = EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__hOOO(l_abeClientInformation, l_userEmailEventNameData, l_userInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addListener_1__hO(l_userEmailEventHandler, l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_userEmailEventHandler
    Return 0
    Return 0
End Function
Function EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__pOOO%(p_abeClientInformation%, p_userEmailEventNameData%, p_userInterface%)
    Local l_abeClientInformation%, l_userEmailEventNameData%, l_userInterface%, l_userConfigurationInterface%
    Local l_userEmailConfigurationInterface%, l_userEmailEventsConfigurationInterface%, l_userEmailEventListenerInterface%
    Local l_vector%
    EmailEventHandlerUtil__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_userEmailEventNameData = p_userEmailEventNameData
    l_userInterface = p_userInterface
    l_userConfigurationInterface = jm_getUserConfigurationInterface_0(l_userInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailConfigurationInterface = jm_getUserEmailConfigurationInterface_0(l_userConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventsConfigurationInterface = jm_getUserEmailEventsConfigurationInterface_0(l_userEmailConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventListenerInterface = jm_getEventListener_3__hOOO(l_userEmailEventsConfigurationInterface, l_abeClientInformation, l_userEmailEventNameData, l_userInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_vector, l_userEmailEventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
; jstr jls_4eb1daeacbc021e2 "Returning UserEmailEventHandler for "
; jstr jls_55cbcb62e145053d "getEventHandler"
; jstr jls_63c6cb667af23ae8 " users."

