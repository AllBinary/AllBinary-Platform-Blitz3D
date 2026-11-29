; jpackage org.allbinary.input.automation.actions.script.condition
; jclass BasicProfileActionScriptCondition extends ProfileActionScriptItem implements ProfileActionScriptConditionInterface
; jfield BasicProfileActionScriptCondition logUtil profileActionProcessorInterfaceVector profileActionConditionInterfaceVector
Global BasicProfileActionScriptCondition__sinit% = 0
Function BasicProfileActionScriptCondition__clinit%()
    If (BasicProfileActionScriptCondition__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptCondition__sinit = 1
    ProfileActionScriptItem__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__initFields%(this%)
    BasicProfileActionScriptCondition__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__init_2%(this%, p_label%, p_node%)
    Local l_label%, l_node%, l_nodeList%, l_index%, jfirst_N72305%, l_actionItemNode%
    l_label = p_label
    l_node = p_node
    ProfileActionScriptItem__init_2(this, l_label, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptCondition__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72305 = 1
    Repeat
        If (Not jfirst_N72305) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72305 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_actionItemNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getNodeType_0(l_actionItemNode) = Node__sget_ELEMENT_NODE()) Then
            If (jm_compareTo_1__hS(jm_getNodeName_0(l_actionItemNode), GenericProfileActionScriptConditionData__sget_NAME()) = 0) Then
                jm_addCondition_1__hU(this, ProfileActionScriptConditionFactory__s_getInstance_1__hO(l_actionItemNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_actionItemNode), GenericProfileActionScriptInputData__sget_NAME()) = 0) Then
                jm_addProcessor_1__hU(this, ProfileActionScriptInputFactory__s_getInstance_1__hO(l_actionItemNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_actionItemNode), GenericProfileActionScriptOutputData__sget_NAME()) = 0) Then
                jm_addProcessor_1__hU(this, ProfileActionScriptOutputFactory__s_getInstance_1__hO(l_actionItemNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__new_2%(p_label%, p_node%)
    Local this%
    BasicProfileActionScriptCondition__clinit()
    this = jnew(jcid_BasicProfileActionScriptCondition, jsize_BasicProfileActionScriptCondition)
    BasicProfileActionScriptCondition__init_2(this, p_label, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_addProcessorNodes_1__pO%(this%, p_node%)
    Local l_node%, l_nodeList%, l_index%, jfirst_N72930%, l_processorActionItemNode%
    l_node = p_node
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72930 = 1
    Repeat
        If (Not jfirst_N72930) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72930 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_processorActionItemNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_processorActionItemNode), GenericProfileActionScriptInputData__sget_NAME()) = 0) Then
            jm_addProcessor_1__hU(this, ProfileActionScriptInputFactory__s_getInstance_1__hO(l_processorActionItemNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_processorActionItemNode), GenericProfileActionScriptOutputData__sget_NAME()) = 0) Then
            jm_addProcessor_1__hU(this, ProfileActionScriptOutputFactory__s_getInstance_1__hO(l_processorActionItemNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__init_1%(this%, p_label%)
    Local l_label%
    l_label = p_label
    ProfileActionScriptItem__init_1(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptCondition__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__new_1%(p_label%)
    Local this%
    BasicProfileActionScriptCondition__clinit()
    this = jnew(jcid_BasicProfileActionScriptCondition, jsize_BasicProfileActionScriptCondition)
    BasicProfileActionScriptCondition__init_1(this, p_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_init_0%(this%)
    jm_setProfileActionProcessorInterfaceVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProfileActionConditionInterfaceVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getJPopupMenu_0(this), jm_getConditionJPopupMenu_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getJPopupMenu_0(this), jm_getInputJPopupMenu_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getJPopupMenu_0(this), jm_getOutputJPopupMenu_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_getConditionJPopupMenu_0%(this%)
    Local l_jMenu%, l_jMenuItemColorAt%, l_jMenuItemAlways%, l_jMenuItemTimeInterval%
    l_jMenu = JMenu__new_1(BasicProfileActionScriptCondition__uget_NEW_CONDITION(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemColorAt = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_COLOR_AT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemAlways = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_ALWAYS(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemTimeInterval = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_TIME_INTERVAL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemColorAt, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemAlways, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemTimeInterval, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemColorAt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemAlways)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemTimeInterval)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_jMenu
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_getInputJPopupMenu_0%(this%)
    Local l_jMenu%, l_jMenuItemKey%, l_jMenuItemMouse%, l_jMenuItemJoystick%
    l_jMenu = JMenu__new_1(BasicProfileActionScriptCondition__uget_NEW_INPUT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemKey = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_KEY_INPUT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemMouse = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_MOUSE_INPUT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemJoystick = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_JOYSTICK_INPUT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemKey, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemMouse, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemJoystick, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemMouse)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemJoystick)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_jMenu
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_getOutputJPopupMenu_0%(this%)
    Local l_jMenu%, l_jMenuItemImage%
    l_jMenu = JMenu__new_1(BasicProfileActionScriptCondition__uget_NEW_OUTPUT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemImage = JMenuItem__new_1(BasicProfileActionScriptCondition__uget_NEW_IMAGE_OUTPUT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemImage, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_jMenu, l_jMenuItemImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_jMenu
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_addProcessor_1__pO%(this%, p_profileActionProcessorInterface%)
    Local l_profileActionProcessorInterface%
    l_profileActionProcessorInterface = p_profileActionProcessorInterface
    jm_putF_3__hSOS(BasicProfileActionScriptCondition__uget_logUtil(this), jgetf_START(BasicProfileActionScriptCondition__uget_commonStrings(this)), this, jr_str(jls_5d77c3ea0fd758fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getProfileActionProcessorInterfaceVector_0(this), l_profileActionProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(this, l_profileActionProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_removeProcessor_1__pO%(this%, p_profileActionProcessorInterface%)
    Local l_profileActionProcessorInterface%
    l_profileActionProcessorInterface = p_profileActionProcessorInterface
    jm_putF_3__hSOS(BasicProfileActionScriptCondition__uget_logUtil(this), jgetf_START(BasicProfileActionScriptCondition__uget_commonStrings(this)), this, jr_str(jls_9ccbf1edb025d5c2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(jm_getProfileActionProcessorInterfaceVector_0(this), l_profileActionProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(this, l_profileActionProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_removeCondition_1__pO%(this%, p_profileActionScriptNodeInterface%)
    Local l_profileActionScriptNodeInterface%
    l_profileActionScriptNodeInterface = p_profileActionScriptNodeInterface
    jm_putF_3__hSOS(BasicProfileActionScriptCondition__uget_logUtil(this), jgetf_START(BasicProfileActionScriptCondition__uget_commonStrings(this)), this, jr_str(jls_ac5488066b8181e2))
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
Function BasicProfileActionScriptCondition__m_addCondition_1__pO%(this%, p_profileActionScriptNodeInterface%)
    Local l_profileActionScriptNodeInterface%
    l_profileActionScriptNodeInterface = p_profileActionScriptNodeInterface
    jm_putF_3__hSOS(BasicProfileActionScriptCondition__uget_logUtil(this), jgetf_START(BasicProfileActionScriptCondition__uget_commonStrings(this)), this, jr_str(jls_67c1d530ecbe485c))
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
Function BasicProfileActionScriptCondition__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_profileActionConditionInterfaceVector%, l_size%, l_index%
    Local jfirst_N75417%, l_profileActionConditionInterface%, l_profileActionProcessorInterfaceVector%
    Local l_size2%, jfirst_N75698%, l_profileActionProcessorInterface%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GenericProfileActionScriptConditionData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_profileActionConditionInterfaceVector = jm_getProfileActionConditionInterfaceVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_profileActionConditionInterfaceVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75417 = 1
    Repeat
        If (Not jfirst_N75417) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75417 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_profileActionConditionInterface = jm_get_1__hI(l_profileActionConditionInterfaceVector, l_index)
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
    l_profileActionProcessorInterfaceVector = jm_getProfileActionProcessorInterfaceVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(l_profileActionProcessorInterfaceVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75698 = 1
    Repeat
        If (Not jfirst_N75698) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75698 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        l_profileActionProcessorInterface = jm_get_1__hI(l_profileActionProcessorInterfaceVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_profileActionProcessorInterface, l_document))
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
Function BasicProfileActionScriptCondition__m_getProfileActionConditionInterfaceVector_0%(this%)
    Return BasicProfileActionScriptCondition__uget_profileActionConditionInterfaceVector(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_setProfileActionConditionInterfaceVector_1__pO%(this%, p_profileActionConditionInterfaceVector%)
    Local l_profileActionConditionInterfaceVector%
    l_profileActionConditionInterfaceVector = p_profileActionConditionInterfaceVector
    BasicProfileActionScriptCondition__uset_profileActionConditionInterfaceVector(this, l_profileActionConditionInterfaceVector)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_actionPerformed_1__pO%(this%, p_actionEvent%)
    Local l_actionEvent%, l_profileActionScriptNodeInterface%, jt_0%, l_e%
    l_actionEvent = p_actionEvent
    Repeat
        ProfileActionScriptItem__m_actionPerformed_1__hO(this, l_actionEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_DELETE(this)) = 0) Then
            If jisa(jclass(jm_getParent_0(this)), jcid_ProfileActionScriptNodeInterface) Then
                l_profileActionScriptNodeInterface = jm_getParent_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeCondition_1__hO(l_profileActionScriptNodeInterface, this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_updateJTree_0(jm_getJTreeInterface_0(JTreeInterfaceFactory__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        ElseIf (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_NEW_COLOR_AT(this)) = 0) Then
            jm_addCondition_1__hO(this, ColorAtActionScriptCondition__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_NEW_ALWAYS(this)) = 0) Then
            jm_addCondition_1__hO(this, AlwaysActionScriptCondition__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_NEW_TIME_INTERVAL(this)) = 0) Then
            jm_addCondition_1__hO(this, TimeIntervalActionScriptCondition__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_NEW_KEY_INPUT(this)) = 0) Then
            jm_addProcessor_1__hO(this, KeyboardActionScriptInput__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_NEW_MOUSE_INPUT(this)) = 0) Then
            jm_addProcessor_1__hO(this, MouseActionScriptInput__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hU(jm_getActionCommand_0(l_actionEvent), BasicProfileActionScriptCondition__uget_NEW_IMAGE_OUTPUT(this)) = 0) Then
            jm_addProcessor_1__hO(this, ImageActionScriptOutput__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(BasicProfileActionScriptCondition__uget_logUtil(this), jr_str(jls_902b0d55fddef6f8), this, jr_str(jls_0798fbfbfaa01496), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_getProfileActionProcessorInterfaceVector_0%(this%)
    Return BasicProfileActionScriptCondition__uget_profileActionProcessorInterfaceVector(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_setProfileActionProcessorInterfaceVector_1__pO%(this%, p_profileActionProcessorInterfaceVector%)
    Local l_profileActionProcessorInterfaceVector%
    l_profileActionProcessorInterfaceVector = p_profileActionProcessorInterfaceVector
    BasicProfileActionScriptCondition__uset_profileActionProcessorInterfaceVector(this, l_profileActionProcessorInterfaceVector)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_updateTree_0%(this%)
    Local l_treePath%
    jm_updateJTree_0(jm_getJTreeInterface_0(JTreeInterfaceFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_treePath = TreePath__new_1(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expandPath_1__hO(jm_getActionScriptJTree_0(jm_getJTreeInterface_0(JTreeInterfaceFactory__s_getInstance_0())), l_treePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_shouldProcess_1__pO%(this%, p_frame%)
    Local l_frame%, l_profileActionConditionInterfaceVector%, l_size%, l_index%, jfirst_N77408%
    Local l_profileActionScriptConditionInterface%
    l_frame = p_frame
    l_profileActionConditionInterfaceVector = jm_getProfileActionConditionInterfaceVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_profileActionConditionInterfaceVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77408 = 1
    Repeat
        If (Not jfirst_N77408) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77408 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_profileActionScriptConditionInterface = jm_get_1__hI(l_profileActionConditionInterfaceVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_shouldProcess_1__hO(l_profileActionScriptConditionInterface, l_frame) = 0) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptCondition__m_process_1__pO%(this%, p_frame%)
    Local l_frame%, l_profileActionProcessorInterfaceVector%, l_size%, l_index%, jfirst_N77883%
    Local l_profileActionScriptProcessorInterface%
    l_frame = p_frame
    jm_putF_3__hSOS(BasicProfileActionScriptCondition__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_2df2b6b6b3a795be)), jm_size_0(jm_getProfileActionProcessorInterfaceVector_0(this))), jr_str(jls_e843545f0b2fed3f))), this, jgetf_PROCESS(BasicProfileActionScriptCondition__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_profileActionProcessorInterfaceVector = jm_getProfileActionProcessorInterfaceVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_profileActionProcessorInterfaceVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77883 = 1
    Repeat
        If (Not jfirst_N77883) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77883 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_profileActionScriptProcessorInterface = jm_get_1__hI(l_profileActionProcessorInterfaceVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_1__hO(l_profileActionScriptProcessorInterface, l_frame)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0798fbfbfaa01496 "actionPerformed"
; jstr jls_2df2b6b6b3a795be "Start - Processing "
; jstr jls_5d77c3ea0fd758fc "addInput"
; jstr jls_67c1d530ecbe485c "addCondition"
; jstr jls_902b0d55fddef6f8 "Error"
; jstr jls_9ccbf1edb025d5c2 "removeInput"
; jstr jls_ac5488066b8181e2 "removeCondition"
; jstr jls_e843545f0b2fed3f " inputs"

