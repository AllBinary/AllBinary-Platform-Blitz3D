; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategoryPathView extends CategoryView implements DomNodeInterface
Global StoreThemeCategoryPathView__sinit% = 0
Function StoreThemeCategoryPathView__clinit%()
    If (StoreThemeCategoryPathView__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryPathView__sinit = 1
    CategoryView__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathView__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    CategoryView__init_1(this, l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryPathView__initFields(this)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryPathView__new_1%(p_categoryInterface%)
    Local this%
    StoreThemeCategoryPathView__clinit()
    this = jnew(jcid_StoreThemeCategoryPathView, jsize_StoreThemeCategoryPathView)
    StoreThemeCategoryPathView__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategoryPathView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_storeThemeCategoryInterface%, l_themeArray%, l_size%, l_i%
    Local jfirst_N68781%, l_themeValidation%, l_domNodeInterface%
    l_document = p_document
    l_node = CategoryView__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeThemeCategoryInterface = jm_getCategoryInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_themeArray = jm_toArray_0(jm_getThemes_0(l_storeThemeCategoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_themeArray)
    l_i = 0
    jfirst_N68781 = 1
    Repeat
        If (Not jfirst_N68781) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68781 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_themeValidation = jr_aget(l_themeArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_domNodeInterface = ThemePropertiesView__new_1(l_themeValidation)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_domNodeInterface, l_document))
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

