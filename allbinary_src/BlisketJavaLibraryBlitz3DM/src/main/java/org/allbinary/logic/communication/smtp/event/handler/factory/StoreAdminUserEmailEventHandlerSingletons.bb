; jpackage org.allbinary.logic.communication.smtp.event.handler.factory
; jclass StoreAdminUserEmailEventHandlerSingletons extends Object
; jfield StoreAdminUserEmailEventHandlerSingletons logUtil commonStrings userEmailEventHandlerHashMap
Global StoreAdminUserEmailEventHandlerSingletons__sinit% = 0
Global StoreAdminUserEmailEventHandlerSingletons__sv_instance% = 0
Function StoreAdminUserEmailEventHandlerSingletons__sget_instance%()
    StoreAdminUserEmailEventHandlerSingletons__clinit()
    Return StoreAdminUserEmailEventHandlerSingletons__sv_instance
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__sset_instance%(v%)
    StoreAdminUserEmailEventHandlerSingletons__clinit()
    StoreAdminUserEmailEventHandlerSingletons__sv_instance = v
    Return v
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__clinit%()
    If (StoreAdminUserEmailEventHandlerSingletons__sinit <> 0) Then
        Return 0
    EndIf
    StoreAdminUserEmailEventHandlerSingletons__sinit = 1
    Object__clinit()
    StoreAdminUserEmailEventHandlerSingletons__sv_instance = StoreAdminUserEmailEventHandlerSingletons__new_0()
    Return 0
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__initFields%(this%)
    StoreAdminUserEmailEventHandlerSingletons__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreAdminUserEmailEventHandlerSingletons__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreAdminUserEmailEventHandlerSingletons__uset_userEmailEventHandlerHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0%()
    StoreAdminUserEmailEventHandlerSingletons__clinit()
    Return StoreAdminUserEmailEventHandlerSingletons__sget_instance()
    Return 0
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreAdminUserEmailEventHandlerSingletons__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreAdminUserEmailEventHandlerSingletons__uget_logUtil(this), jgetf_START(StoreAdminUserEmailEventHandlerSingletons__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(StoreAdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__new_0%()
    Local this%
    StoreAdminUserEmailEventHandlerSingletons__clinit()
    this = jnew(jcid_StoreAdminUserEmailEventHandlerSingletons, jsize_StoreAdminUserEmailEventHandlerSingletons)
    StoreAdminUserEmailEventHandlerSingletons__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreAdminUserEmailEventHandlerSingletons__m_getInstance_3__pOOO%(this%, p_userEmailEventNameData%, p_abeClientInformation%, p_storeFrontInterface%)
    Local l_userEmailEventNameData%, l_abeClientInformation%, l_storeFrontInterface%, l_userEmailEventHandler%
    Local l_userVector%, l_newUserEmailEventHandler%
    l_userEmailEventNameData = p_userEmailEventNameData
    l_abeClientInformation = p_abeClientInformation
    l_storeFrontInterface = p_storeFrontInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(StoreAdminUserEmailEventHandlerSingletons__uget_logUtil(this), jgetf_START(StoreAdminUserEmailEventHandlerSingletons__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(StoreAdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_userEmailEventHandler = jm_get_1__hO(StoreAdminUserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap(this), l_userEmailEventNameData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_userEmailEventHandler = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreAdminUserEmailEventHandlerSingletons__uget_logUtil(this), jr_str(jls_1bbf44ac117f7c7e), this, jgetf_GET_INSTANCE(StoreAdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_userVector = jm_getStoreManagers_1__hO(UserEntityFactory__s_getInstance_0(), l_storeFrontInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_newUserEmailEventHandler = jm_getEventHandler_3__hOOO(EmailEventHandlerUtil__s_getInstance_0(), l_abeClientInformation, l_userEmailEventNameData, l_userVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO(StoreAdminUserEmailEventHandlerSingletons__uget_userEmailEventHandlerHashMap(this), l_userEmailEventNameData, l_newUserEmailEventHandler)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_newUserEmailEventHandler
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreAdminUserEmailEventHandlerSingletons__uget_logUtil(this), jr_str(jls_367e4c509aeed788), this, jgetf_GET_INSTANCE(StoreAdminUserEmailEventHandlerSingletons__uget_commonStrings(this)))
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

