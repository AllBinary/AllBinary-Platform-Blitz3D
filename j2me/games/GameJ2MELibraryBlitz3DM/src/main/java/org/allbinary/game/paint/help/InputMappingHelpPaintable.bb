; jpackage org.allbinary.game.paint.help
; jclass InputMappingHelpPaintable extends HelpPaintable
; jfield InputMappingHelpPaintable logUtil commonStrings commonSeps stringUtil basicColorFactory NONE EMPTY_STRING gameInputMappingArray keyMappingArray actionBasicColor inputBasicColorArray selectedBasicColor updateMyFontProperties
Global InputMappingHelpPaintable__sinit% = 0
Global InputMappingHelpPaintable__sv_AND% = 0
Function InputMappingHelpPaintable__sget_AND%()
    InputMappingHelpPaintable__clinit()
    Return InputMappingHelpPaintable__sv_AND
    Return 0
End Function
Function InputMappingHelpPaintable__sset_AND%(v%)
    InputMappingHelpPaintable__clinit()
    InputMappingHelpPaintable__sv_AND = v
    Return v
    Return 0
End Function
Global InputMappingHelpPaintable__sv_SEP% = 0
Function InputMappingHelpPaintable__sget_SEP%()
    InputMappingHelpPaintable__clinit()
    Return InputMappingHelpPaintable__sv_SEP
    Return 0
End Function
Function InputMappingHelpPaintable__sset_SEP%(v%)
    InputMappingHelpPaintable__clinit()
    InputMappingHelpPaintable__sv_SEP = v
    Return v
    Return 0
End Function
Global InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND% = 0
Function InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND%()
    InputMappingHelpPaintable__clinit()
    Return InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND
    Return 0
End Function
Function InputMappingHelpPaintable__sset_MORE_THAN_TWO_IN_LIST_AND%(v%)
    InputMappingHelpPaintable__clinit()
    InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND = v
    Return v
    Return 0
