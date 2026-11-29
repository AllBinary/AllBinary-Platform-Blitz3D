; jpackage org.allbinary.business.category.properties
; jclass CategoryProperties extends Object implements CategoryPropertiesInterface
; jfield CategoryProperties logUtil category
Global CategoryProperties__sinit% = 0
Global CategoryProperties__sv_MAXDEPTH% = 0
Function CategoryProperties__sget_MAXDEPTH%()
    CategoryProperties__clinit()
    Return CategoryProperties__sv_MAXDEPTH
    Return 0
End Function
Function CategoryProperties__sset_MAXDEPTH%(v%)
    CategoryProperties__clinit()
    CategoryProperties__sv_MAXDEPTH = v
    Return v
    Return 0
End Function
Function CategoryProperties__clinit%()
    If (CategoryProperties__sinit <> 0) Then
        Return 0
    EndIf
    CategoryProperties__sinit = 1
    Object__clinit()
    CategoryProperties__sv_MAXDEPTH = 100
    Return 0
    Return 0
End Function
Function CategoryProperties__initFields%(this%)
    CategoryProperties__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryProperties__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryProperties__initFields(this)
    CategoryProperties__uset_category(this, l_name)
    Return 0
    Return 0
End Function
Function CategoryProperties__new_1%(p_name%)
    Local this%
    CategoryProperties__clinit()
    this = jnew(jcid_CategoryProperties, jsize_CategoryProperties)
    CategoryProperties__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryProperties__init_b_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryProperties__initFields(this)
    CategoryProperties__uset_category(this, CategoryUtil__s_getNameFromNode_1__hO(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryProperties__new_b_1%(p_node%)
    Local this%
    CategoryProperties__clinit()
    this = jnew(jcid_CategoryProperties, jsize_CategoryProperties)
    CategoryProperties__init_b_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryProperties__init_c_1%(this%, p_categoryPropertiesHashMap%)
    Local l_categoryPropertiesHashMap%
    l_categoryPropertiesHashMap = p_categoryPropertiesHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryProperties__initFields(this)
    CategoryProperties__uset_category(this, jr_newString1(jm_get_1__hS(l_categoryPropertiesHashMap, jgetf_NAME(CategoryData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryProperties__new_c_1%(p_categoryPropertiesHashMap%)
    Local this%
    CategoryProperties__clinit()
    this = jnew(jcid_CategoryProperties, jsize_CategoryProperties)
    CategoryProperties__init_c_1(this, p_categoryPropertiesHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryProperties__m_isRealRoot_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CategoryProperties__m_isRoot_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CategoryProperties__m_getKey_0%(this%)
    Return jm_getValue_0(this)
    Return 0
    Return 0
End Function
Function CategoryProperties__m_getValue_0%(this%)
    Return CategoryProperties__uget_category(this)
    Return 0
    Return 0
End Function
Function CategoryProperties__m_getPath_1__pO%(this%, p_categoryHierarchyInterface%)
    Local l_categoryHierarchyInterface%, l_abPathData%, l_pathStringBuffer%, l_list%, l_nextParentCategoryInterface%
    Local l_depthIndex%, l_size%, l_index%, jfirst_N72457%
    l_categoryHierarchyInterface = p_categoryHierarchyInterface
    l_abPathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextParentCategoryInterface = jm_getParent_0(l_categoryHierarchyInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (this <> jm_getProperties_0(l_nextParentCategoryInterface)) Then
        l_depthIndex = 0
        While (l_nextParentCategoryInterface <> 0)
            If (jm_isRealRoot_0(jm_getProperties_0(l_nextParentCategoryInterface)) <> 0) Then
                Exit
            EndIf
            If (jm_isRoot_0(jm_getProperties_0(l_nextParentCategoryInterface)) <> 0) Then
                jm_addAt_2__hIS(l_list, 0, jm_toString_0(jm_getPath_0(l_nextParentCategoryInterface)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_delete_2__hII(l_pathStringBuffer, 0, jm_length_0(l_pathStringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addAt_2__hIS(l_list, 0, jm_toString_0(jm_append_1__hU(jm_append_1__hS(l_pathStringBuffer, jgetf_SEPARATOR(l_abPathData)), jm_getValue_0(jm_getProperties_0(l_nextParentCategoryInterface)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (l_nextParentCategoryInterface = jm_getParent_0(jm_getHierarchy_0(l_nextParentCategoryInterface))) Then
                Exit
            EndIf
            l_nextParentCategoryInterface = jm_getParent_0(jm_getHierarchy_0(l_nextParentCategoryInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_depthIndex = (l_depthIndex + 1)
            If (l_depthIndex > CategoryProperties__sget_MAXDEPTH()) Then
                jthrow(Exception__new_1(jr_str(jls_b337c780d9bfd0b6)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_delete_2__hII(l_pathStringBuffer, 0, jm_length_0(l_pathStringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(l_pathStringBuffer, jgetf_SEPARATOR(l_abPathData)), jr_strOf(jm_getValue_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72457 = 1
    Repeat
        If (Not jfirst_N72457) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72457 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1(l_pathStringBuffer, jr_strOf(jm_get_1__hI(l_list, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_pathStringBuffer, jgetf_SEPARATOR(l_abPathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CategoryProperties__uget_logUtil(this), jr_concat(jr_str(jls_4c2a423f0c6da9f2), jm_toString_0(l_pathStringBuffer)), this, jr_str(jls_1bcef4d99a05d56d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AbPath__new_2(jm_toString_0(l_pathStringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function CategoryProperties__m_getFileName_0%(this%)
    Return jr_concat(jr_concat(jr_strOf(jm_getValue_0(this)), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0())), jgetf_UNCRYPTED_EXTENSION(CategoryData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function CategoryProperties__m_getWebAppPath_0%(this%)
    jthrow(Exception__new_1(jr_str(jls_b09904227326a380)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryProperties__m_setValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    CategoryProperties__uset_category(this, l_value)
    Return 0
    Return 0
End Function
Function CategoryProperties__m_isValid_0%(this%)
    Local l_returnBoolean%
    l_returnBoolean = 0
    If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), CategoryProperties__uget_category(this), 1, AbSqlData__sget_MAXSTRING()) <> 0) Then
        l_returnBoolean = 1
    EndIf
    Return l_returnBoolean
    Return 0
    Return 0
End Function
Function CategoryProperties__m_toHashMap_0%(this%)
    Local l_categoryHashMap%
    l_categoryHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_categoryHashMap, jgetf_NAME(CategoryData__s_getInstance_0()), CategoryProperties__uget_category(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryHashMap
    Return 0
    Return 0
End Function
Function CategoryProperties__m_toVector_0%(this%)
    Local l_categoryVector%
    l_categoryVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_categoryVector, CategoryProperties__uget_category(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryVector
    Return 0
    Return 0
End Function
Function CategoryProperties__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CategoryProperties__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function CategoryProperties__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_1bcef4d99a05d56d "getPath"
; jstr jls_4c2a423f0c6da9f2 "path = "
; jstr jls_b09904227326a380 "Not Root"
; jstr jls_b337c780d9bfd0b6 "Probably Major Error"

