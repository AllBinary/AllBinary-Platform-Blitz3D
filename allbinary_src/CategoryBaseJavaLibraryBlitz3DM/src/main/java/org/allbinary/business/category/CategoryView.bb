; jpackage org.allbinary.business.category
; jclass CategoryView extends Object implements DomNodeInterface
; jfield CategoryView logUtil categoryInterface
Global CategoryView__sinit% = 0
Function CategoryView__clinit%()
    If (CategoryView__sinit <> 0) Then
        Return 0
    EndIf
    CategoryView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryView__initFields%(this%)
    CategoryView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryView__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryView__initFields(this)
    CategoryView__uset_categoryInterface(this, l_categoryInterface)
    Return 0
    Return 0
End Function
Function CategoryView__new_1%(p_categoryInterface%)
    Local this%
    CategoryView__clinit()
    this = jnew(jcid_CategoryView, jsize_CategoryView)
    CategoryView__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryView__m_getCategoryInterface_0%(this%)
    Return CategoryView__uget_categoryInterface(this)
    Return 0
    Return 0
End Function
Function CategoryView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_childCategoryVector%, l_size%, l_i%, jfirst_N69977%, l_anyType%
    Local l_categoryPropertiesInterface%, l_categoryInterface%, l_isImpl%, l_childCategoryNode%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(CategoryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childCategoryVector = jm_getChildNodes_0(CategoryView__uget_categoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(CategoryView__uget_logUtil(this), jr_concat(jr_str(jls_e7522dca1dbca7ba), jr_strOfLong(jm_size_0(l_childCategoryVector))), this, jr_str(jls_9bed7bde36131d90))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_size = jm_size_0(l_childCategoryVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N69977 = 1
    Repeat
        If (Not jfirst_N69977) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N69977 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(l_childCategoryVector, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryPropertiesInterface = 0
        If (InterfaceUtil__s_isImplemented_2__hSO(jr_str(jls_143a64eb8fc234fc), l_anyType) <> 0) Then
            l_categoryPropertiesInterface = l_anyType
        ElseIf (InterfaceUtil__s_isImplemented_2__hSO(jr_str(jls_0a033a81f673269c), l_anyType) <> 0) Then
            l_categoryInterface = l_anyType
            l_categoryPropertiesInterface = jm_getProperties_0(l_categoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_isImpl = InterfaceUtil__s_viewAll_2__hUS(jr_classNameOf(l_anyType), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jthrow(Exception__new_1(jr_concat(jr_concat(jr_str(jls_e6ca014a906cdc25), jr_str(jls_ec7bafbb74c889d6)), l_isImpl)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_childCategoryNode = jm_toXmlNode_1__hO(CategoryPropertiesView__new_1(l_categoryPropertiesInterface), l_document)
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
; jstr jls_0a033a81f673269c "CategoryInterface"
; jstr jls_143a64eb8fc234fc "CategoryPropertiesInterface"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e6ca014a906cdc25 "CategoryView found unknown object.~000A"
; jstr jls_e7522dca1dbca7ba "Number Of Children: "
; jstr jls_ec7bafbb74c889d6 "Show Testing:"

