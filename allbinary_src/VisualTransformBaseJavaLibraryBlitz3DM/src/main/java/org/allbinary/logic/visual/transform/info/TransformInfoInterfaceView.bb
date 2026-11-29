; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoInterfaceView extends Object implements DomNodeInterface
; jfield TransformInfoInterfaceView transformInfoInterface
Global TransformInfoInterfaceView__sinit% = 0
Function TransformInfoInterfaceView__clinit%()
    If (TransformInfoInterfaceView__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoInterfaceView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoInterfaceView__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoInterfaceView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoInterfaceView__initFields(this)
    TransformInfoInterfaceView__uset_transformInfoInterface(this, l_transformInfoInterface)
    Return 0
    Return 0
End Function
Function TransformInfoInterfaceView__new_1%(p_transformInfoInterface%)
    Local this%
    TransformInfoInterfaceView__clinit()
    this = jnew(jcid_TransformInfoInterfaceView, jsize_TransformInfoInterfaceView)
    TransformInfoInterfaceView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoInterfaceView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createNameValueNodes_3__hOSU(l_document, jgetf_NAME(TransformInfoData__s_getInstance_0()), jm_toHashMap_0(TransformInfoInterfaceView__uget_transformInfoInterface(this)))
    Return 0
    Return 0
End Function

