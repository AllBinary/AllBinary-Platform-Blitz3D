; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategoriesView extends Object implements DomNodeInterface
; jfield StoreThemeCategoriesView categoryInterface
Global StoreThemeCategoriesView__sinit% = 0
Function StoreThemeCategoriesView__clinit%()
    If (StoreThemeCategoriesView__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoriesView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategoriesView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreThemeCategoriesView__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoriesView__initFields(this)
    StoreThemeCategoriesView__uset_categoryInterface(this, l_categoryInterface)
    Return 0
    Return 0
End Function
Function StoreThemeCategoriesView__new_1%(p_categoryInterface%)
    Local this%
    StoreThemeCategoriesView__clinit()
    this = jnew(jcid_StoreThemeCategoriesView, jsize_StoreThemeCategoriesView)
    StoreThemeCategoriesView__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategoriesView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_childArray%, l_size%, l_i%, jfirst_N68108%, l_childCategoryInterface%
    Local l_childCategoryNode%
    l_document = p_document
    l_node = jm_toXmlNode_1__hO(StoreThemeCategoryView__new_1(StoreThemeCategoriesView__uget_categoryInterface(this)), l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childArray = jm_toArray_0(jm_getChildNodes_0(StoreThemeCategoriesView__uget_categoryInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_childArray)
    l_i = 0
    jfirst_N68108 = 1
    Repeat
        If (Not jfirst_N68108) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68108 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_childCategoryInterface = jr_aget(l_childArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_childCategoryNode = jm_toXmlNode_1__hO(StoreThemeCategoriesView__new_1(l_childCategoryInterface), l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_node, l_childCategoryNode)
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

