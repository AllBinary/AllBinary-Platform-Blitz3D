; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass MouseActionScriptInput extends BasicProfileActionScriptInput implements MouseActionScriptInputInterface
; jfield MouseActionScriptInput logUtil point buttons mouseActionScriptInputJPanel
Global MouseActionScriptInput__sinit% = 0
Global MouseActionScriptInput__sv_NAME% = 0
Function MouseActionScriptInput__sget_NAME%()
    MouseActionScriptInput__clinit()
    Return MouseActionScriptInput__sv_NAME
    Return 0
End Function
Function MouseActionScriptInput__sset_NAME%(v%)
    MouseActionScriptInput__clinit()
    MouseActionScriptInput__sv_NAME = v
    Return v
    Return 0
End Function
Function MouseActionScriptInput__clinit%()
    If (MouseActionScriptInput__sinit <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInput__sinit = 1
    BasicProfileActionScriptInput__clinit()
    MouseActionScriptInput__sv_NAME = jr_str(jls_f2a47c6809d88e17)
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__initFields%(this%)
    MouseActionScriptInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%, l_nodeList%, l_index%, jfirst_N70923%, l_childNode%, l_buttons%
    Local l_mouseXNode%, l_mouseXString%, l_mouseXInteger%, l_mouseYNode%, l_mouseYString%, l_mouseYInteger%
    Local l_newPoint%
    l_node = p_node
    BasicProfileActionScriptInput__init_2(this, MouseActionScriptInput__uget_NAME(this), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInput__initFields(this)
    jm_putF_3__hSOS(MouseActionScriptInput__uget_logUtil(this), jgetf_START(MouseActionScriptInput__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(MouseActionScriptInput__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInput__uset_point(this, Point__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(MouseActionScriptInputData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N70923 = 1
        Repeat
            If (Not jfirst_N70923) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70923 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_childNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), MouseActionScriptInputData__sget_BUTTONS()) = 0) Then
                l_buttons = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setButtonClicks_1__hI(this, jm_intValue_0(Integer__s_valueOfString_1(l_buttons)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), MouseActionScriptInputData__sget_MOVE()) = 0) Then
                l_mouseXNode = DomSearchHelper__s_getNode_2__hSU(MouseActionScriptInputData__sget_MOVE_X(), jm_getChildNodes_0(l_childNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_mouseXString = DomNodeHelper__s_getTextNodeValue_1__hO(l_mouseXNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_mouseXInteger = Integer__s_valueOfString_1(l_mouseXString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_mouseYNode = DomSearchHelper__s_getNode_2__hSU(MouseActionScriptInputData__sget_MOVE_Y(), jm_getChildNodes_0(l_childNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_mouseYString = DomNodeHelper__s_getTextNodeValue_1__hO(l_mouseYNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_mouseYInteger = Integer__s_valueOfString_1(l_mouseYString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_newPoint = Point__new_2(jm_intValue_0(l_mouseXInteger), jm_intValue_0(l_mouseYInteger))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setPoint_1__hO(this, l_newPoint)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_ba48d1ecc0d959a1)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_8d2263421a460a6f)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setAllowsChildren_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInput__uset_mouseActionScriptInputJPanel(this, MouseActionScriptInputJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__new_1%(p_node%)
    Local this%
    MouseActionScriptInput__clinit()
    this = jnew(jcid_MouseActionScriptInput, jsize_MouseActionScriptInput)
    MouseActionScriptInput__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseActionScriptInput__init_0%(this%)
    BasicProfileActionScriptInput__init_1(this, MouseActionScriptInput__uget_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInput__initFields(this)
    MouseActionScriptInput__uset_point(this, Point__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAllowsChildren_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInput__uset_mouseActionScriptInputJPanel(this, MouseActionScriptInputJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__new_0%()
    Local this%
    MouseActionScriptInput__clinit()
    this = jnew(jcid_MouseActionScriptInput, jsize_MouseActionScriptInput)
    MouseActionScriptInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseActionScriptInput__m_setPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    MouseActionScriptInput__uset_point(this, l_point)
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_getPoint_0%(this%)
    Return MouseActionScriptInput__uget_point(this)
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_getButtonClicks_0%(this%)
    Return MouseActionScriptInput__uget_buttons(this)
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_setButtonClicks_1__pI%(this%, p_buttons%)
    Local l_buttons%
    l_buttons = p_buttons
    MouseActionScriptInput__uset_buttons(this, l_buttons)
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_showDialog_0%(this%)
    jm_setVisible_1__hZ(jm_getMouseActionJDialog_0(MouseActionScriptInput__uget_mouseActionScriptInputJPanel(this)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, MouseActionScriptInputData__sget_BUTTONS(), jr_strOfLong(jm_getButtonClicks_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(MouseActionScriptInput__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_mouseNode%, l_hashMap%
    l_document = p_document
    l_node = BasicProfileActionScriptInput__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mouseNode = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, MouseActionScriptInputData__sget_NAME(), jm_toHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_mouseNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, MouseActionScriptInputData__sget_MOVE_X(), jr_strOfLong(jgetf_x(jm_getPoint_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, MouseActionScriptInputData__sget_MOVE_Y(), jr_strOfLong(jgetf_y(jm_getPoint_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_mouseNode, ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, MouseActionScriptInputData__sget_MOVE(), l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_process_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    MouseInputAutomationProcessor__s_process_1__hO(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInput__m_log_0%(this%)
    Local l_buttonStringBuffer%, l_booleanFactory%
    l_buttonStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_buttonStringBuffer, jr_str(jls_67346dcc279a8dfa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_booleanFactory = BooleanFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((((jm_getButtonClicks_0(this) And InputEvent__sget_BUTTON1_MASK()))) <> 0) Then
        jm_append_1__hS(l_buttonStringBuffer, jgetf_TRUE_STRING(l_booleanFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_buttonStringBuffer, jgetf_FALSE_STRING(l_booleanFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_buttonStringBuffer, jr_str(jls_3f9597f4be7aa651))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((((jm_getButtonClicks_0(this) And InputEvent__sget_BUTTON2_MASK()))) <> 0) Then
        jm_append_1__hS(l_buttonStringBuffer, jgetf_TRUE_STRING(l_booleanFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_buttonStringBuffer, jgetf_FALSE_STRING(l_booleanFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_buttonStringBuffer, jr_str(jls_abe2177cc72bfb4f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((((jm_getButtonClicks_0(this) And InputEvent__sget_BUTTON3_MASK()))) <> 0) Then
        jm_append_1__hS(l_buttonStringBuffer, jgetf_TRUE_STRING(l_booleanFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_buttonStringBuffer, jgetf_FALSE_STRING(l_booleanFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(MouseActionScriptInput__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_00e99779a9132a64), jm_getName_0(jm_getInputRobotInterface_0(this))), jr_str(jls_0f22406d9ad2de10)), jr_strOf(jm_getPoint_0(this))), jr_str(jls_13d16a0311d9d25c)), jm_toString_0(l_buttonStringBuffer)), this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_00e99779a9132a64 "Input Type: "
; jstr jls_0f22406d9ad2de10 " Point: "
; jstr jls_13d16a0311d9d25c " Buttons Clicked: "
; jstr jls_3f9597f4be7aa651 " 2: "
; jstr jls_67346dcc279a8dfa "1: "
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_8d2263421a460a6f "Action Script Input Node Null"
; jstr jls_abe2177cc72bfb4f " 3: "
; jstr jls_ba48d1ecc0d959a1 "Action Script Input Unknown Node"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_f2a47c6809d88e17 "Mouse"

