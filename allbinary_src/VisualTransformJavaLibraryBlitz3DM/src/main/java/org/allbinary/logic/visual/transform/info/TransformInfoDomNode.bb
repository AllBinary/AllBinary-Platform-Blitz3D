; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoDomNode extends Object
; jfield TransformInfoDomNode logUtil transformInfoInterface mappedName
Global TransformInfoDomNode__sinit% = 0
Function TransformInfoDomNode__clinit%()
    If (TransformInfoDomNode__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNode__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__initFields%(this%)
    TransformInfoDomNode__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__init_1%(this%, p_node%)
    Local l_node%, l_transformInfoData%, l_attributes%, l_attrNode%, l_name%, l_nodeList%, l_stringBuffer%
    Local l_objectFileNameNode%, l_objectFileName%, l_objectConfigFileNameNode%, l_objectConfigFileName%
    Local l_templateFileNameNode%, l_templateFileName%, l_dataFileNameNode%, l_dataFileName%
    Local l_templateAttrNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNode__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoDomNode__uget_logUtil(this), jr_concat(jr_str(jls_c95951b3bbd48b35), jr_strOf(jm_getNodeName_0(l_node))), this, jr_str(jls_7e98ca28f380508d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoData = TransformInfoData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attributes = jm_getAttributes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attrNode = jm_getNamedItem_1__hS(l_attributes, jgetf_NAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = jm_getValue_0(l_attrNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getLength_0(l_nodeList) > 1) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_db151ea4e06c0614))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_name)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_8d002072094958c2))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hU(l_stringBuffer, jm_getLength_0(l_nodeList))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_e90825218f49ae92))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(TransformInfoDomNode__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f8efe0f82d0a092a))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_objectFileNameNode = DomSearchHelper__s_getNode_2__hSO(jgetf_OBJECTFILENAME(l_transformInfoData), l_nodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_objectFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_objectFileNameNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_objectConfigFileNameNode = DomSearchHelper__s_getNode_2__hSO(jgetf_OBJECTCONFIGFILENAME(l_transformInfoData), l_nodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_objectConfigFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_objectConfigFileNameNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_templateFileNameNode = DomSearchHelper__s_getNode_2__hSO(jgetf_TEMPLATEFILENAME(l_transformInfoData), l_nodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_templateFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_templateFileNameNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_dataFileNameNode = DomSearchHelper__s_getNode_2__hSO(jgetf_DATAFILENAME(l_transformInfoData), l_nodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_dataFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_dataFileNameNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        TransformInfoDomNode__uset_transformInfoInterface(this, TransformInfo__new_5(l_name, l_objectFileName, l_objectConfigFileName, l_templateFileName, l_dataFileName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c5165598ed7ca251))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_name)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_8d002072094958c2))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hU(l_stringBuffer, jm_getLength_0(l_nodeList))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_e90825218f49ae92))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(TransformInfoDomNode__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f8efe0f82d0a092a))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        TransformInfoDomNode__uset_transformInfoInterface(this, TransformInfo__new_1(l_name))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_templateAttrNode = jm_getNamedItem_1__hS(l_attributes, jgetf_MAPPED(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_templateAttrNode <> 0) Then
        TransformInfoDomNode__uset_mappedName(this, jm_getValue_0(l_templateAttrNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        TransformInfoDomNode__uset_mappedName(this, jm_getName_0(jm_getTransformInfoInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__new_1%(p_node%)
    Local this%
    TransformInfoDomNode__clinit()
    this = jnew(jcid_TransformInfoDomNode, jsize_TransformInfoDomNode)
    TransformInfoDomNode__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNode__init_b_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNode__initFields(this)
    TransformInfoDomNode__uset_transformInfoInterface(this, l_transformInfoInterface)
    TransformInfoDomNode__uset_mappedName(this, jm_getName_0(l_transformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__new_b_1%(p_transformInfoInterface%)
    Local this%
    TransformInfoDomNode__clinit()
    this = jnew(jcid_TransformInfoDomNode, jsize_TransformInfoDomNode)
    TransformInfoDomNode__init_b_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNode__init_2%(this%, p_transformInfoInterface%, p_mappedName%)
    Local l_transformInfoInterface%, l_mappedName%
    l_transformInfoInterface = p_transformInfoInterface
    l_mappedName = p_mappedName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNode__initFields(this)
    TransformInfoDomNode__uset_transformInfoInterface(this, l_transformInfoInterface)
    TransformInfoDomNode__uset_mappedName(this, l_mappedName)
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__new_2%(p_transformInfoInterface%, p_mappedName%)
    Local this%
    TransformInfoDomNode__clinit()
    this = jnew(jcid_TransformInfoDomNode, jsize_TransformInfoDomNode)
    TransformInfoDomNode__init_2(this, p_transformInfoInterface, p_mappedName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNode__init_b_2%(this%, p_name%, p_mappedName%)
    Local l_name%, l_mappedName%
    l_name = p_name
    l_mappedName = p_mappedName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNode__initFields(this)
    TransformInfoDomNode__uset_transformInfoInterface(this, TransformInfo__new_1(l_name))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNode__uset_mappedName(this, l_mappedName)
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__new_b_2%(p_name%, p_mappedName%)
    Local this%
    TransformInfoDomNode__clinit()
    this = jnew(jcid_TransformInfoDomNode, jsize_TransformInfoDomNode)
    TransformInfoDomNode__init_b_2(this, p_name, p_mappedName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNode__m_getTransformInfoInterface_0%(this%)
    Return TransformInfoDomNode__uget_transformInfoInterface(this)
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__m_getMappedName_0%(this%)
    Return TransformInfoDomNode__uget_mappedName(this)
    Return 0
    Return 0
End Function
Function TransformInfoDomNode__m_getReplaceKey_0%(this%)
    Local l_stringBuffer%, l_key%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d42282aca7fab333))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_841a2d689ad86bd1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2cacc49d5d939a98))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_key = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoDomNode__uget_logUtil(this), jr_concat(jr_str(jls_b9b916c6b64b1db9), l_key), this, jr_str(jls_00af37dc8a17e89c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_key
    Return 0
    Return 0
End Function
; jstr jls_00af37dc8a17e89c "getReplaceKey()"
; jstr jls_2cacc49d5d939a98 "~0022/>"
; jstr jls_7e98ca28f380508d "TransformInfoDomNode(Node node)"
; jstr jls_841a2d689ad86bd1 "body"
; jstr jls_8d002072094958c2 " with "
; jstr jls_b9b916c6b64b1db9 "Component Key: "
; jstr jls_c5165598ed7ca251 "Constructing Partial TransformInfo Node For: "
; jstr jls_c95951b3bbd48b35 "Constructing TransformInfo From TransformInfoDomNode: "
; jstr jls_d42282aca7fab333 "<transform:component name=~0022"
; jstr jls_db151ea4e06c0614 "Constructing Complete TransformInfo Node For: "
; jstr jls_e90825218f49ae92 " children"
; jstr jls_f8efe0f82d0a092a "TransformInfoObjectConfigComponent(Node node)"

