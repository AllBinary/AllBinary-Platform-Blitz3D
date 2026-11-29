; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttp extends TransformInfo implements TransformInfoHttpInterface
; jfield TransformInfoHttp logUtil abContext
Global TransformInfoHttp__sinit% = 0
Function TransformInfoHttp__clinit%()
    If (TransformInfoHttp__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttp__sinit = 1
    TransformInfo__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoHttp__initFields%(this%)
    TransformInfoHttp__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__init_3%(this%, p_propertiesHashMap%, p_pageContext%, p_crud%)
    Local l_propertiesHashMap%, l_pageContext%, l_crud%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    l_crud = p_crud
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttp__initFields(this)
    TransformInfoHttp__uset_abContext(this, AbContext__new_2(l_propertiesHashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttp__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jr_str(jls_e3e238086acb3ae3))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_override_1__hO(this, l_propertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__new_3%(p_propertiesHashMap%, p_pageContext%, p_crud%)
    Local this%
    TransformInfoHttp__clinit()
    this = jnew(jcid_TransformInfoHttp, jsize_TransformInfoHttp)
    TransformInfoHttp__init_3(this, p_propertiesHashMap, p_pageContext, p_crud)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttp__init_b_3%(this%, p_request%, p_propertiesHashMap%, p_pageContext%)
    Local l_request%, l_propertiesHashMap%, l_pageContext%
    l_request = p_request
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttp__initFields(this)
    TransformInfoHttp__uset_abContext(this, AbContext__new_2(l_propertiesHashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttp__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jr_str(jls_d7c584c3c62f207d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_set_1__hU(this, jm_toHashMap_0(RequestParams__new_1(l_request)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_override_1__hO(this, l_propertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__new_b_3%(p_request%, p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttp__clinit()
    this = jnew(jcid_TransformInfoHttp, jsize_TransformInfoHttp)
    TransformInfoHttp__init_b_3(this, p_request, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttp__init_c_3%(this%, p_databaseHashMap%, p_propertiesHashMap%, p_pageContext%)
    Local l_databaseHashMap%, l_propertiesHashMap%, l_pageContext%
    l_databaseHashMap = p_databaseHashMap
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttp__initFields(this)
    TransformInfoHttp__uset_abContext(this, AbContext__new_2(l_propertiesHashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttp__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jr_str(jls_5b5488d28c2515f2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_set_1__hO(this, l_databaseHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__new_c_3%(p_databaseHashMap%, p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttp__clinit()
    this = jnew(jcid_TransformInfoHttp, jsize_TransformInfoHttp)
    TransformInfoHttp__init_c_3(this, p_databaseHashMap, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttp__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttp__initFields(this)
    TransformInfoHttp__uset_abContext(this, AbContext__new_2(l_propertiesHashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttp__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jr_str(jls_8d295fbe43eb4c4d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_set_1__hO(this, l_propertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttp__clinit()
    this = jnew(jcid_TransformInfoHttp, jsize_TransformInfoHttp)
    TransformInfoHttp__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttp__init_1%(this%, p_parentViewOfThisTransformInfoInterface%)
    Local l_parentViewOfThisTransformInfoInterface%
    l_parentViewOfThisTransformInfoInterface = p_parentViewOfThisTransformInfoInterface
    TransformInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttp__initFields(this)
    TransformInfoHttp__uset_abContext(this, AbContext__new_2(jm_getPropertiesHashMap_0(l_parentViewOfThisTransformInfoInterface), jm_getPageContext_0(l_parentViewOfThisTransformInfoInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__new_1%(p_parentViewOfThisTransformInfoInterface%)
    Local this%
    TransformInfoHttp__clinit()
    this = jnew(jcid_TransformInfoHttp, jsize_TransformInfoHttp)
    TransformInfoHttp__init_1(this, p_parentViewOfThisTransformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttp__m_set_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_transformInfoData%, l_stringValidationUtil%, l_objectConfigString%
    l_hashMap = p_hashMap
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttp__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_hashMap)), this, jr_str(jls_4d3be1c35a72b936))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoData = TransformInfoData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_NAME(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStoreName_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setObjectFile_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_OBJECTFILENAME(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setObject_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_OBJECT(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfigString = jm_get_1__hS(l_hashMap, jgetf_OBJECTCONFIG(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValidRequired_3__hSII(l_stringValidationUtil, l_objectConfigString, 10, AbSqlData__sget_MAXBLOB()) <> 0) Then
        jm_setObjectConfig_1__hS(this, l_objectConfigString)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setObjectConfig_1__hS(this, jm_toString_0(TransformInfoObjectConfig__new_1(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isEmpty_1__hO(l_stringValidationUtil, jm_get_1__hS(l_hashMap, jgetf_OBJECTCONFIGFILENAME(l_transformInfoData))) = 0) Then
        jm_setObjectConfigFile_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_OBJECTCONFIGFILENAME(l_transformInfoData)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setTemplateFile_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_TEMPLATEFILENAME(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTemplate_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_TEMPLATE(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDataFile_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_DATAFILENAME(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setData_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_DATA(l_transformInfoData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hUOS(TransformInfoHttp__uget_logUtil(this), jm_log_0(this), this, jr_str(jls_4d3be1c35a72b936))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttp__m_getWeblisketSession_0%(this%)
    Return jm_getWeblisketSession_0(TransformInfoHttp__uget_abContext(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttp__m_getPageContext_0%(this%)
    Return jm_getPageContext_0(TransformInfoHttp__uget_abContext(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttp__m_getPropertiesHashMap_0%(this%)
    Return jm_getPropertiesHashMap_0(TransformInfoHttp__uget_abContext(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttp__m_getTemplateFilePath_0%(this%)
    Return AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jm_getTemplateFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttp__m_getObjectConfigFilePath_0%(this%)
    Return AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jm_getObjectConfigFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttp__m_getDataFilePath_0%(this%)
    Return AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jm_getDataFile_0(this))
    Return 0
    Return 0
End Function
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_5b5488d28c2515f2 "Constructor(HashMap, HashMap, PageContext)"
; jstr jls_8d295fbe43eb4c4d "Constructor(HashMap, PageContext)"
; jstr jls_d7c584c3c62f207d "Constructor(HttpServletRequest, HashMap, PageContext)"
; jstr jls_e3e238086acb3ae3 "Constructor(HashMap, PageContext, boolean)"
; jstr jls_f858193c9373afac "Properties HashMap: "

