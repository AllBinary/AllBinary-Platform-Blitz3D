; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategoryView extends CategoryView implements DomNodeInterface
Global StoreThemeCategoryView__sinit% = 0
Function StoreThemeCategoryView__clinit%()
    If (StoreThemeCategoryView__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryView__sinit = 1
    CategoryView__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategoryView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryView__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    CategoryView__init_1(this, l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryView__initFields(this)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryView__new_1%(p_categoryInterface%)
    Local this%
    StoreThemeCategoryView__clinit()
    this = jnew(jcid_StoreThemeCategoryView, jsize_StoreThemeCategoryView)
    StoreThemeCategoryView__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategoryView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_storeThemeCategoryInterface%, l_themeValidationArray%, l_size%
    Local l_index%, jfirst_N68743%, l_themeValidation%
    l_document = p_document
    l_node = CategoryView__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeThemeCategoryInterface = jm_getCategoryInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_themeValidationArray = jm_toArray_0(jm_getThemes_0(l_storeThemeCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Arrays__s_sort_2__hAO(l_themeValidationArray, ThemeComparator__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_themeValidationArray)
    l_index = 0
    jfirst_N68743 = 1
    Repeat
        If (Not jfirst_N68743) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68743 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_themeValidation = jr_aget(l_themeValidationArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_themeValidation, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

