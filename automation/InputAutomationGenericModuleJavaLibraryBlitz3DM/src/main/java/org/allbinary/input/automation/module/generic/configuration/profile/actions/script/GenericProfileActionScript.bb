; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
; jclass GenericProfileActionScript extends DefaultMutableTreeNode implements ProfileActionScriptNodeInterface
; jfield GenericProfileActionScript logUtil commonStrings genericProfileActionJPanel profileActionConditionInterfaceVector
Global GenericProfileActionScript__sinit% = 0
Global GenericProfileActionScript__sv_NAME% = 0
Function GenericProfileActionScript__sget_NAME%()
    GenericProfileActionScript__clinit()
    Return GenericProfileActionScript__sv_NAME
    Return 0
End Function
Function GenericProfileActionScript__sset_NAME%(v%)
    GenericProfileActionScript__clinit()
    GenericProfileActionScript__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfileActionScript__clinit%()
    If (GenericProfileActionScript__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScript__sinit = 1
    DefaultMutableTreeNode__clinit()
    GenericProfileActionScript__sv_NAME = jr_str(jls_fa03eb688ad8aa1d)
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__initFields%(this%)
    GenericProfileActionScript__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScript__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__init_2%(this%, p_genericProfileActionJPanel%, p_node%)
    Local l_genericProfileActionJPanel%, l_node%, l_actionScriptNode%, l_nodeList%, l_index%
    Local jfirst_N70421%, l_actionConditionNode%
    l_genericProfileActionJPanel = p_genericProfileActionJPanel
    l_node = p_node
    DefaultMutableTreeNode__init_1(this, GenericProfileActionScript__uget_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScript__initFields(this)
    GenericProfileActionScript__uset_genericProfileActionJPanel(this, l_genericProfileActionJPanel)
    jm_setProfileActionConditionInterfaceVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionScriptNode = DomSearchHelper__s_getNode_2__hSU(GenericProfileActionData__sget_SCRIPT(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionScriptNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionScriptNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N70421 = 1
        Repeat
            If (Not jfirst_N70421) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70421 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_actionConditionNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getNodeType_0(l_actionConditionNode) = Node__sget_ELEMENT_NODE()) Then
                jm_addCondition_1__hU(this, ProfileActionScriptConditionFactory__s_getInstance_1__hO(l_actionConditionNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_6ee7ae9672c4f221)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__new_2%(p_genericProfileActionJPanel%, p_node%)
    Local this%
    GenericProfileActionScript__clinit()
    this = jnew(jcid_GenericProfileActionScript, jsize_GenericProfileActionScript)
    GenericProfileActionScript__init_2(this, p_genericProfileActionJPanel, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionScript__init_1%(this%, p_genericProfileActionJPanel%)
    Local l_genericProfileActionJPanel%
    l_genericProfileActionJPanel = p_genericProfileActionJPanel
    DefaultMutableTreeNode__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScript__initFields(this)
    GenericProfileActionScript__uset_genericProfileActionJPanel(this, l_genericProfileActionJPanel)
    jm_setProfileActionConditionInterfaceVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__new_1%(p_genericProfileActionJPanel%)
    Local this%
    GenericProfileActionScript__clinit()
    this = jnew(jcid_GenericProfileActionScript, jsize_GenericProfileActionScript)
    GenericProfileActionScript__init_1(this, p_genericProfileActionJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionScript__m_addCondition_1__pO%(this%, p_profileActionScriptNodeInterface%)
    Local l_profileActionScriptNodeInterface%
    l_profileActionScriptNodeInterface = p_profileActionScriptNodeInterface
    jm_putF_3__hSOS(GenericProfileActionScript__uget_logUtil(this), jgetf_START(GenericProfileActionScript__uget_commonStrings(this)), this, jr_str(jls_67c1d530ecbe485c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getProfileActionConditionInterfaceVector_0(this), l_profileActionScriptNodeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(this, l_profileActionScriptNodeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__m_removeCondition_1__pO%(this%, p_profileActionScriptNodeInterface%)
    Local l_profileActionScriptNodeInterface%
    l_profileActionScriptNodeInterface = p_profileActionScriptNodeInterface
    jm_putF_3__hSOS(GenericProfileActionScript__uget_logUtil(this), jgetf_START(GenericProfileActionScript__uget_commonStrings(this)), this, jr_str(jls_ac5488066b8181e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(jm_getProfileActionConditionInterfaceVector_0(this), l_profileActionScriptNodeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(this, l_profileActionScriptNodeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileActionScript__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__m_getProfileActionConditionInterfaceVector_0%(this%)
    Return GenericProfileActionScript__uget_profileActionConditionInterfaceVector(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__m_setProfileActionConditionInterfaceVector_1__pO%(this%, p_profileActionConditionInterfaceVector%)
    Local l_profileActionConditionInterfaceVector%
    l_profileActionConditionInterfaceVector = p_profileActionConditionInterfaceVector
    GenericProfileActionScript__uset_profileActionConditionInterfaceVector(this, l_profileActionConditionInterfaceVector)
    Return 0
    Return 0
End Function
Function GenericProfileActionScript__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_vector%, l_size%, l_index%, jfirst_N71570%, l_profileActionConditionInterface%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfileActionData__sget_SCRIPT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getProfileActionConditionInterfaceVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71570 = 1
    Repeat
        If (Not jfirst_N71570) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71570 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_profileActionConditionInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_profileActionConditionInterface, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_67c1d530ecbe485c "addCondition"
; jstr jls_6ee7ae9672c4f221 "Profile Action Script Node Null"
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_ac5488066b8181e2 "removeCondition"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_fa03eb688ad8aa1d "Root"

