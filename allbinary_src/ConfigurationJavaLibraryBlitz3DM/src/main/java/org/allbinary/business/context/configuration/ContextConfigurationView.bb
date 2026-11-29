; jpackage org.allbinary.business.context.configuration
; jclass ContextConfigurationView extends Object implements DomNodeInterface
; jfield ContextConfigurationView contextConfigurationInterface
Global ContextConfigurationView__sinit% = 0
Function ContextConfigurationView__clinit%()
    If (ContextConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    ContextConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ContextConfigurationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function ContextConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_childNodeList%, l_emailConfigurationNode%, l_emailServerConfigurationView%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationView__initFields(this)
    l_childNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationView__uset_contextConfigurationInterface(this, ContextConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailConfigurationNode = DomSearchHelper__s_getNode_2__hSO(EmailServerConfigurationData__sget_NAME(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailServerConfigurationView = EmailServerConfigurationView__new_1(l_emailConfigurationNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEmailServerConfigurationInterface_1__hO(ContextConfigurationView__uget_contextConfigurationInterface(this), jm_getEmailConfigurationInterface_0(l_emailServerConfigurationView))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ContextConfigurationView__new_1%(p_node%)
    Local this%
    ContextConfigurationView__clinit()
    this = jnew(jcid_ContextConfigurationView, jsize_ContextConfigurationView)
    ContextConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfigurationView__init_b_1%(this%, p_contextConfigurationInterface%)
    Local l_contextConfigurationInterface%
    l_contextConfigurationInterface = p_contextConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationView__initFields(this)
    ContextConfigurationView__uset_contextConfigurationInterface(this, l_contextConfigurationInterface)
    Return 0
    Return 0
End Function
Function ContextConfigurationView__new_b_1%(p_contextConfigurationInterface%)
    Local this%
    ContextConfigurationView__clinit()
    this = jnew(jcid_ContextConfigurationView, jsize_ContextConfigurationView)
    ContextConfigurationView__init_b_1(this, p_contextConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfigurationView__m_getContextConfigurationInterface_0%(this%)
    Return ContextConfigurationView__uget_contextConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function ContextConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_emailServerConfigurationView%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(ContextConfigurationData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailServerConfigurationView = EmailServerConfigurationView__new_1(jm_getEmailServerConfigurationInterface_0(jm_getContextConfigurationInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_emailServerConfigurationView, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

