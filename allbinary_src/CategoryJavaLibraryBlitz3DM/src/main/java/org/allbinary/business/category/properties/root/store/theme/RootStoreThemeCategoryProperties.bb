; jpackage org.allbinary.business.category.properties.root.store.theme
; jclass RootStoreThemeCategoryProperties extends RootStoreCategoryProperties
Global RootStoreThemeCategoryProperties__sinit% = 0
Function RootStoreThemeCategoryProperties__clinit%()
    If (RootStoreThemeCategoryProperties__sinit <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryProperties__sinit = 1
    RootStoreCategoryProperties__clinit()
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryProperties__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    RootStoreCategoryProperties__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryProperties__initFields(this)
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryProperties__new_1%(p_transformInfoInterface%)
    Local this%
    RootStoreThemeCategoryProperties__clinit()
    this = jnew(jcid_RootStoreThemeCategoryProperties, jsize_RootStoreThemeCategoryProperties)
    RootStoreThemeCategoryProperties__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryProperties__init_2%(this%, p_transformInfoInterface%, p_abPath%)
    Local l_transformInfoInterface%, l_abPath%
    l_transformInfoInterface = p_transformInfoInterface
    l_abPath = p_abPath
    RootStoreCategoryProperties__init_2(this, l_transformInfoInterface, l_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryProperties__initFields(this)
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryProperties__new_2%(p_transformInfoInterface%, p_abPath%)
    Local this%
    RootStoreThemeCategoryProperties__clinit()
    this = jnew(jcid_RootStoreThemeCategoryProperties, jsize_RootStoreThemeCategoryProperties)
    RootStoreThemeCategoryProperties__init_2(this, p_transformInfoInterface, p_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryProperties__init_b_2%(this%, p_transformInfoInterface%, p_node%)
    Local l_transformInfoInterface%, l_node%
    l_transformInfoInterface = p_transformInfoInterface
    l_node = p_node
    RootStoreCategoryProperties__init_2(this, l_transformInfoInterface, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryProperties__initFields(this)
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryProperties__new_b_2%(p_transformInfoInterface%, p_node%)
    Local this%
    RootStoreThemeCategoryProperties__clinit()
    this = jnew(jcid_RootStoreThemeCategoryProperties, jsize_RootStoreThemeCategoryProperties)
    RootStoreThemeCategoryProperties__init_b_2(this, p_transformInfoInterface, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryProperties__init_c_2%(this%, p_transformInfoInterface%, p_categoryPropertiesHashMap%)
    Local l_transformInfoInterface%, l_categoryPropertiesHashMap%
    l_transformInfoInterface = p_transformInfoInterface
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    RootStoreCategoryProperties__init_2(this, l_transformInfoInterface, l_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryProperties__initFields(this)
    Return 0
    Return 0
End Function
Function RootStoreThemeCategoryProperties__new_c_2%(p_transformInfoInterface%, p_categoryPropertiesHashMap%)
    Local this%
    RootStoreThemeCategoryProperties__clinit()
    this = jnew(jcid_RootStoreThemeCategoryProperties, jsize_RootStoreThemeCategoryProperties)
    RootStoreThemeCategoryProperties__init_c_2(this, p_transformInfoInterface, p_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreThemeCategoryProperties__m_initPath_0%(this%)
    Local l_transformInfoHttpStoreInterface%, l_storeFrontInterface%, l_stringBuffer%, l_abPath%
    Local l_httpServletRequest%
    l_transformInfoHttpStoreInterface = RootStoreThemeCategoryProperties__uget_transformInfoInterface(this)
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_transformInfoHttpStoreInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_THEMEPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPath = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_httpServletRequest = jm_getRequest_0(jm_getPageContext_0(l_transformInfoHttpStoreInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreThemeCategoryProperties__uset_webAppAbPath(this, AbPath__new_2(jr_concat(jr_strOf(jm_getContextPath_0(l_httpServletRequest)), jm_toString_0(l_abPath)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRootFilePath_1__hO(this, AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), jm_toString_0(l_abPath)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