End Function
Function InputMappingHelpPaintable__clinit%()
    If (InputMappingHelpPaintable__sinit <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__sinit = 1
    HelpPaintable__clinit()
    InputMappingHelpPaintable__sv_AND = jr_str(jls_0060636b449d1da5)
    InputMappingHelpPaintable__sv_SEP = jr_str(jls_fc763cb31e9938f3)
    InputMappingHelpPaintable__sv_MORE_THAN_TWO_IN_LIST_AND = jr_str(jls_407e1a0269014efe)
    Return 0
    Return 0
End Function
Function InputMappingHelpPaintable__initFields%(this%)
    InputMappingHelpPaintable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_NONE(this, jgetf_NONE(GameKeyFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_keyMappingArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_actionBasicColor(this, jgetf_ZERO_ARRAY(BasicColorUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_inputBasicColorArray(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_updateMyFontProperties(this, UpdateMyFontProperties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputMappingHelpPaintable__init_3%(this%, p_gameInputMappingArray%, p_backgroundBasicColor%, p_basicColor%)
    Local l_gameInputMappingArray%, l_backgroundBasicColor%, l_basicColor%, jt_0%
    l_gameInputMappingArray = p_gameInputMappingArray
    l_backgroundBasicColor = p_backgroundBasicColor
    l_basicColor = p_basicColor
    HelpPaintable__init_3(this, jr_str(jls_0c69274eb9b8d181), l_backgroundBasicColor, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__initFields(this)
    InputMappingHelpPaintable__uset_gameInputMappingArray(this, l_gameInputMappingArray)
    jm_update_2__hOO(this, InputMappingHelpPaintable__uget_NONE(this), InputMappingHelpPaintable__uget_NONE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_backgroundBasicColor = jgetf_WHITE(InputMappingHelpPaintable__uget_basicColorFactory(this)))
    If Not jt_0 Then
        jt_0 = (l_basicColor = jgetf_WHITE(InputMappingHelpPaintable__uget_basicColorFactory(this)))
    EndIf
    If jt_0 Then
        InputMappingHelpPaintable__uset_selectedBasicColor(this, jgetf_RED(InputMappingHelpPaintable__uget_basicColorFactory(this)))
    Else
        InputMappingHelpPaintable__uset_selectedBasicColor(this, jgetf_WHITE(InputMappingHelpPaintable__uget_basicColorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function InputMappingHelpPaintable__new_3%(p_gameInputMappingArray%, p_backgroundBasicColor%, p_basicColor%)
    Local this%
    InputMappingHelpPaintable__clinit()
    this = jnew(jcid_InputMappingHelpPaintable, jsize_InputMappingHelpPaintable)
    InputMappingHelpPaintable__init_3(this, p_gameInputMappingArray, p_backgroundBasicColor, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputMappingHelpPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_updateMyFontProperties%, l_stringMaker%, l_inputInfo%, l_size%
    Local l_list%, l_keyMappings%, l_actionString%, l_input%, l_size2%, l_index%, jfirst_N73813%
    Local l_index2%, jfirst_N74608%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_updateMyFontProperties = UpdateMyFontProperties__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_charHeight(l_updateMyFontProperties, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputInfo = InputMappingHelpPaintable__uget_inputInfo(this)
    l_size = jr_alen(l_inputInfo)
    jsetf_actionStringArray(l_updateMyFontProperties, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_keymappingBeginWidthArray(l_updateMyFontProperties, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_actionStringDeltaXArray(l_updateMyFontProperties, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_inputDeltaXArray(l_updateMyFontProperties, jr_newArray2(l_size, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_sepArray(l_updateMyFontProperties, jr_newArray2(l_size, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_sepWidthArray(l_updateMyFontProperties, jr_newArray2(l_size, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = 0
    l_keyMappings = 0
    l_actionString = 0
    l_input = 0
    l_size2 = 0
    l_index = 0
    jfirst_N73813 = 1
    Repeat
        If (Not jfirst_N73813) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73813 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_list = jr_aget(InputMappingHelpPaintable__uget_keyMappingArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyMappings = jm_get_1__hO__xBasicArrayList(this, l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_actionString = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jr_aget(l_inputInfo, l_index)), jgetf_COLON(InputMappingHelpPaintable__uget_commonSeps(this))), jgetf_SPACE(InputMappingHelpPaintable__uget_commonSeps(this))), jgetf_SPACE(InputMappingHelpPaintable__uget_commonSeps(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jgetf_actionStringArray(l_updateMyFontProperties), l_index, l_actionString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jgetf_keymappingBeginWidthArray(l_updateMyFontProperties), l_index, (jishr(jm_stringWidth_1__hS(l_font, jm_toString_0(jm_append_1__hS(jm_append_1__hU(l_stringMaker, jr_aget(jgetf_actionStringArray(l_updateMyFontProperties), l_index)), l_keyMappings))), 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jgetf_actionStringDeltaXArray(l_updateMyFontProperties), l_index, jm_stringWidth_1__hS(l_font, l_actionString))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size2 = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jgetf_inputDeltaXArray(l_updateMyFontProperties), l_index, jr_newArray(l_size2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jgetf_sepArray(l_updateMyFontProperties), l_index, jr_newArray(l_size2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jgetf_sepWidthArray(l_updateMyFontProperties), l_index, jr_newArray(l_size2))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N74608 = 1
        Repeat
            If (Not jfirst_N74608) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N74608 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            l_input = jr_aget(jgetf_objectArray(l_list), l_index2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(jgetf_inputDeltaXArray(l_updateMyFontProperties), l_index), l_index2, jm_stringWidth_1__hS(l_font, jm_getName_0(l_input)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(jgetf_sepArray(l_updateMyFontProperties), l_index), l_index2, InputMappingHelpPaintable__uget_EMPTY_STRING(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If ((l_index2 + 1) < jm_size_0(l_list)) Then
                If (jm_size_0(l_list) = 2) Then
                    jr_aset(jr_aget(jgetf_sepArray(l_updateMyFontProperties), l_index), l_index2, InputMappingHelpPaintable__sget_AND())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    If ((l_index2 + 2) = jm_size_0(l_list)) Then
                        jr_aset(jr_aget(jgetf_sepArray(l_updateMyFontProperties), l_index), l_index2, InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND())
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jr_aset(jr_aget(jgetf_sepArray(l_updateMyFontProperties), l_index), l_index2, InputMappingHelpPaintable__sget_SEP())
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            EndIf
            If (jr_aget(jr_aget(jgetf_sepArray(l_updateMyFontProperties), l_index), l_index2) <> InputMappingHelpPaintable__uget_EMPTY_STRING(this)) Then
                jr_aset(jr_aget(jgetf_sepWidthArray(l_updateMyFontProperties), l_index), l_index2, jm_stringWidth_1__hU(l_font, jr_aget(jr_aget(jgetf_sepArray(l_updateMyFontProperties), l_index), l_index2)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_updateMyFontProperties(this, l_updateMyFontProperties)
    HelpPaintable__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputMappingHelpPaintable__m_update_2__pOO%(this%, p_selectedGameKey%, p_selectedInput%)
    Local l_selectedGameKey%, l_selectedInput%, l_stringMaker%, l_gameKeyMapping%, l_size%, l_keyInfo%
    Local l_keyMappingArray%, l_actionBasicColor%, l_inputBasicColorArray%, l_gameInputMapping%
    Local l_gameKey%, l_list%, l_index%, jfirst_N76295%, l_size2%, l_index2%, jfirst_N76523%
    Local l_indexOfSelectedInput%
    l_selectedGameKey = p_selectedGameKey
    l_selectedInput = p_selectedInput
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputMappingHelpPaintable__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jr_str(jls_6be4450bc8bc4cd2)), jm_toString_1__hO__xGameKey(InputMappingHelpPaintable__uget_stringUtil(this), l_selectedGameKey)), jr_str(jls_41e4a282d4feb48d)), jm_toString_1__hO__xInput(InputMappingHelpPaintable__uget_stringUtil(this), l_selectedInput))), this, jgetf_UPDATE(InputMappingHelpPaintable__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyMapping = jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(InputMappingHelpPaintable__uget_gameInputMappingArray(this))
    l_keyInfo = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyMappingArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionBasicColor = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputBasicColorArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameInputMapping = 0
    l_gameKey = 0
    l_list = 0
    l_index = 0
    jfirst_N76295 = 1
    Repeat
        If (Not jfirst_N76295) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76295 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameInputMapping = jr_aget(InputMappingHelpPaintable__uget_gameInputMappingArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameKey = jm_getGameKey_0(l_gameInputMapping)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getMappedInput_1__hO__xGameKey(jm_getInputMapping_0(l_gameKeyMapping), l_gameKey)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size2 = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_inputBasicColorArray, l_index, jr_newArray(l_size2))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N76523 = 1
        Repeat
            If (Not jfirst_N76523) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N76523 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            jr_aset(jr_aget(l_inputBasicColorArray, l_index), l_index2, InputMappingHelpPaintable__uget_basicColor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameKey = l_selectedGameKey) Then
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(InputMappingHelpPaintable__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jr_str(jls_adafb5f6996dcc0b)), jm_toString_1__hO__xGameKey(InputMappingHelpPaintable__uget_stringUtil(this), l_selectedGameKey))), this, jgetf_UPDATE(InputMappingHelpPaintable__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_actionBasicColor, l_index, InputMappingHelpPaintable__uget_selectedBasicColor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_indexOfSelectedInput = jm_indexOf_1__hO__xInput(l_list, l_selectedInput)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_indexOfSelectedInput >= 0) Then
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(InputMappingHelpPaintable__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jr_str(jls_06bb675cdd7e8c8f)), jm_toString_1__hO__xInput(InputMappingHelpPaintable__uget_stringUtil(this), l_selectedInput))), this, jgetf_UPDATE(InputMappingHelpPaintable__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(jr_aget(l_inputBasicColorArray, l_index), l_indexOfSelectedInput, InputMappingHelpPaintable__uget_selectedBasicColor(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jr_aset(l_actionBasicColor, l_index, InputMappingHelpPaintable__uget_basicColor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jr_aset(l_keyInfo, l_index, jm_getName_0(l_gameInputMapping))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_keyMappingArray, l_index, l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_keyMappingArray(this, l_keyMappingArray)
    InputMappingHelpPaintable__uset_actionBasicColor(this, l_actionBasicColor)
    InputMappingHelpPaintable__uset_inputBasicColorArray(this, l_inputBasicColorArray)
    HelpPaintable__m_setInputInfoP_1__hA(this, l_keyInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingHelpPaintable__uset_myFontProcessor(this, InputMappingHelpPaintable__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function InputMappingHelpPaintable__m_get_1__pO%(this%, p_keyList%)
    Local l_keyList%, l_stringBuffer%, l_key%, l_size%, l_index%, jfirst_N77712%
    l_keyList = p_keyList
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_key = 0
    l_size = jm_size_0(l_keyList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77712 = 1
    Repeat
        If (Not jfirst_N77712) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77712 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_key = jr_aget(jgetf_objectArray(l_keyList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_key))
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((l_index + 1) < jm_size_0(l_keyList)) Then
            If (jm_size_0(l_keyList) = 2) Then
                jm_append_1__hS(l_stringBuffer, InputMappingHelpPaintable__sget_AND())
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                If ((l_index + 2) = jm_size_0(l_keyList)) Then
                    jm_append_1__hS(l_stringBuffer, InputMappingHelpPaintable__sget_MORE_THAN_TWO_IN_LIST_AND())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_append_1__hS(l_stringBuffer, InputMappingHelpPaintable__sget_SEP())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function InputMappingHelpPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_halfWidth%, l_inputInfo%, l_size%, l_y%, l_deltaX%, l_size2%, l_actionString%
    Local l_input%, l_list%, l_sep%, l_beginWidth%, l_index%, jfirst_N78746%, l_index2%, jfirst_N79208%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(InputMappingHelpPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getLastHalfWidth_0(InputMappingHelpPaintable__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_intValue_0(InputMappingHelpPaintable__uget_basicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hUUIU(l_graphics, InputMappingHelpPaintable__uget_title(this), (l_halfWidth - InputMappingHelpPaintable__uget_titleBeginWidth(this)), jgetf_charHeight(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), InputMappingHelpPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputInfo = InputMappingHelpPaintable__uget_inputInfo(this)
    l_size = jr_alen(l_inputInfo)
    l_y = 0
    l_deltaX = 0
    l_size2 = 0
    l_actionString = 0
    l_input = 0
    l_list = 0
    l_sep = 0
    l_beginWidth = 0
    l_index = 0
    jfirst_N78746 = 1
    Repeat
        If (Not jfirst_N78746) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78746 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_y = (((l_index + 3)) * jgetf_charHeight(InputMappingHelpPaintable__uget_updateMyFontProperties(this)))
        l_deltaX = 0
        l_list = jr_aget(InputMappingHelpPaintable__uget_keyMappingArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size2 = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_beginWidth = jr_aget(jgetf_keymappingBeginWidthArray(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setColor_1__hI(l_graphics, jm_intValue_0(jr_aget(InputMappingHelpPaintable__uget_actionBasicColor(this), l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_actionString = jr_aget(jgetf_actionStringArray(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawString_4__hSIIU(l_graphics, l_actionString, ((l_halfWidth - l_beginWidth) + l_deltaX), l_y, InputMappingHelpPaintable__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_deltaX = (l_deltaX + jr_aget(jgetf_actionStringDeltaXArray(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N79208 = 1
        Repeat
            If (Not jfirst_N79208) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N79208 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            l_input = jr_aget(jgetf_objectArray(l_list), l_index2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setColor_1__hI(l_graphics, jm_intValue_0(jr_aget(jr_aget(InputMappingHelpPaintable__uget_inputBasicColorArray(this), l_index), l_index2)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawString_4__hSIIU(l_graphics, jm_getName_0(l_input), ((l_halfWidth - l_beginWidth) + l_deltaX), l_y, InputMappingHelpPaintable__uget_anchor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_deltaX = (l_deltaX + jr_aget(jr_aget(jgetf_inputDeltaXArray(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), l_index), l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_sep = jr_aget(jr_aget(jgetf_sepArray(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), l_index), l_index2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setColor_1__hI(l_graphics, jm_intValue_0(InputMappingHelpPaintable__uget_basicColor(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawString_4__hSIIU(l_graphics, l_sep, ((l_halfWidth - l_beginWidth) + l_deltaX), l_y, InputMappingHelpPaintable__uget_anchor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_deltaX = (l_deltaX + jr_aget(jr_aget(jgetf_sepWidthArray(InputMappingHelpPaintable__uget_updateMyFontProperties(this)), l_index), l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
; jstr jls_0060636b449d1da5 " and "
; jstr jls_06bb675cdd7e8c8f "Found: selected Input: "
; jstr jls_0c69274eb9b8d181 "Input Mapping"
; jstr jls_407e1a0269014efe ", and "
; jstr jls_41e4a282d4feb48d " Input: "
; jstr jls_6be4450bc8bc4cd2 "selected GameKey: "
; jstr jls_adafb5f6996dcc0b "Found: selected GameKey: "
; jstr jls_fc763cb31e9938f3 ", "

