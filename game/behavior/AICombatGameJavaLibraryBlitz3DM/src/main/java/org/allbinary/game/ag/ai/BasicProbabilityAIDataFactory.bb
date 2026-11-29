; jpackage org.allbinary.game.ag.ai
; jclass BasicProbabilityAIDataFactory extends Object
Global BasicProbabilityAIDataFactory__sinit% = 0
Function BasicProbabilityAIDataFactory__clinit%()
    If (BasicProbabilityAIDataFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicProbabilityAIDataFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicProbabilityAIDataFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProbabilityAIDataFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicProbabilityAIDataFactory__initFields(this)
    Return 0
End Function
Function BasicProbabilityAIDataFactory__new_0%()
    Local this%
    BasicProbabilityAIDataFactory__clinit()
    this = jnew(jcid_BasicProbabilityAIDataFactory, jsize_BasicProbabilityAIDataFactory)
    BasicProbabilityAIDataFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProbabilityAIDataFactory__m_getInstance_0%(this%)
    Local l_likelyhoodIntegerArray%, l_smallIntegerSingletonFactory%, l_repeatLikelyhoodIntegerArray%
    Local l_inputProbability%
    l_likelyhoodIntegerArray = jr_newArray2((Canvas__sget_KEY_NUM9() + 1), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_UP()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_UP()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_DOWN()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_DOWN()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_LEFT()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_LEFT()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 18))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_RIGHT()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 18))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_RIGHT()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 22))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_KEY_NUM7()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 22))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_KEY_NUM7()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 26))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_KEY_NUM9()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 26))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_KEY_NUM9()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 30))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_KEY_NUM1()), 0, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 30))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_likelyhoodIntegerArray, Canvas__sget_KEY_NUM1()), 1, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 40))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_repeatLikelyhoodIntegerArray = jr_newArray((Canvas__sget_KEY_NUM9() + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_UP(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_DOWN(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_LEFT(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_RIGHT(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_KEY_NUM7(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_KEY_NUM9(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_repeatLikelyhoodIntegerArray, Canvas__sget_KEY_NUM1(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputProbability = InputProbability__new_4(l_likelyhoodIntegerArray, l_repeatLikelyhoodIntegerArray, 42, NoTimeDelayHelper__sget_SINGLETON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toHashtable_0(l_inputProbability)
    Return 0
    Return 0
End Function

