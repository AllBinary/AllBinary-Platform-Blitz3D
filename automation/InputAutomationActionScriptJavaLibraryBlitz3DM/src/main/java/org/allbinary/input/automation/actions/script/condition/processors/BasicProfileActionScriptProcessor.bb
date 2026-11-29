; jpackage org.allbinary.input.automation.actions.script.condition.processors
; jclass BasicProfileActionScriptProcessor extends ProfileActionScriptItem implements ProfileActionScriptProcessorInterface
Global BasicProfileActionScriptProcessor__sinit% = 0
Function BasicProfileActionScriptProcessor__clinit%()
    If (BasicProfileActionScriptProcessor__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptProcessor__sinit = 1
    ProfileActionScriptItem__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessor__init_2%(this%, p_label%, p_node%)
    Local l_label%, l_node%
    l_label = p_label
    l_node = p_node
    ProfileActionScriptItem__init_2(this, l_label, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessor__new_2%(p_label%, p_node%)
    Local this%
    BasicProfileActionScriptProcessor__clinit()
    this = jnew(jcid_BasicProfileActionScriptProcessor, jsize_BasicProfileActionScriptProcessor)
    BasicProfileActionScriptProcessor__init_2(this, p_label, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptProcessor__init_1%(this%, p_label%)
    Local l_label%
    l_label = p_label
    ProfileActionScriptItem__init_1(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessor__new_1%(p_label%)
    Local this%
    BasicProfileActionScriptProcessor__clinit()
    this = jnew(jcid_BasicProfileActionScriptProcessor, jsize_BasicProfileActionScriptProcessor)
    BasicProfileActionScriptProcessor__init_1(this, p_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptProcessor__m_actionPerformed_1__pO%(this%, p_actionEvent%)
    Local l_actionEvent%, l_profileActionScriptConditionInterface%
    l_actionEvent = p_actionEvent
    ProfileActionScriptItem__m_actionPerformed_1__hO(this, l_actionEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptProcessor__uget_DELETE(this)) = 0) Then
        If jisa(jclass(jm_getParent_0(this)), jcid_ProfileActionScriptConditionInterface) Then
            l_profileActionScriptConditionInterface = jm_getParent_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_removeProcessor_1__hO(l_profileActionScriptConditionInterface, this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_updateJTree_0(jm_getJTreeInterface_0(JTreeInterfaceFactory__s_getInstance_0()))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptProcessor__m_toXmlNode_1__pO%(this%, p_document%)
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

