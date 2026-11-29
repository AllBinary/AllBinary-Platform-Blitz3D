; jpackage org.allbinary.business.category.properties.root
; jclass RootCategoryPropertiesAbstract extends Object implements RootCategoryPropertiesInterface
; jfield RootCategoryPropertiesAbstract category fileName
Global RootCategoryPropertiesAbstract__sinit% = 0
Function RootCategoryPropertiesAbstract__clinit%()
    If (RootCategoryPropertiesAbstract__sinit <> 0) Then
        Return 0
    EndIf
    RootCategoryPropertiesAbstract__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__initFields%(this%)
    RootCategoryPropertiesAbstract__uset_category(this, jgetf_ROOTCATEGORY(CategoryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootCategoryPropertiesAbstract__uset_fileName(this, jr_concat(jr_concat(RootCategoryPropertiesAbstract__uget_category(this), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0())), jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RootCategoryPropertiesAbstract__initFields(this)
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__new_0%()
    Local this%
    RootCategoryPropertiesAbstract__clinit()
    this = jnew(jcid_RootCategoryPropertiesAbstract, jsize_RootCategoryPropertiesAbstract)
    RootCategoryPropertiesAbstract__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_getKey_0%(this%)
    Return jm_getValue_0(this)
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_getValue_0%(this%)
    Return RootCategoryPropertiesAbstract__uget_category(this)
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_setValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jthrow(Exception__new_1(jr_str(jls_6a21c80aad11389b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_setRootFilePath_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_setRootFilePath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jthrow(Exception__new_1(jr_str(jls_6a21c80aad11389b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_getRootFilePath_0%(this%)
    jthrow(Exception__new_1(jr_str(jls_6a21c80aad11389b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_isRealRoot_0%(this%)
    jthrow(Exception__new_1(jr_str(jls_b4c7a8ca96354ef1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_isRoot_0%(this%)
    jthrow(Exception__new_1(jr_str(jls_7d5e55ef44b96ddd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_getWebAppPath_1__pO%(this%, p_categoryHierarchyInterface%)
    Local l_categoryHierarchyInterface%
    l_categoryHierarchyInterface = p_categoryHierarchyInterface
    jthrow(Exception__new_1(jr_str(jls_b09904227326a380)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_getPath_1__pO%(this%, p_categoryHierarchyInterface%)
    Local l_categoryHierarchyInterface%
    l_categoryHierarchyInterface = p_categoryHierarchyInterface
    Return AbPath__s_createAbPath_0()
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_getFileName_0%(this%)
    Return RootCategoryPropertiesAbstract__uget_fileName(this)
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_toHashMap_0%(this%)
    Local l_categoryHashMap%
    l_categoryHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_categoryHashMap, jgetf_NAME(CategoryData__s_getInstance_0()), RootCategoryPropertiesAbstract__uget_category(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryHashMap
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_toVector_0%(this%)
    Local l_categoryVector%
    l_categoryVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_categoryVector, RootCategoryPropertiesAbstract__uget_category(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryVector
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function RootCategoryPropertiesAbstract__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_6a21c80aad11389b "No Value Allowed"
; jstr jls_7d5e55ef44b96ddd "Root but not implemented"
; jstr jls_b09904227326a380 "Not Root"
; jstr jls_b4c7a8ca96354ef1 "No A Real Root"

