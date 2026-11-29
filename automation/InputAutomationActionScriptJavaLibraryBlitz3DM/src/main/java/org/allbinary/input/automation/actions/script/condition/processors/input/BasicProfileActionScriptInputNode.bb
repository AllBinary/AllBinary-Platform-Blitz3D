; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass BasicProfileActionScriptInputNode extends Object
Global BasicProfileActionScriptInputNode__sinit% = 0
Function BasicProfileActionScriptInputNode__clinit%()
    If (BasicProfileActionScriptInputNode__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptInputNode__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInputNode__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInputNode__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptInputNode__initFields(this)
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(GenericProfileActionScriptInputData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInputNode__new_1%(p_node%)
    Local this%
    BasicProfileActionScriptInputNode__clinit()
    this = jnew(jcid_BasicProfileActionScriptInputNode, jsize_BasicProfileActionScriptInputNode)
    BasicProfileActionScriptInputNode__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptInputNode__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptInputNode__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInputNode__new_0%()
    Local this%
    BasicProfileActionScriptInputNode__clinit()
    this = jnew(jcid_BasicProfileActionScriptInputNode, jsize_BasicProfileActionScriptInputNode)
    BasicProfileActionScriptInputNode__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptInputNode__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfileActionScriptInputData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

