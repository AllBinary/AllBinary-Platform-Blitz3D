; jpackage org.allbinary.logic.communication.smtp.event.handler.factory
; jclass AdminUserEmailEventHandlerSingletons extends Object
; jfield AdminUserEmailEventHandlerSingletons logUtil commonStrings userEmailEventHandlerHashMap
Global AdminUserEmailEventHandlerSingletons__sinit% = 0
Global AdminUserEmailEventHandlerSingletons__sv_instance% = 0
Function AdminUserEmailEventHandlerSingletons__sget_instance%()
    AdminUserEmailEventHandlerSingletons__clinit()
    Return AdminUserEmailEventHandlerSingletons__sv_instance
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__sset_instance%(v%)
    AdminUserEmailEventHandlerSingletons__clinit()
    AdminUserEmailEventHandlerSingletons__sv_instance = v
    Return v
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__clinit%()
    If (AdminUserEmailEventHandlerSingletons__sinit <> 0) Then
        Return 0
    EndIf
    AdminUserEmailEventHandlerSingletons__sinit = 1
    Object__clinit()
    AdminUserEmailEventHandlerSingletons__sv_instance = AdminUserEmailEventHandlerSingletons__new_0()
    Return 0
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__initFields%(this%)
    AdminUserEmailEventHandlerSingletons__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminUserEmailEventHandlerSingletons__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminUserEmailEventHandlerSingletons__uset_userEmailEventHandlerHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__s_getInstance_0%()
    AdminUserEmailEventHandlerSingletons__clinit()
    Return AdminUserEmailEventHandlerSingletons__sget_instance()
    Return 0
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminUserEmailEventHandlerSingletons__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(AdminUserEmailEventHandlerSingletons__uget_logUtil(this), jgetf_START(AdminUserEmailEventHandlerSingletons__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(AdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__new_0%()
    Local this%
    AdminUserEmailEventHandlerSingletons__clinit()
    this = jnew(jcid_AdminUserEmailEventHandlerSingletons, jsize_AdminUserEmailEventHandlerSingletons)
    AdminUserEmailEventHandlerSingletons__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminUserEmailEventHandlerSingletons__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_userEmailEventNameData%)
    Local l_abeClientInformation%, l_userEmailEventNameData%, l_userEmailEventHandler%, l_userVector%
    Local l_newUserEmailEventHandler%
    l_abeClientInformation = p_abeClientInformation
    l_userEmailEventNameData = p_userEmailEventNameData
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(AdminUserEmailEventHandlerSingletons__uget_logUtil(this), jgetf_START(AdminUserEmailEventHandlerSingletons__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(AdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_userEmailEventHandler = jm_get_1__hO(AdminUserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap(this), l_userEmailEventNameData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_userEmailEventHandler = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AdminUserEmailEventHandlerSingletons__uget_logUtil(this), jr_str(jls_1bbf44ac117f7c7e), this, jgetf_GET_INSTANCE(AdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_userVector = jm_getAdministrators_0(UserEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_newUserEmailEventHandler = jm_getEventHandler_3__hOOO(EmailEventHandlerUtil__s_getInstance_0(), l_abeClientInformation, l_userEmailEventNameData, l_userVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO(AdminUserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap(this), l_userEmailEventNameData, l_newUserEmailEventHandler)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_newUserEmailEventHandler
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AdminUserEmailEventHandlerSingletons__uget_logUtil(this), jr_str(jls_367e4c509aeed788), this, jgetf_GET_INSTANCE(AdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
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

