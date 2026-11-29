; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass BasicProfileActionScriptOutput extends BasicProfileActionScriptProcessor implements ProfileActionScriptOutputInterface
Global BasicProfileActionScriptOutput__sinit% = 0
Function BasicProfileActionScriptOutput__clinit%()
    If (BasicProfileActionScriptOutput__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptOutput__sinit = 1
    BasicProfileActionScriptProcessor__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutput__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutput__init_2%(this%, p_label%, p_node%)
    Local l_label%, l_node%
    l_label = p_label
    l_node = p_node
    BasicProfileActionScriptProcessor__init_2(this, l_label, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptOutput__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutput__new_2%(p_label%, p_node%)
    Local this%
    BasicProfileActionScriptOutput__clinit()
    this = jnew(jcid_BasicProfileActionScriptOutput, jsize_BasicProfileActionScriptOutput)
    BasicProfileActionScriptOutput__init_2(this, p_label, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptOutput__init_1%(this%, p_label%)
    Local l_label%
    l_label = p_label
    BasicProfileActionScriptProcessor__init_1(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptOutput__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptOutput__new_1%(p_label%)
    Local this%
    BasicProfileActionScriptOutput__clinit()
    this = jnew(jcid_BasicProfileActionScriptOutput, jsize_BasicProfileActionScriptOutput)
    BasicProfileActionScriptOutput__init_1(this, p_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptOutput__m_toXmlNode_1__pO%(this%, p_document%)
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

