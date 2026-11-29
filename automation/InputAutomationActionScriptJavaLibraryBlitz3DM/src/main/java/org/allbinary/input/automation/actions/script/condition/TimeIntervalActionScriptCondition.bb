; jpackage org.allbinary.input.automation.actions.script.condition
; jclass TimeIntervalActionScriptCondition extends BasicProfileActionScriptCondition implements TimeIntervalActionScriptConditionInterface
; jfield TimeIntervalActionScriptCondition logUtil timeIntervalActionScriptConditionJPanel timeHelper
Global TimeIntervalActionScriptCondition__sinit% = 0
Global TimeIntervalActionScriptCondition__sv_NAME% = 0
Function TimeIntervalActionScriptCondition__sget_NAME%()
    TimeIntervalActionScriptCondition__clinit()
    Return TimeIntervalActionScriptCondition__sv_NAME
    Return 0
End Function
Function TimeIntervalActionScriptCondition__sset_NAME%(v%)
    TimeIntervalActionScriptCondition__clinit()
    TimeIntervalActionScriptCondition__sv_NAME = v
    Return v
    Return 0
End Function
Function TimeIntervalActionScriptCondition__clinit%()
    If (TimeIntervalActionScriptCondition__sinit <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptCondition__sinit = 1
    BasicProfileActionScriptCondition__clinit()
    TimeIntervalActionScriptCondition__sv_NAME = jr_str(jls_a8d254584564dc79)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__initFields%(this%)
    TimeIntervalActionScriptCondition__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%, l_nodeList%, l_index%, jfirst_N70347%, l_childNode%, l_interval%
    l_node = p_node
    BasicProfileActionScriptCondition__init_2(this, TimeIntervalActionScriptCondition__sget_NAME(), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptCondition__initFields(this)
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(TimeIntervalActionScriptConditionData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N70347 = 1
        Repeat
            If (Not jfirst_N70347) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70347 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_childNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), TimeIntervalActionScriptConditionData__sget_TIME()) = 0) Then
                l_interval = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setTimeDelayHelper_1__hO(this, TimeDelayHelper__new_1(Integer__s_valueOfString_1(l_interval)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_dd2927fe6327df08)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_b3b30fcd886e7abd)))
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
Function TimeIntervalActionScriptCondition__new_1%(p_node%)
    Local this%
    TimeIntervalActionScriptCondition__clinit()
    this = jnew(jcid_TimeIntervalActionScriptCondition, jsize_TimeIntervalActionScriptCondition)
    TimeIntervalActionScriptCondition__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeIntervalActionScriptCondition__init_0%(this%)
    BasicProfileActionScriptCondition__init_1(this, TimeIntervalActionScriptCondition__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptCondition__initFields(this)
    jm_setTimeDelayHelper_1__hO(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__new_0%()
    Local this%
    TimeIntervalActionScriptCondition__clinit()
    this = jnew(jcid_TimeIntervalActionScriptCondition, jsize_TimeIntervalActionScriptCondition)
    TimeIntervalActionScriptCondition__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_init_0%(this%)
    TimeIntervalActionScriptCondition__uset_timeIntervalActionScriptConditionJPanel(this, TimeIntervalActionScriptConditionJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_showDialog_0%(this%)
    jm_setVisible_1__hZ(jm_getTimeIntervalActionJDialog_0(TimeIntervalActionScriptCondition__uget_timeIntervalActionScriptConditionJPanel(this)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, TimeIntervalActionScriptConditionData__sget_TIME(), jr_strOfLong(jgetf_delay(TimeIntervalActionScriptCondition__uget_timeHelper(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(TimeIntervalActionScriptCondition__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = BasicProfileActionScriptCondition__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, TimeIntervalActionScriptConditionData__sget_NAME(), jm_toHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_log_0%(this%)
    jm_putF_3__hSOS(TimeIntervalActionScriptCondition__uget_logUtil(this), jr_concat(jr_str(jls_e7c263b63c90ac0b), jr_strOfLong(jgetf_delay(TimeIntervalActionScriptCondition__uget_timeHelper(this)))), this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_getTimeDelayHelper_0%(this%)
    Return TimeIntervalActionScriptCondition__uget_timeHelper(this)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_setTimeDelayHelper_1__pO%(this%, p_timeHelper%)
    Local l_timeHelper%
    l_timeHelper = p_timeHelper
    TimeIntervalActionScriptCondition__uset_timeHelper(this, l_timeHelper)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptCondition__m_shouldProcess_1__pO%(this%, p_frame%)
    Local l_frame%, l_timeHelper%
    l_frame = p_frame
    l_timeHelper = jm_getTimeDelayHelper_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isTimeTNT_0(l_timeHelper) <> 0) Then
        jm_setStartTimeTNT_0(l_timeHelper)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BasicProfileActionScriptCondition__m_shouldProcess_1__hO(this, l_frame)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_a8d254584564dc79 "Time Interval"
; jstr jls_b3b30fcd886e7abd "Time Interval Action Script Condition Node Null"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_dd2927fe6327df08 "Time Interval Action Script Condition Unknown Node"
; jstr jls_e7c263b63c90ac0b "Time Interval: "

