; jpackage org.allbinary.data.tree.dom
; jclass ModDomHelper extends Object
Global ModDomHelper__sinit% = 0
Function ModDomHelper__clinit%()
    If (ModDomHelper__sinit <> 0) Then
        Return 0
    EndIf
    ModDomHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ModDomHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function ModDomHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ModDomHelper__initFields(this)
    Return 0
    Return 0
End Function
Function ModDomHelper__new_0%()
    Local this%
    ModDomHelper__clinit()
    this = jnew(jcid_ModDomHelper, jsize_ModDomHelper)
    ModDomHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ModDomHelper__s_createTextNode_3__pOSS%(p_document%, p_name%, p_text%)
    Local l_document%, l_name%, l_text%, l_newValueNode%, l_newValueTextNode%
    ModDomHelper__clinit()
    l_document = p_document
    l_name = p_name
    l_text = p_text
    l_newValueNode = jm_createElement_1__hS(l_document, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newValueTextNode = jm_createTextNode_1__hS(l_document, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_newValueNode, l_newValueTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newValueNode
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createValueNode_2__pOS%(p_document%, p_text%)
    Local l_document%, l_text%
    ModDomHelper__clinit()
    l_document = p_document
    l_text = p_text
    Return ModDomHelper__s_createTextNode_3__hOSS(l_document, DomData__sget_VALUE(), l_text)
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameNode_2__pOS%(p_document%, p_text%)
    Local l_document%, l_text%
    ModDomHelper__clinit()
    l_document = p_document
    l_text = p_text
    Return ModDomHelper__s_createTextNode_3__hOSS(l_document, DomData__sget_NAME(), l_text)
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createIndexNode_2__pOI%(p_document%, p_index%)
    Local l_document%, l_index%
    ModDomHelper__clinit()
    l_document = p_document
    l_index = p_index
    Return ModDomHelper__s_createTextNode_3__hOSS(l_document, DomData__sget_INDEX(), jm_toString_0(Integer__new_1(l_index)))
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameValueNodes_4__pOSSS%(p_document%, p_elementName%, p_nameText%, p_valueText%)
    Local l_document%, l_elementName%, l_nameText%, l_valueText%, l_newNode%
    ModDomHelper__clinit()
    l_document = p_document
    l_elementName = p_elementName
    l_nameText = p_nameText
    l_valueText = p_valueText
    l_newNode = jm_createElement_1__hS(l_document, l_elementName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_newNode, ModDomHelper__s_createNameNode_2__hOS(l_document, l_nameText))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_newNode, ModDomHelper__s_createValueNode_2__hOS(l_document, l_valueText))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newNode
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameValueNodes_3__pOSS%(p_document%, p_elementNameAndNameText%, p_valueText%)
    Local l_document%, l_elementNameAndNameText%, l_valueText%, l_newNode%
    ModDomHelper__clinit()
    l_document = p_document
    l_elementNameAndNameText = p_elementNameAndNameText
    l_valueText = p_valueText
    l_newNode = ModDomHelper__s_createNameValueNodes_4__hOSSS(l_document, l_elementNameAndNameText, l_elementNameAndNameText, l_valueText)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newNode
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameValueIndexNodes_4__pOSIS%(p_document%, p_elementNameAndNameText%, p_index%, p_valueText%)
    Local l_document%, l_elementNameAndNameText%, l_index%, l_valueText%, l_newNode%
    ModDomHelper__clinit()
    l_document = p_document
    l_elementNameAndNameText = p_elementNameAndNameText
    l_index = p_index
    l_valueText = p_valueText
    l_newNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_elementNameAndNameText, l_valueText)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_newNode, ModDomHelper__s_createIndexNode_2__hOI(l_document, l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newNode
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameValueNodes_3__pOSO%(p_document%, p_rootNode%, p_hashMap%)
    Local l_document%, l_rootNode%, l_hashMap%, l_node%
    ModDomHelper__clinit()
    l_document = p_document
    l_rootNode = p_rootNode
    l_hashMap = p_hashMap
    l_node = jm_createElement_1__hS(l_document, l_rootNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModDomHelper__s_createNameValueNodes_3__hOOO(l_document, l_node, l_hashMap)
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameValueNodes_3__pOOO%(p_document%, p_node%, p_hashMap%)
    Local l_document%, l_node%, l_hashMap%, l_stringUtil%, l_keySet%, l_keyArray%, l_size%, l_i%
    Local jfirst_N69600%, l_objectKey%, l_name%, l_anyType%, l_value%
    ModDomHelper__clinit()
    l_document = p_document
    l_node = p_node
    l_hashMap = p_hashMap
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_i = 0
    jfirst_N69600 = 1
    Repeat
        If (Not jfirst_N69600) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N69600 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_objectKey = jr_aget(l_keyArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_name = l_objectKey
        l_anyType = jm_get_1__hO(l_hashMap, l_objectKey)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_anyType = 0) Then
            l_value = jgetf_EMPTY_STRING(l_stringUtil)
            jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf jisa(jclass(l_anyType), jcid_String) Then
            l_value = jm_getNonNull_1__hO(l_stringUtil, l_anyType)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf jisa(jclass(l_anyType), jcid_HashMap) Then
            jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, l_name, l_hashMap))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_95af610cc90d9254), ClassUtil__s_viewAll_2__hOS(l_anyType, jgetf_NEW_LINE(CommonSeps__s_getInstance_0())))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNameValueNodes_4__pOSSO%(p_document%, p_rootNodeName%, p_duplicateNodeName%, p_valueVector%)
    Local l_document%, l_rootNodeName%, l_duplicateNodeName%, l_valueVector%, l_stringUtil%
    Local l_node%, l_size%, l_i%, jfirst_N70579%, l_value%
    ModDomHelper__clinit()
    l_document = p_document
    l_rootNodeName = p_rootNodeName
    l_duplicateNodeName = p_duplicateNodeName
    l_valueVector = p_valueVector
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_createElement_1__hS(l_document, l_rootNodeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_valueVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N70579 = 1
    Repeat
        If (Not jfirst_N70579) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N70579 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hI(l_valueVector, l_i))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_duplicateNodeName, l_value))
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
Function ModDomHelper__s_createNameValueIndexNodes_4__pOSSO%(p_document%, p_rootNodeName%, p_duplicateNodeName%, p_valueVector%)
    Local l_document%, l_rootNodeName%, l_duplicateNodeName%, l_valueVector%, l_stringUtil%
    Local l_node%, l_size%, l_index%, jfirst_N71072%, l_value%
    ModDomHelper__clinit()
    l_document = p_document
    l_rootNodeName = p_rootNodeName
    l_duplicateNodeName = p_duplicateNodeName
    l_valueVector = p_valueVector
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_createElement_1__hS(l_document, l_rootNodeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_valueVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71072 = 1
    Repeat
        If (Not jfirst_N71072) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71072 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hI(l_valueVector, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueIndexNodes_4__hOSIS(l_document, l_duplicateNodeName, l_index, l_value))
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
Function ModDomHelper__s_createNodeWithValueNodes_3__pOSO%(p_document%, p_rootNode%, p_hashMap%)
    Local l_document%, l_rootNode%, l_hashMap%, l_node%
    ModDomHelper__clinit()
    l_document = p_document
    l_rootNode = p_rootNode
    l_hashMap = p_hashMap
    l_node = jm_createElement_1__hS(l_document, l_rootNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModDomHelper__s_createNodeWithValueNodes_3__hOOO(l_document, l_node, l_hashMap)
    Return 0
    Return 0
End Function
Function ModDomHelper__s_createNodeWithValueNodes_3__pOOO%(p_document%, p_node%, p_hashMap%)
    Local l_document%, l_node%, l_hashMap%, l_stringUtil%, l_keySet%, l_keyArray%, l_size%, l_i%
    Local jfirst_N71810%, l_name%, l_anyType%, l_value%
    ModDomHelper__clinit()
    l_document = p_document
    l_node = p_node
    l_hashMap = p_hashMap
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_i = 0
    jfirst_N71810 = 1
    Repeat
        If (Not jfirst_N71810) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N71810 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_name = jr_aget(l_keyArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hS(l_hashMap, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hO(l_stringUtil, l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createTextNode_3__hOSS(l_document, l_name, l_value))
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
; jstr jls_95af610cc90d9254 "HashMap value is the wrong instance and is: "

