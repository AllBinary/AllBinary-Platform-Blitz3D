; jpackage org.allbinary.logic.visual.transform.info.dom
; jclass TransformInfoPropertiesDocument extends Object
; jfield TransformInfoPropertiesDocument logUtil document
Global TransformInfoPropertiesDocument__sinit% = 0
Function TransformInfoPropertiesDocument__clinit%()
    If (TransformInfoPropertiesDocument__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoPropertiesDocument__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesDocument__initFields%(this%)
    TransformInfoPropertiesDocument__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesDocument__init_1%(this%, p_filePath%)
    Local l_filePath%, l_xmlFile%
    l_filePath = p_filePath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoPropertiesDocument__initFields(this)
    l_xmlFile = AbFile__s_createAbFile_1__hS(l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoPropertiesDocument__uset_document(this, DomDocumentFileHelper__s_createDocument_1__hO(l_xmlFile))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoPropertiesDocument__new_1%(p_filePath%)
    Local this%
    TransformInfoPropertiesDocument__clinit()
    this = jnew(jcid_TransformInfoPropertiesDocument, jsize_TransformInfoPropertiesDocument)
    TransformInfoPropertiesDocument__init_1(this, p_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoPropertiesDocument__m_toTransformInfoPropertiesHashMap_0%(this%)
    Local l_transformInfoPropertiesHashMap%, l_transformInfosNode%, l_transformInfosChildNodeList%
    Local l_transformInfoNodeVector%, l_size%, l_node%, l_transformInfoProperties%, l_index%
    Local jfirst_N71845%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_transformInfoPropertiesHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfosNode = jm_item_1__hI(jm_getElementsByTagName_1__hS(TransformInfoPropertiesDocument__uget_document(this), jgetf_NAME(TransformInfosData__s_getInstance_0())), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfosChildNodeList = jm_getChildNodes_0(l_transformInfosNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoNodeVector = DomSearchHelper__s_getAllNodes_2__hSO(jgetf_NAME(TransformInfoData__s_getInstance_0()), l_transformInfosChildNodeList)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfoPropertiesDocument__uget_logUtil(this), jr_concat(jr_str(jls_2f6f54de6330ef5d), jr_strOfLong(jm_size_0(l_transformInfoNodeVector))), this, jr_str(jls_1689cb76a887259e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_size = jm_size_0(l_transformInfoNodeVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_node = 0
        l_transformInfoProperties = 0
        l_index = 0
        jfirst_N71845 = 1
        Repeat
            If (Not jfirst_N71845) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71845 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_node = jm_get_1__hI(l_transformInfoNodeVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_transformInfoProperties = jm_getInstance_1__hO(TransformInfoPropertiesFactory__s_getInstance_0(), l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSO(l_transformInfoPropertiesHashMap, jm_getName_0(l_transformInfoProperties), l_transformInfoProperties)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_transformInfoPropertiesHashMap
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(TransformInfoPropertiesDocument__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1689cb76a887259e), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1689cb76a887259e "toTransformInfoPropertiesHashMap()"
; jstr jls_2f6f54de6330ef5d "Size: "

