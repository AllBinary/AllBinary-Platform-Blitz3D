; jpackage org.allbinary.game.ag.ai.tactical
; jclass BasicRandomAI extends BasicAI
; jfield BasicRandomAI i_random inputProbability visitor keyArray myRandomFactory
Global BasicRandomAI__sinit% = 0
Function BasicRandomAI__clinit%()
    If (BasicRandomAI__sinit <> 0) Then
        Return 0
    EndIf
    BasicRandomAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function BasicRandomAI__initFields%(this%)
    Local jt_0%, jt_1%
    BasicRandomAI__uset_i_random(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(7)
    jr_aput(jt_0, 0, Canvas__sget_UP())
    jr_aput(jt_0, 1, Canvas__sget_DOWN())
    jr_aput(jt_0, 2, Canvas__sget_LEFT())
    jr_aput(jt_0, 3, Canvas__sget_RIGHT())
    jr_aput(jt_0, 4, Canvas__sget_KEY_NUM1())
    jr_aput(jt_0, 5, Canvas__sget_KEY_NUM7())
    jr_aput(jt_0, 6, Canvas__sget_KEY_NUM9())
    BasicRandomAI__uset_keyArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicRandomAI__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicRandomAI__init_4%(this%, p_ownerLayerInterface%, p_gameInput%, p_inputProbability%, p_visitor%)
    Local l_ownerLayerInterface%, l_gameInput%, l_inputProbability%, l_visitor%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_inputProbability = p_inputProbability
    l_visitor = p_visitor
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicRandomAI__initFields(this)
    BasicRandomAI__uset_inputProbability(this, l_inputProbability)
    BasicRandomAI__uset_visitor(this, l_visitor)
    Return 0
    Return 0
End Function
Function BasicRandomAI__new_4%(p_ownerLayerInterface%, p_gameInput%, p_inputProbability%, p_visitor%)
    Local this%
    BasicRandomAI__clinit()
    this = jnew(jcid_BasicRandomAI, jsize_BasicRandomAI)
    BasicRandomAI__init_4(this, p_ownerLayerInterface, p_gameInput, p_inputProbability, p_visitor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicRandomAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_repeat%, l_repeatLikelyhoodIntegerArray%, jt_0%, l_likelyhoodIntegerArray%
    Local l_size%, l_likelyhoodIntegerKeyArray%, l_index%, jfirst_N78216%, l_key%, jt_1%, jt_2%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isTime_1__hL(jm_getTimeDelayHelper_0(BasicRandomAI__uget_inputProbability(this)), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        BasicRandomAI__uset_i_random(this, jm_getAbsoluteNextInt_1__hI(BasicRandomAI__uget_myRandomFactory(this), jm_getMax_0(BasicRandomAI__uget_inputProbability(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_repeat = 0
        l_repeatLikelyhoodIntegerArray = jm_getRepeatLikelyhoodIntegerArray_0(BasicRandomAI__uget_inputProbability(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_getLastKey_0(this) <> ($FFFFFFFF))
        If jt_0 Then
            jt_0 = (jm_intValue_0(jr_aget(l_repeatLikelyhoodIntegerArray, jm_getLastKey_0(this))) >= BasicRandomAI__uget_i_random(this))
        EndIf
        If jt_0 Then
            l_repeat = 1
        EndIf
        If (l_repeat = 0) Then
            l_likelyhoodIntegerArray = jm_getLikelyhoodIntegerArray_0(BasicRandomAI__uget_inputProbability(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            BasicRandomAI__uset_i_random(this, jm_getAbsoluteNextInt_1__hI(BasicRandomAI__uget_myRandomFactory(this), jm_getMax_0(BasicRandomAI__uget_inputProbability(this))))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_size = jr_alen(BasicRandomAI__uget_keyArray(this))
            l_likelyhoodIntegerKeyArray = 0
            l_index = 0
            jfirst_N78216 = 1
            Repeat
                If (Not jfirst_N78216) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N78216 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_key = jr_aget(BasicRandomAI__uget_keyArray(this), l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_likelyhoodIntegerKeyArray = jr_aget(l_likelyhoodIntegerArray, l_key)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_1 = (jr_alen(l_likelyhoodIntegerArray) >= l_key)
                If jt_1 Then
                    jt_1 = (jr_aget(l_likelyhoodIntegerKeyArray, 0) <> 0)
                EndIf
                If jt_1 Then
                    jt_2 = (BasicRandomAI__uget_i_random(this) >= jm_intValue_0(jr_aget(l_likelyhoodIntegerKeyArray, 0)))
                    If jt_2 Then
                        jt_2 = (BasicRandomAI__uget_i_random(this) < jm_intValue_0(jr_aget(l_likelyhoodIntegerKeyArray, 1)))
                    EndIf
                    If jt_2 Then
                        jm_setLastKey_1__hI(this, l_key)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_visit_1__hO(BasicRandomAI__uget_visitor(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

