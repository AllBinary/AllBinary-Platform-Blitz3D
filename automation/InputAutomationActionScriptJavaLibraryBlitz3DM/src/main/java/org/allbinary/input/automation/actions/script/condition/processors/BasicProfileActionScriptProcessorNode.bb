; jpackage org.allbinary.input.automation.actions.script.condition.processors
; jclass BasicProfileActionScriptProcessorNode extends Object
Global BasicProfileActionScriptProcessorNode__sinit% = 0
Function BasicProfileActionScriptProcessorNode__clinit%()
    If (BasicProfileActionScriptProcessorNode__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptProcessorNode__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessorNode__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessorNode__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptProcessorNode__initFields(this)
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(GenericProfileActionScriptProcessorData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessorNode__new_1%(p_node%)
    Local this%
    BasicProfileActionScriptProcessorNode__clinit()
    this = jnew(jcid_BasicProfileActionScriptProcessorNode, jsize_BasicProfileActionScriptProcessorNode)
    BasicProfileActionScriptProcessorNode__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptProcessorNode__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptProcessorNode__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessorNode__new_0%()
    Local this%
    BasicProfileActionScriptProcessorNode__clinit()
    this = jnew(jcid_BasicProfileActionScriptProcessorNode, jsize_BasicProfileActionScriptProcessorNode)
    BasicProfileActionScriptProcessorNode__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptProcessorNode__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfileActionScriptProcessorData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

