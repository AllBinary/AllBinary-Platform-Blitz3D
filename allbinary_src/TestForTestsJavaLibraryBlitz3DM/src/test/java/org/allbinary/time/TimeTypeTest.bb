; jpackage org.allbinary.time
; jclass TimeTypeTest extends Object
Global TimeTypeTest__sinit% = 0
Function TimeTypeTest__clinit%()
    If (TimeTypeTest__sinit <> 0) Then
        Return 0
    EndIf
    TimeTypeTest__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TimeTypeTest__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeTypeTest__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TimeTypeTest__initFields(this)
    Return 0
End Function
Function TimeTypeTest__new_0%()
    Local this%
    TimeTypeTest__clinit()
    this = jnew(jcid_TimeTypeTest, jsize_TimeTypeTest)
    TimeTypeTest__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeTypeTest__s_millisForHourLocal_1__pI%(p_hour%)
    Local l_hour%, l_cal%
    TimeTypeTest__clinit()
    l_hour = p_hour
    l_cal = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_2__hII(l_cal, Calendar__sget_HOUR_OF_DAY(), l_hour)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_2__hII(l_cal, Calendar__sget_MINUTE(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_2__hII(l_cal, Calendar__sget_SECOND(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_2__hII(l_cal, Calendar__sget_MILLISECOND(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getTimeInMillis_0(l_cal)
    Return 0
    Return 0
End Function
Function TimeTypeTest__m_isNight_returnsTrue_for_hours_less_than_6_0%(this%)
    Local jt_0%, jiterable_N67050%, jiterator_N67050%, jt_1%, l_h%, l_util%
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, 0)
    jr_aput(jt_0, 1, 1)
    jr_aput(jt_0, 2, 2)
    jr_aput(jt_0, 3, 3)
    jr_aput(jt_0, 4, 4)
    jr_aput(jt_0, 5, 5)
    jiterable_N67050 = jt_0
    jiterator_N67050 = jm_iterator_0(jiterable_N67050)
    Repeat
        jt_1 = (jexc = 0)
        If jt_1 Then
            jt_1 = (jm_hasNext_0(jiterator_N67050) <> 0)
        EndIf
        If Not jt_1 Then Exit
        l_h = jm_next_0(jiterator_N67050)
        l_util = TestableTimeTypeUtil__new_1(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertTrue_2__hZS(jm_isNight_0(l_util), jr_concat(jr_str(jls_340280aabf376cb4), jr_strOfLong(l_h)))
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
Function TimeTypeTest__m_isNight_returnsTrue_for_hours_greater_than_18_0%(this%)
    Local jt_0%, jiterable_N67272%, jiterator_N67272%, jt_1%, l_h%, l_util%
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, 19)
    jr_aput(jt_0, 1, 20)
    jr_aput(jt_0, 2, 21)
    jr_aput(jt_0, 3, 22)
    jr_aput(jt_0, 4, 23)
    jiterable_N67272 = jt_0
    jiterator_N67272 = jm_iterator_0(jiterable_N67272)
    Repeat
        jt_1 = (jexc = 0)
        If jt_1 Then
            jt_1 = (jm_hasNext_0(jiterator_N67272) <> 0)
        EndIf
        If Not jt_1 Then Exit
        l_h = jm_next_0(jiterator_N67272)
        l_util = TestableTimeTypeUtil__new_1(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertTrue_2__hZS(jm_isNight_0(l_util), jr_concat(jr_str(jls_340280aabf376cb4), jr_strOfLong(l_h)))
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
Function TimeTypeTest__m_isNight_returnsFalse_for_boundary_hours_6_and_18_0%(this%)
    Local jt_0%, jiterable_N67490%, jiterator_N67490%, jt_1%, l_h%, l_util%
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, 6)
    jr_aput(jt_0, 1, 18)
    jiterable_N67490 = jt_0
    jiterator_N67490 = jm_iterator_0(jiterable_N67490)
    Repeat
        jt_1 = (jexc = 0)
        If jt_1 Then
            jt_1 = (jm_hasNext_0(jiterator_N67490) <> 0)
        EndIf
        If Not jt_1 Then Exit
        l_h = jm_next_0(jiterator_N67490)
        l_util = TestableTimeTypeUtil__new_1(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertFalse_2__hZS(jm_isNight_0(l_util), jr_concat(jr_str(jls_0019cdd69a036afe), jr_strOfLong(l_h)))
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
Function TimeTypeTest__m_getNightOrDay_returns_expected_label_0%(this%)
    Local l_nightUtil%, l_dayUtil%
    l_nightUtil = TestableTimeTypeUtil__new_1(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertEquals_2__hSS(jgetf_NIGHT(l_nightUtil), jm_getNightOrDay_0(l_nightUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dayUtil = TestableTimeTypeUtil__new_1(12)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertEquals_2__hSS(jgetf_DAY(l_dayUtil), jm_getNightOrDay_0(l_dayUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeTypeTest__m_getHourOfDay_long_converts_epoch_to_local_hour_0%(this%)
    Local l_util%, jt_0%, jiterable_N67978%, jiterator_N67978%, jt_1%, l_h%, l_millis%
    l_util = TimeTypeUtil__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, 0)
    jr_aput(jt_0, 1, 6)
    jr_aput(jt_0, 2, 12)
    jr_aput(jt_0, 3, 18)
    jr_aput(jt_0, 4, 23)
    jiterable_N67978 = jt_0
    jiterator_N67978 = jm_iterator_0(jiterable_N67978)
    Repeat
        jt_1 = (jexc = 0)
        If jt_1 Then
            jt_1 = (jm_hasNext_0(jiterator_N67978) <> 0)
        EndIf
        If Not jt_1 Then Exit
        l_h = jm_next_0(jiterator_N67978)
        l_millis = TimeTypeTest__s_millisForHourLocal_1__hI(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertEquals_3__hIUS(l_h, jm_getHourOfDay_1__hL(l_util, l_millis), jr_concat(jr_str(jls_6e6c74696dbbdd6a), jr_strOfLong(l_h)))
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
Function TimeTypeTest__m_isNight_long_expected_ranges_0%(this%)
    Local l_util%, jt_0%, jiterable_N68254%, jiterator_N68254%, jt_1%, l_h%, l_millis%, jt_2%
    Local jiterable_N68470%, jiterator_N68470%, jt_3%
    l_util = TimeTypeUtil__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = jr_newArray(11)
    jr_aput(jt_0, 0, 0)
    jr_aput(jt_0, 1, 1)
    jr_aput(jt_0, 2, 2)
    jr_aput(jt_0, 3, 3)
    jr_aput(jt_0, 4, 4)
    jr_aput(jt_0, 5, 5)
    jr_aput(jt_0, 6, 19)
    jr_aput(jt_0, 7, 20)
    jr_aput(jt_0, 8, 21)
    jr_aput(jt_0, 9, 22)
    jr_aput(jt_0, 10, 23)
    jiterable_N68254 = jt_0
    jiterator_N68254 = jm_iterator_0(jiterable_N68254)
    Repeat
        jt_1 = (jexc = 0)
        If jt_1 Then
            jt_1 = (jm_hasNext_0(jiterator_N68254) <> 0)
        EndIf
        If Not jt_1 Then Exit
        l_h = jm_next_0(jiterator_N68254)
        l_millis = TimeTypeTest__s_millisForHourLocal_1__hI(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertTrue_2__hZS(jm_isNight_1__hL(l_util, l_millis), jr_concat(jr_str(jls_340280aabf376cb4), jr_strOfLong(l_h)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_2 = jr_newArray(4)
    jr_aput(jt_2, 0, 6)
    jr_aput(jt_2, 1, 7)
    jr_aput(jt_2, 2, 12)
    jr_aput(jt_2, 3, 18)
    jiterable_N68470 = jt_2
    jiterator_N68470 = jm_iterator_0(jiterable_N68470)
    Repeat
        jt_3 = (jexc = 0)
        If jt_3 Then
            jt_3 = (jm_hasNext_0(jiterator_N68470) <> 0)
        EndIf
        If Not jt_3 Then Exit
        l_h = jm_next_0(jiterator_N68470)
        l_millis = TimeTypeTest__s_millisForHourLocal_1__hI(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertFalse_2__hZS(jm_isNight_1__hL(l_util, l_millis), jr_concat(jr_str(jls_bad70623580f1837), jr_strOfLong(l_h)))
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
Function TimeTypeTest__m_getNightOrDay_long_consistency_0%(this%)
    Local l_util%, l_nightMillis%, l_dayMillis%
    l_util = TimeTypeUtil__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nightMillis = TimeTypeTest__s_millisForHourLocal_1__hI(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dayMillis = TimeTypeTest__s_millisForHourLocal_1__hI(12)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertEquals_2__hSS(jgetf_NIGHT(l_util), jm_getNightOrDay_1__hL(l_util, l_nightMillis))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertEquals_2__hSS(jgetf_DAY(l_util), jm_getNightOrDay_1__hL(l_util, l_dayMillis))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeTypeTest__m_boundaries_day_for_long_based_api_0%(this%)
    Local l_util%, jt_0%, jiterable_N69042%, jiterator_N69042%, jt_1%, l_h%, l_millis%
    l_util = TimeTypeUtil__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, 6)
    jr_aput(jt_0, 1, 18)
    jiterable_N69042 = jt_0
    jiterator_N69042 = jm_iterator_0(jiterable_N69042)
    Repeat
        jt_1 = (jexc = 0)
        If jt_1 Then
            jt_1 = (jm_hasNext_0(jiterator_N69042) <> 0)
        EndIf
        If Not jt_1 Then Exit
        l_h = jm_next_0(jiterator_N69042)
        l_millis = TimeTypeTest__s_millisForHourLocal_1__hI(l_h)
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertFalse_1__hZ(jm_isNight_1__hL(l_util, l_millis))
        If (jexc <> 0) Then
            Exit
        EndIf
        Assertions__s_assertEquals_2__hSS(jgetf_DAY(l_util), jm_getNightOrDay_1__hL(l_util, l_millis))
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
Function TimeTypeTest__m_constants_accessible_and_stable_0%(this%)
    Local l_util%
    l_util = TimeTypeUtil__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertEquals_2__hSS(jr_str(jls_0edc9b073397681d), jgetf_NIGHT(l_util))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertEquals_2__hSS(jr_str(jls_03727ac48595a24d), jgetf_DAY(l_util))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeTypeTest__m_getInstance_returns_same_singleton_0%(this%)
    Local l_a%, l_b%
    l_a = TimeTypeUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_b = TimeTypeUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Assertions__s_assertSame_2__hOO(l_a, l_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TestableTimeTypeUtil extends Object
; jfield TestableTimeTypeUtil hour
; jouter TestableTimeTypeUtil TimeTypeTest
Global TestableTimeTypeUtil__sinit% = 0
Function TestableTimeTypeUtil__clinit%()
    If (TestableTimeTypeUtil__sinit <> 0) Then
        Return 0
    EndIf
    TestableTimeTypeUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TestableTimeTypeUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeTypeTest__init_1%(this%, p_hour%)
    Local l_hour%
    l_hour = p_hour
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeTypeTest__initFields(this)
    TimeTypeTest__uset_hour(this, l_hour)
    Return 0
    Return 0
End Function
Function TimeTypeTest__new_1%(p_hour%)
    Local this%
    TimeTypeTest__clinit()
    this = jnew(jcid_TimeTypeTest, jsize_TimeTypeTest)
    TimeTypeTest__init_1(this, p_hour)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeTypeTest__m_getHourOfDay_0%(this%)
    Return TimeTypeTest__uget_hour(this)
    Return 0
    Return 0
End Function
; jstr jls_0019cdd69a036afe "Expected day for boundary hour="
; jstr jls_03727ac48595a24d "Day"
; jstr jls_0edc9b073397681d "Night"
; jstr jls_340280aabf376cb4 "Expected night for hour="
; jstr jls_6e6c74696dbbdd6a "Hour mismatch for h="
; jstr jls_bad70623580f1837 "Expected day for hour="

