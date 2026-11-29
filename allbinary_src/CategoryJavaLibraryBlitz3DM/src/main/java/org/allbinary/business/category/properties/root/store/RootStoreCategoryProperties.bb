; jpackage org.allbinary.business.category.properties.root.store
; jclass RootStoreCategoryProperties extends Object implements RootCategoryPropertiesInterface CategoryPropertiesInterface
; jfield RootStoreCategoryProperties logUtil pathData fileAbPath abPath category isRealRoot webAppAbPath transformInfoInterface
Global RootStoreCategoryProperties__sinit% = 0
Function RootStoreCategoryProperties__clinit%()
    If (RootStoreCategoryProperties__sinit <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__initFields%(this%)
    RootStoreCategoryProperties__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_pathData(this, AbPathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__initFields(this)
    RootStoreCategoryProperties__uset_transformInfoInterface(this, l_transformInfoInterface)
    RootStoreCategoryProperties__uset_abPath(this, AbPath__s_createAbPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_category(this, jgetf_ROOTCATEGORY(CategoryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_isRealRoot(this, 1)
    jm_initPath_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__new_1%(p_transformInfoInterface%)
    Local this%
    RootStoreCategoryProperties__clinit()
    this = jnew(jcid_RootStoreCategoryProperties, jsize_RootStoreCategoryProperties)
    RootStoreCategoryProperties__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreCategoryProperties__init_2%(this%, p_transformInfoInterface%, p_categoryAbPath%)
    Local l_transformInfoInterface%, l_categoryAbPath%
    l_transformInfoInterface = p_transformInfoInterface
    l_categoryAbPath = p_categoryAbPath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__initFields(this)
    RootStoreCategoryProperties__uset_transformInfoInterface(this, l_transformInfoInterface)
    RootStoreCategoryProperties__uset_abPath(this, l_categoryAbPath)
    RootStoreCategoryProperties__uset_category(this, jm_getNameFromPath_1__hS(RootStoreCategoryProperties__uget_pathData(this), jm_toString_0(l_categoryAbPath)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), RootStoreCategoryProperties__uget_category(this)) <> 0) Then
        RootStoreCategoryProperties__uset_isRealRoot(this, 1)
        RootStoreCategoryProperties__uset_category(this, jgetf_ROOTCATEGORY(CategoryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_initPath_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__new_2%(p_transformInfoInterface%, p_categoryAbPath%)
    Local this%
    RootStoreCategoryProperties__clinit()
    this = jnew(jcid_RootStoreCategoryProperties, jsize_RootStoreCategoryProperties)
    RootStoreCategoryProperties__init_2(this, p_transformInfoInterface, p_categoryAbPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreCategoryProperties__init_b_2%(this%, p_transformInfoInterface%, p_node%)
    Local l_transformInfoInterface%, l_node%, l_categoryPath%
    l_transformInfoInterface = p_transformInfoInterface
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__initFields(this)
    RootStoreCategoryProperties__uset_transformInfoInterface(this, l_transformInfoInterface)
    l_categoryPath = CategoryUtil__s_getNameFromNode_1__hO(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_abPath(this, AbPath__new_2(l_categoryPath, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_category(this, jm_getNameFromPath_1__hS(RootStoreCategoryProperties__uget_pathData(this), l_categoryPath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), RootStoreCategoryProperties__uget_category(this)) <> 0) Then
        RootStoreCategoryProperties__uset_isRealRoot(this, 1)
        RootStoreCategoryProperties__uset_category(this, jgetf_ROOTCATEGORY(CategoryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_initPath_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__new_b_2%(p_transformInfoInterface%, p_node%)
    Local this%
    RootStoreCategoryProperties__clinit()
    this = jnew(jcid_RootStoreCategoryProperties, jsize_RootStoreCategoryProperties)
    RootStoreCategoryProperties__init_b_2(this, p_transformInfoInterface, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreCategoryProperties__init_c_2%(this%, p_transformInfoInterface%, p_categoryPropertiesHashMap%)
    Local l_transformInfoInterface%, l_categoryPropertiesHashMap%, l_categoryPath%
    l_transformInfoInterface = p_transformInfoInterface
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__initFields(this)
    RootStoreCategoryProperties__uset_transformInfoInterface(this, l_transformInfoInterface)
    l_categoryPath = jr_newString1(jm_get_1__hS(l_categoryPropertiesHashMap, jgetf_NAME(CategoryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_abPath(this, AbPath__new_2(l_categoryPath, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_category(this, jm_getNameFromPath_1__hS(RootStoreCategoryProperties__uget_pathData(this), l_categoryPath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), RootStoreCategoryProperties__uget_category(this)) <> 0) Then
        RootStoreCategoryProperties__uset_isRealRoot(this, 1)
        RootStoreCategoryProperties__uset_category(this, jgetf_ROOTCATEGORY(CategoryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_initPath_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__new_c_2%(p_transformInfoInterface%, p_categoryPropertiesHashMap%)
    Local this%
    RootStoreCategoryProperties__clinit()
    this = jnew(jcid_RootStoreCategoryProperties, jsize_RootStoreCategoryProperties)
    RootStoreCategoryProperties__init_c_2(this, p_transformInfoInterface, p_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootStoreCategoryProperties__m_initPath_0%(this%)
    Local l_transformInfoHttpStoreInterface%, l_storeFrontInterface%, l_postPath%, l_httpServletRequest%
    l_transformInfoHttpStoreInterface = RootStoreCategoryProperties__uget_transformInfoInterface(this)
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_transformInfoHttpStoreInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_postPath = jr_concat(jm_getCurrentHostNamePath_0(l_storeFrontInterface), jm_getCategoryPath_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_httpServletRequest = jm_getRequest_0(jm_getPageContext_0(l_transformInfoHttpStoreInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootStoreCategoryProperties__uset_webAppAbPath(this, AbPath__new_2(jr_concat(jr_strOf(jm_getContextPath_0(l_httpServletRequest)), l_postPath), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRootFilePath_1__hO(this, AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), l_postPath), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_isRealRoot_0%(this%)
    Return RootStoreCategoryProperties__uget_isRealRoot(this)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_isRoot_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_getKey_0%(this%)
    Return jm_getValue_0(this)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_setPath_1__pO%(this%, p_path%)
    Local l_path%
    l_path = p_path
    RootStoreCategoryProperties__uset_abPath(this, l_path)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_setRootFilePath_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    RootStoreCategoryProperties__uset_fileAbPath(this, l_value)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_getRootFilePath_0%(this%)
    Return RootStoreCategoryProperties__uget_fileAbPath(this)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_getValue_0%(this%)
    Return RootStoreCategoryProperties__uget_category(this)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_getWebAppPath_0%(this%)
    Return RootStoreCategoryProperties__uget_webAppAbPath(this)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_getPath_1__pO%(this%, p_categoryHierarchyInterface%)
    Local l_categoryHierarchyInterface%
    l_categoryHierarchyInterface = p_categoryHierarchyInterface
    Return RootStoreCategoryProperties__uget_abPath(this)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_getFileName_0%(this%)
    Return jr_concat(jr_concat(jr_strOf(jm_getValue_0(this)), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0())), jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_setValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    RootStoreCategoryProperties__uset_category(this, l_value)
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_toHashMap_0%(this%)
    Local l_categoryHashMap%
    l_categoryHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_categoryHashMap, jgetf_NAME(CategoryData__s_getInstance_0()), jm_getValue_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryHashMap
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_toVector_0%(this%)
    Local l_categoryVector%
    l_categoryVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_categoryVector, jm_getValue_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryVector
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RootStoreCategoryProperties__m_log_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(RootStoreCategoryProperties__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_087d3e8328aa0c6e)), jm_toString_0(RootStoreCategoryProperties__uget_fileAbPath(this))), jr_str(jls_6ba3a8e2184e11c0)), jm_toString_0(RootStoreCategoryProperties__uget_abPath(this))), jr_str(jls_c3b8df43a8f1b71a)), RootStoreCategoryProperties__uget_category(this))), this, jr_str(jls_459bf68e4b8292a4))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_087d3e8328aa0c6e "filePath = "
; jstr jls_459bf68e4b8292a4 "log()"
; jstr jls_6ba3a8e2184e11c0 "~000Apath = "
; jstr jls_c3b8df43a8f1b71a "~000Acategory = "

