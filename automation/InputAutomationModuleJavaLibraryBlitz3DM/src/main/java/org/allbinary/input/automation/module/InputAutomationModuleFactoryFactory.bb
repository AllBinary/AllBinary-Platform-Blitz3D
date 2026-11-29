; jpackage org.allbinary.input.automation.module
; jclass InputAutomationModuleFactoryFactory extends Object
; jfield InputAutomationModuleFactoryFactory logUtil hashMap defaultListModelHelper helpSetListenerInterface
Global InputAutomationModuleFactoryFactory__sinit% = 0
Function InputAutomationModuleFactoryFactory__clinit%()
    If (InputAutomationModuleFactoryFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleFactoryFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleFactoryFactory__initFields%(this%)
    InputAutomationModuleFactoryFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleFactoryFactory__init_2%(this%, p_inputAutomationModuleConfigurations%, p_helpSetListenerInterface%)
    Local l_inputAutomationModuleConfigurations%, l_helpSetListenerInterface%, l_collection%
    Local l_iterator%, l_inputAutomationModuleConfiguration%
    l_inputAutomationModuleConfigurations = p_inputAutomationModuleConfigurations
    l_helpSetListenerInterface = p_helpSetListenerInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleFactoryFactory__initFields(this)
    InputAutomationModuleFactoryFactory__uset_helpSetListenerInterface(this, l_helpSetListenerInterface)
    InputAutomationModuleFactoryFactory__uset_defaultListModelHelper(this, DefaultListModelHelper__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleFactoryFactory__uset_hashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_collection = jm_values_0(jm_getHashMap_0(l_inputAutomationModuleConfigurations))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_iterator = jm_iterator_0(l_collection)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationModuleConfiguration = 0
    While (jm_hasNext_0(l_iterator) <> 0)
        l_inputAutomationModuleConfiguration = jm_next_0(l_iterator)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(this, l_inputAutomationModuleConfiguration)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDefaultModelList_0(InputAutomationModuleFactoryFactory__uget_defaultListModelHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationModuleFactoryFactory__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_79ad8cca3dd11f39), jr_strOfLong(jm_size_0(InputAutomationModuleFactoryFactory__uget_hashMap(this)))), jr_str(jls_6666cd76f9695646)), jr_strOf(jm_getSize_0(jm_getListModel_0(InputAutomationModuleFactoryFactory__uget_defaultListModelHelper(this))))), jr_str(jls_df93056e61cdeba8)), this, jr_str(jls_7ce8f415cbdbd467))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleFactoryFactory__new_2%(p_inputAutomationModuleConfigurations%, p_helpSetListenerInterface%)
    Local this%
    InputAutomationModuleFactoryFactory__clinit()
    this = jnew(jcid_InputAutomationModuleFactoryFactory, jsize_InputAutomationModuleFactoryFactory)
    InputAutomationModuleFactoryFactory__init_2(this, p_inputAutomationModuleConfigurations, p_helpSetListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleFactoryFactory__m_add_1__pO%(this%, p_inputAutomationModuleConfiguration%)
    Local l_inputAutomationModuleConfiguration%, l_inputAutomationModuleInterface%, l_helpSet%
    Local l_helpSetEvent%
    l_inputAutomationModuleConfiguration = p_inputAutomationModuleConfiguration
    l_inputAutomationModuleInterface = jm_getInputAutomationModuleInterface_0(l_inputAutomationModuleConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(InputAutomationModuleFactoryFactory__uget_hashMap(this), jm_getName_0(l_inputAutomationModuleConfiguration), l_inputAutomationModuleInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(InputAutomationModuleFactoryFactory__uget_defaultListModelHelper(this), jm_getName_0(l_inputAutomationModuleConfiguration))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_helpSet = jm_getHelpSet_0(l_inputAutomationModuleInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (JavaHelpSetNotifier__s_isNotified_1__hO(l_helpSet) = 0) Then
        l_helpSetEvent = HelpSetEvent__new_3(this, l_helpSet, HelpSetEvent__sget_HELPSET_ADDED())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_helpSetAdded_1__hO(InputAutomationModuleFactoryFactory__uget_helpSetListenerInterface(this), l_helpSetEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleFactoryFactory__m_getListModel_0%(this%)
    Return jm_getListModel_0(InputAutomationModuleFactoryFactory__uget_defaultListModelHelper(this))
    Return 0
    Return 0
End Function
Function InputAutomationModuleFactoryFactory__m_getInstance_1__pS%(this%, p_moduleName%)
    Local l_moduleName%, l_commonStrings%, l_inputAutomationModuleFactoryInterface%
    l_moduleName = p_moduleName
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationModuleFactoryFactory__uget_logUtil(this), jr_concat(jr_str(jls_5f7ae8ae7c0514ef), l_moduleName), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationModuleFactoryInterface = jm_get_1__hS(InputAutomationModuleFactoryFactory__uget_hashMap(this), l_moduleName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputAutomationModuleFactoryInterface = 0) Then
        jm_putF_3__hSOS(InputAutomationModuleFactoryFactory__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_e656e4d3f35ea52a), l_moduleName), jr_str(jls_5c2e95a5c753f9ad)), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_inputAutomationModuleFactoryInterface
    Return 0
    Return 0
End Function
; jstr jls_5c2e95a5c753f9ad " was null"
; jstr jls_5f7ae8ae7c0514ef "Getting Module: "
; jstr jls_6666cd76f9695646 "/"
; jstr jls_79ad8cca3dd11f39 "Loaded "
; jstr jls_7ce8f415cbdbd467 "Contructor"
; jstr jls_df93056e61cdeba8 " Input Automation Modules"
; jstr jls_e656e4d3f35ea52a "Module: "

