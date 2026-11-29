; jpackage org.allbinary.game.ag.ai
; jclass NumberInSameGroupSequence extends Object
; jfield NumberInSameGroupSequence NUMBER_ON_SAME_TEAM_SEQUENCE_ZERO NUMBER_ON_SAME_TEAM_SEQUENCE_ONE NUMBER_ON_SAME_TEAM_SEQUENCE_TWO NUMBER_ON_SAME_TEAM_SEQUENCE_THREE NUMBER_ON_SAME_TEAM_SEQUENCE_FOUR NUMBER_ON_SAME_TEAM_SEQUENCE_FIVE NUMBER_ON_SAME_TEAM_SEQUENCE_SIX NUMBER_ON_SAME_TEAM_SEQUENCE_SEVEN NUMBER_ON_SAME_TEAM_SEQUENCE_EIGHT NUMBER_ON_SAME_TEAM_SEQUENCE_NINE NUMBER_ON_SAME_TEAM_SEQUENCE
Global NumberInSameGroupSequence__sinit% = 0
Function NumberInSameGroupSequence__clinit%()
    If (NumberInSameGroupSequence__sinit <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NumberInSameGroupSequence__initFields%(this%)
    Return 0
    Return 0
End Function
Function NumberInSameGroupSequence__s_getInstance_0%()
    NumberInSameGroupSequence__clinit()
    Return NumberInSameGroupSequence__new_0()
    Return 0
    Return 0
End Function
Function NumberInSameGroupSequence__init_0%(this%)
    Local l_smallIntegerSingletonFactory%, jt_0%, jt_1%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__initFields(this)
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_ZERO(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 100))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_ONE(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 101))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_TWO(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 102))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_THREE(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 103))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_FOUR(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 104))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_FIVE(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 105))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_SIX(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 106))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_SEVEN(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 107))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_EIGHT(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 108))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_NINE(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, 109))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(9)
    jr_aput(jt_0, 0, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_ZERO(this))
    jr_aput(jt_0, 1, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_ONE(this))
    jr_aput(jt_0, 2, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_THREE(this))
    jr_aput(jt_0, 3, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_FOUR(this))
    jr_aput(jt_0, 4, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_FIVE(this))
    jr_aput(jt_0, 5, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_SIX(this))
    jr_aput(jt_0, 6, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_SEVEN(this))
    jr_aput(jt_0, 7, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_EIGHT(this))
    jr_aput(jt_0, 8, NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_NINE(this))
    NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberInSameGroupSequence__new_0%()
    Local this%
    NumberInSameGroupSequence__clinit()
    this = jnew(jcid_NumberInSameGroupSequence, jsize_NumberInSameGroupSequence)
    NumberInSameGroupSequence__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

