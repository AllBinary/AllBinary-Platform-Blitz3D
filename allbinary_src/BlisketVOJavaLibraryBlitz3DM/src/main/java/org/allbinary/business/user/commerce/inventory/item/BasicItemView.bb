; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass BasicItemView extends Object implements DomNodeInterface
; jfield BasicItemView logUtil commonStrings basicItemData itemInterface vector
Global BasicItemView__sinit% = 0
Function BasicItemView__clinit%()
    If (BasicItemView__sinit <> 0) Then
        Return 0
    EndIf
    BasicItemView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicItemView__initFields%(this%)
    BasicItemView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemView__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicItemView__init_2%(this%, p_itemInterface%, p_vector%)
    Local l_itemInterface%, l_vector%
    l_itemInterface = p_itemInterface
    l_vector = p_vector
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemView__initFields(this)
    BasicItemView__uset_itemInterface(this, l_itemInterface)
    BasicItemView__uset_vector(this, l_vector)
    Return 0
    Return 0
End Function
Function BasicItemView__new_2%(p_itemInterface%, p_vector%)
    Local this%
    BasicItemView__clinit()
    this = jnew(jcid_BasicItemView, jsize_BasicItemView)
    BasicItemView__init_2(this, p_itemInterface, p_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicItemView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_EMPTY_STRING%, l_stringUtil%, l_keySet%, l_node%, l_nameArray%
    Local l_size2%, l_index%, jfirst_N70931%, l_name%, l_value%, l_totalNode%, l_size%, jfirst_N71420%
    Local l_domNodeInterface%, l_customNode%
    l_document = p_document
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(BasicItemView__uget_logUtil(this), jgetf_START(BasicItemView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_hashMap = jm_toHashMap_0(BasicItemView__uget_itemInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_IMAGE(BasicItemView__uget_basicItemData(this)), l_EMPTY_STRING)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_createElement_1__hS(l_document, jgetf_ITEM(BasicItemView__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(l_nameArray)
    l_index = 0
    jfirst_N70931 = 1
    Repeat
        If (Not jfirst_N70931) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70931 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        l_name = jr_aget(l_nameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(l_hashMap, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hS(l_stringUtil, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_TOTAL(BasicItemView__uget_basicItemData(this)), jm_toString_0(jm_getTotal_0(BasicItemView__uget_itemInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_totalNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(BasicItemView__uget_vector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71420 = 1
    Repeat
        If (Not jfirst_N71420) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71420 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_domNodeInterface = jm_get_1__hI(BasicItemView__uget_vector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_customNode = jm_toXmlNode_1__hO(l_domNodeInterface, l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_node, l_customNode)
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
Function BasicItemView__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicItemView__m_view_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_9bed7bde36131d90 "toXmlNode"

