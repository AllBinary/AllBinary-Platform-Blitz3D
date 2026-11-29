; jpackage org.allbinary.input.automation.actions.script.condition
; jclass AlwaysActionScriptCondition extends BasicProfileActionScriptCondition implements AlwaysActionScriptConditionInterface
; jfield AlwaysActionScriptCondition logUtil alwaysActionScriptConditionJPanel isOn
Global AlwaysActionScriptCondition__sinit% = 0
Global AlwaysActionScriptCondition__sv_NAME% = 0
Function AlwaysActionScriptCondition__sget_NAME%()
    AlwaysActionScriptCondition__clinit()
    Return AlwaysActionScriptCondition__sv_NAME
    Return 0
End Function
Function AlwaysActionScriptCondition__sset_NAME%(v%)
    AlwaysActionScriptCondition__clinit()
    AlwaysActionScriptCondition__sv_NAME = v
    Return v
    Return 0
End Function
Function AlwaysActionScriptCondition__clinit%()
    If (AlwaysActionScriptCondition__sinit <> 0) Then
        Return 0
    EndIf
    AlwaysActionScriptCondition__sinit = 1
    BasicProfileActionScriptCondition__clinit()
    AlwaysActionScriptCondition__sv_NAME = jr_str(jls_59491cfe70b9afa8)
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__initFields%(this%)
    AlwaysActionScriptCondition__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%, l_nodeList%, l_index%, jfirst_N70228%, l_childNode%, l_booleanString%
    l_node = p_node
    BasicProfileActionScriptCondition__init_2(this, AlwaysActionScriptCondition__sget_NAME(), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AlwaysActionScriptCondition__initFields(this)
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(AlwaysActionScriptConditionData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N70228 = 1
        Repeat
            If (Not jfirst_N70228) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70228 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_childNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), AlwaysActionScriptConditionData__sget_IS_ON()) = 0) Then
                l_booleanString = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setIsOn_1__hZ(this, jm_booleanValue_0(Boolean__new_1(l_booleanString)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_7a7ed4ce0519f6a4)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_b715c30ba10191e9)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__new_1%(p_node%)
    Local this%
    AlwaysActionScriptCondition__clinit()
    this = jnew(jcid_AlwaysActionScriptCondition, jsize_AlwaysActionScriptCondition)
    AlwaysActionScriptCondition__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AlwaysActionScriptCondition__init_0%(this%)
    BasicProfileActionScriptCondition__init_1(this, AlwaysActionScriptCondition__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AlwaysActionScriptCondition__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__new_0%()
    Local this%
    AlwaysActionScriptCondition__clinit()
    this = jnew(jcid_AlwaysActionScriptCondition, jsize_AlwaysActionScriptCondition)
    AlwaysActionScriptCondition__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AlwaysActionScriptCondition__m_init_0%(this%)
    AlwaysActionScriptCondition__uset_alwaysActionScriptConditionJPanel(this, AlwaysActionScriptConditionJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_isIsOn_0%(this%)
    Return AlwaysActionScriptCondition__uget_isOn(this)
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_setIsOn_1__pZ%(this%, p_isOn%)
    Local l_isOn%
    l_isOn = p_isOn
    AlwaysActionScriptCondition__uset_isOn(this, l_isOn)
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_showDialog_0%(this%)
    jm_setVisible_1__hZ(jm_getAlwaysActionJDialog_0(AlwaysActionScriptCondition__uget_alwaysActionScriptConditionJPanel(this)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, AlwaysActionScriptConditionData__sget_IS_ON(), jr_strOfBool(jm_isIsOn_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AlwaysActionScriptCondition__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = BasicProfileActionScriptCondition__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, AlwaysActionScriptConditionData__sget_NAME(), jm_toHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_shouldProcess_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    If (jm_isIsOn_0(this) <> 0) Then
        Return BasicProfileActionScriptCondition__m_shouldProcess_1__hO(this, l_frame)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AlwaysActionScriptCondition__m_log_0%(this%)
    jm_putF_3__hSOS(AlwaysActionScriptCondition__uget_logUtil(this), jr_concat(jr_str(jls_bb78a700b81951a0), jr_strOfBool(jm_isIsOn_0(this))), this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_59491cfe70b9afa8 "Always On/Off"
; jstr jls_7a7ed4ce0519f6a4 "Action Script Condition Unknown Node"
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_b715c30ba10191e9 "Action Script Condition Node Null"
; jstr jls_bb78a700b81951a0 "Is On: "
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc1d71bbb5c4d2a5 "log"

