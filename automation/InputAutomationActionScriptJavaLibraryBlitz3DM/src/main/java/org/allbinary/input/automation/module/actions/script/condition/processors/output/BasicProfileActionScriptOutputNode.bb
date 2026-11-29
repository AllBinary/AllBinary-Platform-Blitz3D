; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass BasicProfileActionScriptOutputNode extends Object
Global BasicProfileActionScriptOutputNode__sinit% = 0
Function BasicProfileActionScriptOutputNode__clinit%()
    If (BasicProfileActionScriptOutputNode__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptOutputNode__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutputNode__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutputNode__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptOutputNode__initFields(this)
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(GenericProfileActionScriptOutputData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutputNode__new_1%(p_node%)
    Local this%
    BasicProfileActionScriptOutputNode__clinit()
    this = jnew(jcid_BasicProfileActionScriptOutputNode, jsize_BasicProfileActionScriptOutputNode)
    BasicProfileActionScriptOutputNode__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptOutputNode__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptOutputNode__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutputNode__new_0%()
    Local this%
    BasicProfileActionScriptOutputNode__clinit()
    this = jnew(jcid_BasicProfileActionScriptOutputNode, jsize_BasicProfileActionScriptOutputNode)
    BasicProfileActionScriptOutputNode__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptOutputNode__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfileActionScriptOutputData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

