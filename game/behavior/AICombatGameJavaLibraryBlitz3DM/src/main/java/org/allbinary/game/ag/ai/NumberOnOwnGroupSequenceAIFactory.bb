; jpackage org.allbinary.game.ag.ai
; jclass NumberOnOwnGroupSequenceAIFactory extends Object
; jfield NumberOnOwnGroupSequenceAIFactory logUtil
Global NumberOnOwnGroupSequenceAIFactory__sinit% = 0
Function NumberOnOwnGroupSequenceAIFactory__clinit%()
    If (NumberOnOwnGroupSequenceAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    NumberOnOwnGroupSequenceAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NumberOnOwnGroupSequenceAIFactory__initFields%(this%)
    NumberOnOwnGroupSequenceAIFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberOnOwnGroupSequenceAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NumberOnOwnGroupSequenceAIFactory__initFields(this)
    Return 0
End Function
Function NumberOnOwnGroupSequenceAIFactory__new_0%()
    Local this%
    NumberOnOwnGroupSequenceAIFactory__clinit()
    this = jnew(jcid_NumberOnOwnGroupSequenceAIFactory, jsize_NumberOnOwnGroupSequenceAIFactory)
    NumberOnOwnGroupSequenceAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberOnOwnGroupSequenceAIFactory__m_getInstance_4__pOAOO%(this%, p_hashtable%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_artificialIntelligenceInterface%, l_ownerLayerInterface%, l_gameInput%
    Local l_integerArray%, l_list%, l_index%, jfirst_N71278%, l_integerCanBeNull%, l_stringBuffer%
    Local l_commonStrings%, l_numberOnSameTeam%, jfirst_N72042%
    l_hashtable = p_hashtable
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_integerArray = jgetf_NUMBER_ON_SAME_TEAM_SEQUENCE(NumberInSameGroupSequence__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71278 = 1
    Repeat
        If (Not jfirst_N71278) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71278 = 0
        If (Not (l_index < jr_alen(l_integerArray))) Then
            Exit
        EndIf
        l_integerCanBeNull = jm_get_1__hO__xAny(l_hashtable, jr_aget(l_integerArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_integerCanBeNull = 0) Then
            Exit
        EndIf
        jm_add_1__hO__xAny(l_list, l_integerCanBeNull)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cb25b6d9bc670f8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d41c723d7a38f6aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_alen(l_artificialIntelligenceInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_49b79f497c7828d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(NumberOnOwnGroupSequenceAIFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jr_alen(l_artificialIntelligenceInterface) - 1) > jm_size_0(l_list)) Then
        jthrow(Exception__new_1(jr_str(jls_08b15e373392ec8e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If ((jr_alen(l_artificialIntelligenceInterface) - 1) < jm_size_0(l_list)) Then
        jthrow(Exception__new_1(jr_str(jls_26a37c34fc0ad999)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_numberOnSameTeam = jr_newArray(jm_size_0(l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72042 = 1
    Repeat
        If (Not jfirst_N72042) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72042 = 0
        If (Not (l_index < jr_alen(l_numberOnSameTeam))) Then
            Exit
        EndIf
        jr_aset(l_numberOnSameTeam, l_index, jr_aget(jgetf_objectArray(l_list), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NumberOnOwnGroupSequenceAI__new_4(l_numberOnSameTeam, l_artificialIntelligenceInterface, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function
; jstr jls_08b15e373392ec8e "Not enough AI properties."
; jstr jls_26a37c34fc0ad999 "Too Many AI properties."
; jstr jls_49b79f497c7828d4 " + 1"
; jstr jls_cb25b6d9bc670f8c "Total AI Properties: "
; jstr jls_d41c723d7a38f6aa " == Total AI: "

