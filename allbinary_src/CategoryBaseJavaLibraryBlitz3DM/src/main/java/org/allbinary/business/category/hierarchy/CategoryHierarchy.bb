; jpackage org.allbinary.business.category.hierarchy
; jclass CategoryHierarchy extends Object implements CategoryHierarchyInterface
; jfield CategoryHierarchy rootCategoryInterface parentCategoryInterface level
Global CategoryHierarchy__sinit% = 0
Function CategoryHierarchy__clinit%()
    If (CategoryHierarchy__sinit <> 0) Then
        Return 0
    EndIf
    CategoryHierarchy__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryHierarchy__initFields%(this%)
    Return 0
    Return 0
End Function
Function CategoryHierarchy__init_2%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryHierarchy__initFields(this)
    CategoryHierarchy__uset_level(this, 0)
    jm_setRoot_1__hO(this, l_rootCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setParent_1__hO(this, l_parentCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryHierarchy__new_2%(p_rootCategoryInterface%, p_parentCategoryInterface%)
    Local this%
    CategoryHierarchy__clinit()
    this = jnew(jcid_CategoryHierarchy, jsize_CategoryHierarchy)
    CategoryHierarchy__init_2(this, p_rootCategoryInterface, p_parentCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryHierarchy__init_3%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_level%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_level%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_level = p_level
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryHierarchy__initFields(this)
    CategoryHierarchy__uset_level(this, l_level)
    jm_setRoot_1__hO(this, l_rootCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setParent_1__hO(this, l_parentCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryHierarchy__new_3%(p_rootCategoryInterface%, p_parentCategoryInterface%, p_level%)
    Local this%
    CategoryHierarchy__clinit()
    this = jnew(jcid_CategoryHierarchy, jsize_CategoryHierarchy)
    CategoryHierarchy__init_3(this, p_rootCategoryInterface, p_parentCategoryInterface, p_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryHierarchy__init_b_3%(this%, p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesHashMap%)
    Local l_rootCategoryInterface%, l_parentCategoryInterface%, l_categoryPropertiesHashMap%
    Local l_levelString%
    l_rootCategoryInterface = p_rootCategoryInterface
    l_parentCategoryInterface = p_parentCategoryInterface
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryHierarchy__initFields(this)
    l_levelString = jm_getNonNull_1__hO(StringUtil__s_getInstance_0(), jm_get_1__hS(l_categoryPropertiesHashMap, jgetf_LEVEL(CategoryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryHierarchy__uset_level(this, jm_intValue_0(Integer__s_valueOfString_1(l_levelString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRoot_1__hO(this, l_rootCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setParent_1__hO(this, l_parentCategoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryHierarchy__new_b_3%(p_rootCategoryInterface%, p_parentCategoryInterface%, p_categoryPropertiesHashMap%)
    Local this%
    CategoryHierarchy__clinit()
    this = jnew(jcid_CategoryHierarchy, jsize_CategoryHierarchy)
    CategoryHierarchy__init_b_3(this, p_rootCategoryInterface, p_parentCategoryInterface, p_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryHierarchy__m_getLevel_0%(this%)
    Return CategoryHierarchy__uget_level(this)
    Return 0
    Return 0
End Function
Function CategoryHierarchy__m_getLevelString_0%(this%)
    Return jr_strOfLong(CategoryHierarchy__uget_level(this))
    Return 0
    Return 0
End Function
Function CategoryHierarchy__m_setLevel_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    CategoryHierarchy__uset_level(this, l_level)
    Return 0
    Return 0
End Function
Function CategoryHierarchy__m_setParent_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    CategoryHierarchy__uset_parentCategoryInterface(this, l_categoryInterface)
    Return 0
    Return 0
End Function
Function CategoryHierarchy__m_setRoot_1__pO%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    CategoryHierarchy__uset_rootCategoryInterface(this, l_categoryInterface)
    Return 0
    Return 0
End Function
Function CategoryHierarchy__m_getRoot_0%(this%)
    Return CategoryHierarchy__uget_rootCategoryInterface(this)
    Return 0
    Return 0
End Function
Function CategoryHierarchy__m_getParent_0%(this%)
    Return CategoryHierarchy__uget_parentCategoryInterface(this)
    Return 0
    Return 0
End Function

