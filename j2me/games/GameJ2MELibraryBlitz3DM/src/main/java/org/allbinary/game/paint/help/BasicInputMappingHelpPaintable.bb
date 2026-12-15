; jpackage org.allbinary.game.paint.help
; jclass BasicInputMappingHelpPaintable extends HelpPaintable
; jfield BasicInputMappingHelpPaintable gameInputMappingArray NONE
Global BasicInputMappingHelpPaintable__sinit% = 0
Function BasicInputMappingHelpPaintable__clinit%()
    If (BasicInputMappingHelpPaintable__sinit <> 0) Then
        Return 0
    EndIf
    BasicInputMappingHelpPaintable__sinit = 1
    HelpPaintable__clinit()
    Return 0
    Return 0
End Function
Function BasicInputMappingHelpPaintable__initFields%(this%)
    BasicInputMappingHelpPaintable__uset_NONE(this, jgetf_NONE(GameKeyFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicInputMappingHelpPaintable__init_2%(this%, p_gameInputMappingArray%, p_basicColor%)
    Local l_gameInputMappingArray%, l_basicColor%
    l_gameInputMappingArray = p_gameInputMappingArray
    l_basicColor = p_basicColor
    HelpPaintable__init_3(this, jr_str(jls_1a0e90e30325a61e), jgetf_BLACK(BasicColorFactory__s_getInstance_0()), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicInputMappingHelpPaintable__initFields(this)
    BasicInputMappingHelpPaintable__uset_gameInputMappingArray(this, l_gameInputMappingArray)
    jm_update_2__hOO(this, BasicInputMappingHelpPaintable__uget_NONE(this), BasicInputMappingHelpPaintable__uget_NONE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicInputMappingHelpPaintable__new_2%(p_gameInputMappingArray%, p_basicColor%)
    Local this%
    BasicInputMappingHelpPaintable__clinit()
    this = jnew(jcid_BasicInputMappingHelpPaintable, jsize_BasicInputMappingHelpPaintable)
    BasicInputMappingHelpPaintable__init_2(this, p_gameInputMappingArray, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicInputMappingHelpPaintable__m_update_2__pOO__xGameKey_Input%(this%, p_selectedGameKey%, p_selectedInput%)
    Local l_selectedGameKey%, l_selectedInput%, l_gameKeyMapping%, l_EQUAL%, l_stringMaker%
    Local l_size%, l_keyInfo%, l_gameInputMapping%, l_gameKey%, l_list%, l_index%, jfirst_N67709%
    l_selectedGameKey = p_selectedGameKey
    l_selectedInput = p_selectedInput
    l_gameKeyMapping = jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_EQUAL = jr_str(jls_fcacca1424f33919)
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(BasicInputMappingHelpPaintable__uget_gameInputMappingArray(this))
    l_keyInfo = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameInputMapping = 0
    l_gameKey = 0
    l_list = 0
    l_index = 0
    jfirst_N67709 = 1
    Repeat
        If (Not jfirst_N67709) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67709 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameInputMapping = jr_aget(BasicInputMappingHelpPaintable__uget_gameInputMappingArray(this), l_index)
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
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_keyInfo, l_index, jm_toString_0(jm_append_1__hO(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_getName_0(l_gameInputMapping)), l_EQUAL), jm_get_1__hO__xBasicArrayList(this, l_list))))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelpPaintable__m_setInputInfoP_1__hA__xStringA(this, l_keyInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicInputMappingHelpPaintable__m_get_1__pO__xBasicArrayList%(this%, p_keyList%)
    Local l_keyList%, l_commonSeps%, l_stringBuffer%, l_AND%, l_key%, l_size%, l_index%, jfirst_N68384%
    l_keyList = p_keyList
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_AND = jr_str(jls_4dc4ec7091509ce4)
    l_key = 0
    l_size = jm_size_0(l_keyList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68384 = 1
    Repeat
        If (Not jfirst_N68384) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68384 = 0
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
                jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps)), l_AND)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                If ((l_index + 2) = jm_size_0(l_keyList)) Then
                    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, l_AND)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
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
; jstr jls_1a0e90e30325a61e "Help Screen"
; jstr jls_4dc4ec7091509ce4 "and "
; jstr jls_fcacca1424f33919 " = "

