; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoBasic extends AbContext implements TransformInfoHttpInterface
; jfield TransformInfoBasic storeFrontInterface
Global TransformInfoBasic__sinit% = 0
Function TransformInfoBasic__clinit%()
    If (TransformInfoBasic__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoBasic__sinit = 1
    AbContext__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoBasic__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoBasic__init_3%(this%, p_storeFrontInterface%, p_propertiesHashMap%, p_pageContext%)
    Local l_storeFrontInterface%, l_propertiesHashMap%, l_pageContext%
    l_storeFrontInterface = p_storeFrontInterface
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    AbContext__init_2(this, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoBasic__initFields(this)
    TransformInfoBasic__uset_storeFrontInterface(this, l_storeFrontInterface)
    Return 0
    Return 0
End Function
Function TransformInfoBasic__new_3%(p_storeFrontInterface%, p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoBasic__clinit()
    this = jnew(jcid_TransformInfoBasic, jsize_TransformInfoBasic)
    TransformInfoBasic__init_3(this, p_storeFrontInterface, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoBasic__m_getStoreName_0%(this%)
    Return jm_getName_0(TransformInfoBasic__uget_storeFrontInterface(this))
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_log_0%(this%)
    Return jgetf_NOT_IMPLEMENTED(TransformInfoBasic__uget_commonStrings(this))
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_override_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getName_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getObjectFile_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getObject_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getObjectConfigInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setObjectConfigInterface_1__pO%(this%, p_transformInfoObjectConfigInterface%)
    Local l_transformInfoObjectConfigInterface%
    l_transformInfoObjectConfigInterface = p_transformInfoObjectConfigInterface
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getTemplateFilePath_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getTemplateFile_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getTemplate_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getDataFilePath_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getDataFile_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getDataDocument_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(TransformInfoBasic__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setObjectFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setObject_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setObjectConfigFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setTemplateFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setTemplate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setDataFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setData_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setChild_0%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_isChild_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getImportUriPath_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_setImportUriPath_1__pS%(this%, p_importUriPath%)
    Local l_importUriPath%
    l_importUriPath = p_importUriPath
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getKey_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_toVector_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_toHashMap_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getWeblisketSession_0%(this%)
    Return AbContext__m_getWeblisketSession_0(this)
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getPageContext_0%(this%)
    Return AbContext__m_getPageContext_0(this)
    Return 0
    Return 0
End Function
Function TransformInfoBasic__m_getPropertiesHashMap_0%(this%)
    Return AbContext__m_getPropertiesHashMap_0(this)
    Return 0
    Return 0
End Function

