; jpackage org.allbinary.game.ag.ai
; jclass InputProbability extends Object
; jfield InputProbability likelyhoodIntegerArray repeatLikelyhoodIntegerArray max timeDelayHelper
Global InputProbability__sinit% = 0
Global InputProbability__sv_INPUT_PROBABILITY% = 0
Function InputProbability__sget_INPUT_PROBABILITY%()
    InputProbability__clinit()
    Return InputProbability__sv_INPUT_PROBABILITY
    Return 0
End Function
Function InputProbability__sset_INPUT_PROBABILITY%(v%)
    InputProbability__clinit()
    InputProbability__sv_INPUT_PROBABILITY = v
    Return v
    Return 0
End Function
Function InputProbability__clinit%()
    If (InputProbability__sinit <> 0) Then
        Return 0
    EndIf
    InputProbability__sinit = 1
    Object__clinit()
    InputProbability__sv_INPUT_PROBABILITY = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0)
    Return 0
    Return 0
End Function
Function InputProbability__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputProbability__init_4%(this%, p_likelyhoodIntegerArray%, p_repeatLikelyhoodIntegerArray%, p_max%, p_timeDelayHelper%)
    Local l_likelyhoodIntegerArray%, l_repeatLikelyhoodIntegerArray%, l_max%, l_timeDelayHelper%
    l_likelyhoodIntegerArray = p_likelyhoodIntegerArray
    l_repeatLikelyhoodIntegerArray = p_repeatLikelyhoodIntegerArray
    l_max = p_max
    l_timeDelayHelper = p_timeDelayHelper
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputProbability__initFields(this)
    InputProbability__uset_likelyhoodIntegerArray(this, l_likelyhoodIntegerArray)
    InputProbability__uset_repeatLikelyhoodIntegerArray(this, l_repeatLikelyhoodIntegerArray)
    InputProbability__uset_max(this, l_max)
    InputProbability__uset_timeDelayHelper(this, l_timeDelayHelper)
    Return 0
    Return 0
End Function
Function InputProbability__new_4%(p_likelyhoodIntegerArray%, p_repeatLikelyhoodIntegerArray%, p_max%, p_timeDelayHelper%)
    Local this%
    InputProbability__clinit()
    this = jnew(jcid_InputProbability, jsize_InputProbability)
    InputProbability__init_4(this, p_likelyhoodIntegerArray, p_repeatLikelyhoodIntegerArray, p_max, p_timeDelayHelper)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputProbability__m_getLikelyhoodIntegerArray_0%(this%)
    Return InputProbability__uget_likelyhoodIntegerArray(this)
    Return 0
    Return 0
End Function
Function InputProbability__m_getRepeatLikelyhoodIntegerArray_0%(this%)
    Return InputProbability__uget_repeatLikelyhoodIntegerArray(this)
    Return 0
    Return 0
End Function
Function InputProbability__m_getMax_0%(this%)
    Return InputProbability__uget_max(this)
    Return 0
    Return 0
End Function
Function InputProbability__m_getTimeDelayHelper_0%(this%)
    Return InputProbability__uget_timeDelayHelper(this)
    Return 0
    Return 0
End Function
Function InputProbability__m_toHashtable_0%(this%)
    Local l_hashtable%
    l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hOO(l_hashtable, InputProbability__sget_INPUT_PROBABILITY(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function

