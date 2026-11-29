; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttpStore extends TransformInfoHttp implements TransformInfoHttpStoreInterface
; jfield TransformInfoHttpStore logUtil
Global TransformInfoHttpStore__sinit% = 0
Function TransformInfoHttpStore__clinit%()
    If (TransformInfoHttpStore__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStore__sinit = 1
    TransformInfoHttp__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__initFields%(this%)
    TransformInfoHttpStore__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfoHttp__init_3(this, l_propertiesHashMap, l_pageContext, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStore__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttpStore__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jgetf_CONSTRUCTOR(TransformInfoHttpStore__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttpStore__clinit()
    this = jnew(jcid_TransformInfoHttpStore, jsize_TransformInfoHttpStore)
    TransformInfoHttpStore__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpStore__init_3%(this%, p_databaseHashMap%, p_propertiesHashMap%, p_pageContext%)
    Local l_databaseHashMap%, l_propertiesHashMap%, l_pageContext%, l_stringBuffer%
    l_databaseHashMap = p_databaseHashMap
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfoHttp__init_3(this, l_databaseHashMap, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStore__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_64aef56671101633))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_databaseHashMap))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_fb0748e6aac4f322))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_propertiesHashMap))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfoHttpStore__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_c82345f18ed0cda9))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setStoreName_1__hO(this, jm_get_1__hS(l_databaseHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__new_3%(p_databaseHashMap%, p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttpStore__clinit()
    this = jnew(jcid_TransformInfoHttpStore, jsize_TransformInfoHttpStore)
    TransformInfoHttpStore__init_3(this, p_databaseHashMap, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpStore__init_b_3%(this%, p_storeFrontInterface%, p_propertiesHashMap%, p_pageContext%)
    Local l_storeFrontInterface%, l_propertiesHashMap%, l_pageContext%
    l_storeFrontInterface = p_storeFrontInterface
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TransformInfoHttp__init_2(this, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpStore__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoHttpStore__uget_logUtil(this), jr_concat(jr_str(jls_f858193c9373afac), jm_toString_0(l_propertiesHashMap)), this, jgetf_CONSTRUCTOR(TransformInfoHttpStore__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setStoreName_1__hS(this, jm_getName_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__new_b_3%(p_storeFrontInterface%, p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoHttpStore__clinit()
    this = jnew(jcid_TransformInfoHttpStore, jsize_TransformInfoHttpStore)
    TransformInfoHttpStore__init_b_3(this, p_storeFrontInterface, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpStore__m_getPath_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getStoreName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__m_getTemplateFilePath_0%(this%)
    Return AbPath__new_2(jm_getPath_0(this), jm_getTemplateFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__m_getObjectConfigFilePath_0%(this%)
    Return AbPath__new_2(jm_getPath_0(this), jm_getObjectConfigFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__m_getDataFilePath_0%(this%)
    Return AbPath__new_2(jm_getPath_0(this), jm_getDataFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TransformInfoHttp__m_setStoreName_1__hS(this, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpStore__m_getStoreName_0%(this%)
    Return TransformInfoHttp__m_getStoreName_0(this)
    Return 0
    Return 0
End Function
; jstr jls_64aef56671101633 "Database HashMap: "
; jstr jls_c82345f18ed0cda9 "Constructor(HashMap, HashMap , PageContext)"
; jstr jls_f858193c9373afac "Properties HashMap: "
; jstr jls_fb0748e6aac4f322 "~000AProperties HashMap: "

