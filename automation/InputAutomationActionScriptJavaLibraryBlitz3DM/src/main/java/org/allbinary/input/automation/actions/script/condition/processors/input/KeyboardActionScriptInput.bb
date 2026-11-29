; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass KeyboardActionScriptInput extends BasicProfileActionScriptInput implements KeyboardActionScriptInputInterface
; jfield KeyboardActionScriptInput logUtil keyArray keyboardActionScriptInputJPanel press release delayBetweenKeys
Global KeyboardActionScriptInput__sinit% = 0
Global KeyboardActionScriptInput__sv_NAME% = 0
Function KeyboardActionScriptInput__sget_NAME%()
    KeyboardActionScriptInput__clinit()
    Return KeyboardActionScriptInput__sv_NAME
    Return 0
End Function
Function KeyboardActionScriptInput__sset_NAME%(v%)
    KeyboardActionScriptInput__clinit()
    KeyboardActionScriptInput__sv_NAME = v
    Return v
    Return 0
End Function
Function KeyboardActionScriptInput__clinit%()
    If (KeyboardActionScriptInput__sinit <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInput__sinit = 1
    BasicProfileActionScriptInput__clinit()
    KeyboardActionScriptInput__sv_NAME = jr_str(jls_6ce4d85a628a88bb)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__initFields%(this%)
    Local jt_0%, jt_1%
    KeyboardActionScriptInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, KeySingletonFactory__s_getInstance_1__hU(AwtKeyEvent__sget_VK_0()))
    KeyboardActionScriptInput__uset_keyArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__init_1%(this%, p_node%)
    Local l_node%, l_actionNode%, l_nodeList%, l_vector%, l_index%, jfirst_N71479%, l_childNode%
    Local l_keyString%, l_time%, l_value%, jt_0%
    l_node = p_node
    BasicProfileActionScriptInput__init_2(this, KeyboardActionScriptInput__uget_NAME(this), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInput__initFields(this)
    jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jgetf_START(KeyboardActionScriptInput__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(KeyboardActionScriptInput__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(KeyboardActionScriptInputData__sget_NAME(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_actionNode <> 0) Then
        l_nodeList = jm_getChildNodes_0(l_actionNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_vector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N71479 = 1
        Repeat
            If (Not jfirst_N71479) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71479 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_childNode = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_startsWith_1__hS(jm_getNodeName_0(l_childNode), KeyboardActionScriptInputData__sget_KEY()) <> 0) Then
                l_keyString = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hU(l_vector, Integer__s_valueOfString_1(l_keyString))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS()) = 0) Then
                l_time = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setDelayBetweenKeys_1__hI(this, jm_intValue_0(Integer__s_valueOfString_1(l_time)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), KeyboardActionScriptInputData__sget_PRESS()) = 0) Then
                l_value = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setPress_1__hU(this, Boolean__s_valueOf_1__hS(l_value))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getNodeName_0(l_childNode), KeyboardActionScriptInputData__sget_RELEASE()) = 0) Then
                l_value = DomNodeHelper__s_getTextNodeValue_1__hO(l_childNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setRelease_1__hU(this, Boolean__s_valueOf_1__hS(l_value))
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
        jm_setKeyArray_1__hA(this, jm_toArrayType_1__hA(l_vector, jr_newArray(jm_size_0(l_vector))))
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
    jt_0 = (jm_isPress_0(this) = 0)
    If jt_0 Then
        jt_0 = (jm_isRelease_0(this) = 0)
    EndIf
    If jt_0 Then
        jm_setNormal_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    KeyboardActionScriptInput__uset_keyboardActionScriptInputJPanel(this, KeyboardActionScriptInputJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__new_1%(p_node%)
    Local this%
    KeyboardActionScriptInput__clinit()
    this = jnew(jcid_KeyboardActionScriptInput, jsize_KeyboardActionScriptInput)
    KeyboardActionScriptInput__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInput__init_0%(this%)
    Local jt_0%
    BasicProfileActionScriptInput__init_1(this, KeyboardActionScriptInput__uget_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInput__initFields(this)
    jt_0 = (jm_isPress_0(this) = 0)
    If jt_0 Then
        jt_0 = (jm_isRelease_0(this) = 0)
    EndIf
    If jt_0 Then
        jm_setNormal_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setAllowsChildren_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTime_1__hI(this, 120)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInput__uset_keyboardActionScriptInputJPanel(this, KeyboardActionScriptInputJPanel__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__new_0%()
    Local this%
    KeyboardActionScriptInput__clinit()
    this = jnew(jcid_KeyboardActionScriptInput, jsize_KeyboardActionScriptInput)
    KeyboardActionScriptInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInput__m_getDelayBetweenKeys_0%(this%)
    Return KeyboardActionScriptInput__uget_delayBetweenKeys(this)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_setDelayBetweenKeys_1__pI%(this%, p_delayBetweenKeys%)
    Local l_delayBetweenKeys%
    l_delayBetweenKeys = p_delayBetweenKeys
    KeyboardActionScriptInput__uset_delayBetweenKeys(this, l_delayBetweenKeys)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_isPress_0%(this%)
    Return KeyboardActionScriptInput__uget_press(this)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_setPress_1__pZ%(this%, p_press%)
    Local l_press%
    l_press = p_press
    KeyboardActionScriptInput__uset_press(this, l_press)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_isRelease_0%(this%)
    Return KeyboardActionScriptInput__uget_release(this)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_setRelease_1__pZ%(this%, p_release%)
    Local l_release%
    l_release = p_release
    KeyboardActionScriptInput__uset_release(this, l_release)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_isNormal_0%(this%)
    Local jt_0%
    jt_0 = (jm_isRelease_0(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_isPress_0(this) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_setNormal_0%(this%)
    jm_setPress_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRelease_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_getKeyArray_0%(this%)
    Return KeyboardActionScriptInput__uget_keyArray(this)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_setKeyArray_1__pA%(this%, p_keyArray%)
    Local l_keyArray%
    l_keyArray = p_keyArray
    If (l_keyArray <> 0) Then
        jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), jr_strOfLong(jr_alen(l_keyArray))), this, jr_str(jls_8920d0c4fffb7b4c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    KeyboardActionScriptInput__uset_keyArray(this, l_keyArray)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_showDialog_0%(this%)
    jm_setVisible_1__hZ(jm_getKeyActionJDialog_0(KeyboardActionScriptInput__uget_keyboardActionScriptInputJPanel(this)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_getText_0%(this%)
    Return jm_getText_1__hA(this, jm_getKeyArray_0(this))
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_setText_1__pS%(this%, p_text%)
    Local l_text%, l_integerArray%
    l_text = p_text
    jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), l_text), this, jr_str(jls_a5cbc36202858823))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_integerArray = jm_integerArrayValue_1__hS(this, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setKeyArray_1__hA(this, l_integerArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__s_getText_1__pA%(p_integerArray%)
    Local l_integerArray%, l_index%, l_stringBuffer%, l_nextInteger%
    KeyboardActionScriptInput__clinit()
    l_integerArray = p_integerArray
    l_index = 0
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_index < jr_alen(l_integerArray))
        l_nextInteger = jr_aget(l_integerArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (KeyUtil__s_isNormallyDisplayed_1__hO(l_nextInteger) <> 0) Then
            jm_append_1__hU(l_stringBuffer, AwtKeyEvent__s_getKeyText_1__hO(l_nextInteger))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_ef80ea0861353dee), jr_strOf(l_nextInteger)), jr_str(jls_9eecb7db59d16c80)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_integerArrayValue_1__pS%(this%, p_text%)
    Local l_text%, l_vector%, l_index%, l_aChar%, l_endIndex%, l_nextCharString%, l_integerArray%
    l_text = p_text
    jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), l_text), this, jr_str(jls_08d70b2ede22b7c5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    While (l_index < jm_length_0(l_text))
        l_aChar = jm_charAt_1__hI(l_text, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_aChar = 38) Then
            If (jm_charAt_1__hI(l_text, (l_index + 1)) = 35) Then
                l_endIndex = String__m_indexOfChar_2(l_text, 59, (l_index + 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_endIndex <> ($FFFFFFFF)) Then
                    l_nextCharString = jm_substring_2__hII(l_text, (l_index + 2), l_endIndex)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jr_concat(jr_concat(jgetf_NEXT(CommonLabels__s_getInstance_0()), jr_str(jls_a18df59c06a0c1bf)), l_nextCharString), this, jr_str(jls_08d70b2ede22b7c5))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_add_1__hU(l_vector, Integer__s_valueOfString_1(jm_substring_2__hII(l_nextCharString, l_index, jm_length_0(l_nextCharString))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_index = ((l_index + jm_length_0(l_nextCharString)) + 3)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Goto jlbl_0
                EndIf
            EndIf
        EndIf
        jm_add_1__hU(l_vector, jm_get_1__hS(KeySingletonFactory__s_getHashtable_0(), jr_strOfChar(l_aChar)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
        .jlbl_0
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_integerArray = jm_toArrayType_1__hA(l_vector, jr_newArray(jm_size_0(l_vector)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_integerArray
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_toHashMap_0%(this%)
    Local l_hashMap%, l_index%, jfirst_N75165%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75165 = 1
    Repeat
        If (Not jfirst_N75165) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75165 = 0
        If (Not (l_index < jr_alen(jm_getKeyArray_0(this)))) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashMap, jr_concat(KeyboardActionScriptInputData__sget_KEY(), jr_strOfLong(l_index)), jr_strOfLong(jr_aget(jm_getKeyArray_0(this), l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS(), jr_strOfLong(jm_getDelayBetweenKeys_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, KeyboardActionScriptInputData__sget_PRESS(), jr_strOfBool(jm_isPress_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, KeyboardActionScriptInputData__sget_RELEASE(), jr_strOfBool(jm_isRelease_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = BasicProfileActionScriptInput__m_toXmlNode_1__hO(this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, KeyboardActionScriptInputData__sget_NAME(), jm_toHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_process_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    KeyboardInputAutomationProcessor__s_process_1__hO(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_log_0%(this%)
    jm_putF_3__hSOS(KeyboardActionScriptInput__uget_logUtil(this), jm_toString_0(this), this, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInput__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BasicProfileActionScriptInput__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2c82fa10cd22dc7b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getText_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_eac1db9c1b65b475))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isPress_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_38d352870da13a54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isRelease_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_4bc9046316e19c89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getDelayBetweenKeys_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_08d70b2ede22b7c5 "integerArrayValue"
; jstr jls_2c82fa10cd22dc7b " Text: "
; jstr jls_38d352870da13a54 " isRelease: "
; jstr jls_4bc9046316e19c89 " Between Key Delay: "
; jstr jls_6ce4d85a628a88bb "Keyboard"
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_8920d0c4fffb7b4c "setKeyArray"
; jstr jls_8d2263421a460a6f "Action Script Input Node Null"
; jstr jls_9eecb7db59d16c80 ";"
; jstr jls_a18df59c06a0c1bf " Char String: "
; jstr jls_a5cbc36202858823 "setText"
; jstr jls_ba48d1ecc0d959a1 "Action Script Input Unknown Node"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_eac1db9c1b65b475 " isPress: "
; jstr jls_ef80ea0861353dee "&#"

