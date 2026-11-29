; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoPropertiesFactory extends Object
; jfield TransformInfoPropertiesFactory logUtil
Global TransformInfoPropertiesFactory__sinit% = 0
Global TransformInfoPropertiesFactory__sv_instance% = 0
Function TransformInfoPropertiesFactory__sget_instance%()
    TransformInfoPropertiesFactory__clinit()
    Return TransformInfoPropertiesFactory__sv_instance
    Return 0
End Function
Function TransformInfoPropertiesFactory__sset_instance%(v%)
    TransformInfoPropertiesFactory__clinit()
    TransformInfoPropertiesFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoPropertiesFactory__clinit%()
    If (TransformInfoPropertiesFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoPropertiesFactory__sinit = 1
    Object__clinit()
    TransformInfoPropertiesFactory__sv_instance = TransformInfoPropertiesFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesFactory__initFields%(this%)
    TransformInfoPropertiesFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesFactory__s_getInstance_0%()
    TransformInfoPropertiesFactory__clinit()
    Return TransformInfoPropertiesFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoPropertiesFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesFactory__new_0%()
    Local this%
    TransformInfoPropertiesFactory__clinit()
    this = jnew(jcid_TransformInfoPropertiesFactory, jsize_TransformInfoPropertiesFactory)
    TransformInfoPropertiesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoPropertiesFactory__m_getInstance_1__pO%(this%, p_node%)
    Local l_node%, l_transformInfoChildNodeList%, l_transformInfoData%, l_attributes%, l_attrNode%
    Local l_name%, l_labelNode%, l_label%, l_descriptionNode%, l_description%, l_objectFileNode%
    Local l_objectFileName%, l_objectConfigFileNode%, l_objectConfigFileName%, l_templateFileNode%
    Local l_templateFileName%, l_transformInfoProperties%
    l_node = p_node
    l_transformInfoChildNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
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
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoPropertiesFactory__uget_logUtil(this), jr_concat(jr_concat(jgetf_NEXT(CommonLabels__s_getInstance_0()), jr_str(jls_8da93ff9248c8a26)), l_name), this, jr_str(jls_1689cb76a887259e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_labelNode = DomSearchHelper__s_getNodeNoThrow_2__hSO(jgetf_LABEL(l_transformInfoData), l_transformInfoChildNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_label = DomNodeHelper__s_getTextNodesValue_1__hO(l_labelNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_label = 0) Then
        l_label = l_name
    EndIf
    l_descriptionNode = DomSearchHelper__s_getNode_2__hSO(jgetf_DESCRIPTION(l_transformInfoData), l_transformInfoChildNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_description = DomNodeHelper__s_getTextNodesValue_1__hO(l_descriptionNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectFileNode = DomSearchHelper__s_getNode_2__hSO(jgetf_OBJECTFILENAME(l_transformInfoData), l_transformInfoChildNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_objectFileNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfigFileNode = DomSearchHelper__s_getNode_2__hSO(jgetf_OBJECTCONFIGFILENAME(l_transformInfoData), l_transformInfoChildNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfigFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_objectConfigFileNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_templateFileNode = DomSearchHelper__s_getNode_2__hSO(jgetf_TEMPLATEFILENAME(l_transformInfoData), l_transformInfoChildNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_templateFileName = DomNodeHelper__s_getTextNodeValue_1__hO(l_templateFileNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_transformInfoProperties = TransformInfoProperties__new_6(l_name, l_label, l_description, l_objectFileName, l_objectConfigFileName, l_templateFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_transformInfoProperties
    Return 0
    Return 0
End Function
; jstr jls_1689cb76a887259e "toTransformInfoPropertiesHashMap()"
; jstr jls_8da93ff9248c8a26 " View Name: "

