; jpackage org.allbinary.time
; jclass TimeTypeUtil extends Object
; jfield TimeTypeUtil NIGHT DAY
Global TimeTypeUtil__sinit% = 0
Global TimeTypeUtil__sv_instance% = 0
Function TimeTypeUtil__sget_instance%()
    TimeTypeUtil__clinit()
    Return TimeTypeUtil__sv_instance
    Return 0
End Function
Function TimeTypeUtil__sset_instance%(v%)
    TimeTypeUtil__clinit()
    TimeTypeUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TimeTypeUtil__clinit%()
    If (TimeTypeUtil__sinit <> 0) Then
        Return 0
    EndIf
    TimeTypeUtil__sinit = 1
    Object__clinit()
    TimeTypeUtil__sv_instance = TimeTypeUtil__new_0()
    Return 0
    Return 0
End Function
Function TimeTypeUtil__initFields%(this%)
    TimeTypeUtil__uset_NIGHT(this, jr_str(jls_0edc9b073397681d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeTypeUtil__uset_DAY(this, jr_str(jls_03727ac48595a24d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeTypeUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TimeTypeUtil__initFields(this)
    Return 0
End Function
Function TimeTypeUtil__new_0%()
    Local this%
    TimeTypeUtil__clinit()
    this = jnew(jcid_TimeTypeUtil, jsize_TimeTypeUtil)
    TimeTypeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeTypeUtil__s_getInstance_0%()
    TimeTypeUtil__clinit()
    Return TimeTypeUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TimeTypeUtil__m_isNight_0%(this%)
    Local l_hoursOfDay%
    l_hoursOfDay = jm_getHourOfDay_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ((l_hoursOfDay < 6) Or (l_hoursOfDay > 18))
    Return 0
    Return 0
End Function
Function TimeTypeUtil__m_getHourOfDay_0%(this%)
    Local l_calendar%
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_1__hI(l_calendar, Calendar__sget_HOUR_OF_DAY())
    Return 0
    Return 0
End Function
Function TimeTypeUtil__m_getNightOrDay_0%(this%)
    Local jt_0%
    If (jm_isNight_0(this) <> 0) Then
        jt_0 = TimeTypeUtil__uget_NIGHT(this)
    Else
        jt_0 = TimeTypeUtil__uget_DAY(this)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function TimeTypeUtil__m_getHourOfDay_1__pL%(this%, p_timeInMillis%)
    Local l_timeInMillis%, l_calendar%
    l_timeInMillis = p_timeInMillis
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTimeInMillis_1__hL(l_calendar, l_timeInMillis)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_1__hI(l_calendar, Calendar__sget_HOUR_OF_DAY())
    Return 0
    Return 0
End Function
Function TimeTypeUtil__m_isNight_1__pL%(this%, p_timeInMillis%)
    Local l_timeInMillis%, l_hoursOfDay%
    l_timeInMillis = p_timeInMillis
    l_hoursOfDay = jm_getHourOfDay_1__hL(this, l_timeInMillis)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ((l_hoursOfDay < 6) Or (l_hoursOfDay > 18))
    Return 0
    Return 0
End Function
Function TimeTypeUtil__m_getNightOrDay_1__pL%(this%, p_timeInMillis%)
    Local l_timeInMillis%, jt_0%
    l_timeInMillis = p_timeInMillis
    If (jm_isNight_1__hL(this, l_timeInMillis) <> 0) Then
        jt_0 = TimeTypeUtil__uget_NIGHT(this)
    Else
        jt_0 = TimeTypeUtil__uget_DAY(this)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
; jstr jls_03727ac48595a24d "Day"
; jstr jls_0edc9b073397681d "Night"

