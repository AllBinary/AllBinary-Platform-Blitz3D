; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategory extends Category implements StoreThemeCategoryInterface
; jfield StoreThemeCategory transformInfoInterface themeVector
Global StoreThemeCategory__sinit% = 0
Function StoreThemeCategory__clinit%()
    If (StoreThemeCategory__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategory__sinit = 1
    Category__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreThemeCategory__init_3%(this%, p_transformInfoInterface%, p_categoryPropertiesFactoryInterface%, p_level%)
    Local l_transformInfoInterface%, l_categoryPropertiesFactoryInterface%, l_level%
    l_transformInfoInterface = p_transformInfoInterface
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    l_level = p_level
    Category__init_2(this, l_categoryPropertiesFactoryInterface, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategory__initFields(this)
    StoreThemeCategory__uset_transformInfoInterface(this, l_transformInfoInterface)
    StoreThemeCategory__uset_themeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategory__new_3%(p_transformInfoInterface%, p_categoryPropertiesFactoryInterface%, p_level%)
    Local this%
    StoreThemeCategory__clinit()
    this = jnew(jcid_StoreThemeCategory, jsize_StoreThemeCategory)
    StoreThemeCategory__init_3(this, p_transformInfoInterface, p_categoryPropertiesFactoryInterface, p_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategory__init_4%(this%, p_transformInfoInterface%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesFactoryInterface%)
    Local l_transformInfoInterface%, l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryPropertiesFactoryInterface%
    l_transformInfoInterface = p_transformInfoInterface
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    Category__init_3(this, l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategory__initFields(this)
    StoreThemeCategory__uset_transformInfoInterface(this, l_transformInfoInterface)
    StoreThemeCategory__uset_themeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategory__new_4%(p_transformInfoInterface%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesFactoryInterface%)
    Local this%
    StoreThemeCategory__clinit()
    this = jnew(jcid_StoreThemeCategory, jsize_StoreThemeCategory)
    StoreThemeCategory__init_4(this, p_transformInfoInterface, p_rootCategoryInterface, p_parentCategoryInterface, p_categoryPropertiesFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategory__init_b_4%(this%, p_transformInfoInterface%, p_node%, p_categoryPropertiesFactoryInterface%, p_level%)
    Local l_transformInfoInterface%, l_node%, l_categoryPropertiesFactoryInterface%, l_level%
    l_transformInfoInterface = p_transformInfoInterface
    l_node = p_node
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    l_level = p_level
    Category__init_2(this, l_categoryPropertiesFactoryInterface, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategory__initFields(this)
    StoreThemeCategory__uset_transformInfoInterface(this, l_transformInfoInterface)
    StoreThemeCategory__uset_themeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addThemes_1__hO(this, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategory__new_b_4%(p_transformInfoInterface%, p_node%, p_categoryPropertiesFactoryInterface%, p_level%)
    Local this%
    StoreThemeCategory__clinit()
    this = jnew(jcid_StoreThemeCategory, jsize_StoreThemeCategory)
    StoreThemeCategory__init_b_4(this, p_transformInfoInterface, p_node, p_categoryPropertiesFactoryInterface, p_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategory__init_5%(this%, p_transformInfoInterface%, p_node%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesFactoryInterface%)
    Local l_transformInfoInterface%, l_node%, l_rootCategoryInterface%, l_parentCategoryInterface%
    Local l_categoryPropertiesFactoryInterface%
    l_transformInfoInterface = p_transformInfoInterface
    l_node = p_node
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPropertiesFactoryInterface = p_categoryPropertiesFactoryInterface
    Category__init_3(this, l_rootCategoryInterface, l_parentCategoryInterface, l_categoryPropertiesFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategory__initFields(this)
    StoreThemeCategory__uset_transformInfoInterface(this, l_transformInfoInterface)
    StoreThemeCategory__uset_themeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addThemes_1__hO(this, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategory__new_5%(p_transformInfoInterface%, p_node%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesFactoryInterface%)
    Local this%
    StoreThemeCategory__clinit()
    this = jnew(jcid_StoreThemeCategory, jsize_StoreThemeCategory)
    StoreThemeCategory__init_5(this, p_transformInfoInterface, p_node, p_rootCategoryInterface, p_parentCategoryInterface, p_categoryPropertiesFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategory__m_getTransformInfoInterface_0%(this%)
    Return StoreThemeCategory__uget_transformInfoInterface(this)
    Return 0
    Return 0
End Function
Function StoreThemeCategory__m_addThemes_1__pO%(this%, p_node%)
    Local l_node%, l_themesNode%, l_nodeList%, l_index%, jfirst_N71278%, l_themeNode%
    l_node = p_node
    l_themesNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(ThemesData__s_getInstance_0()), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getChildNodes_0(l_themesNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71278 = 1
    Repeat
        If (Not jfirst_N71278) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71278 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_themeNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_themeNode), jgetf_NAME(ThemeData__s_getInstance_0())) = 0) Then
            jm_add_1__hO(StoreThemeCategory__uget_themeVector(this), ThemeValidation__new_2(this, l_themeNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategory__m_addTheme_1__pO%(this%, p_themeValidation%)
    Local l_themeValidation%
    l_themeValidation = p_themeValidation
    jm_add_1__hO(StoreThemeCategory__uget_themeVector(this), l_themeValidation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreThemeCategory__m_getThemes_0%(this%)
    Return StoreThemeCategory__uget_themeVector(this)
    Return 0
    Return 0
End Function
Function StoreThemeCategory__m_isValid_0%(this%)
    If (jm_booleanValue_0(Category__m_isValid_0(this)) = 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StoreThemeCategory__m_toHashMap_0%(this%)
    Local l_categoryHashMap%
    l_categoryHashMap = Category__m_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_categoryHashMap, jgetf_NAME(ThemesData__s_getInstance_0()), StoreThemeCategory__uget_themeVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryHashMap
    Return 0
    Return 0
End Function
Function StoreThemeCategory__m_toVector_0%(this%)
    Local l_categoryVector%
    l_categoryVector = Category__m_toVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryVector
    Return 0
    Return 0
End Function

