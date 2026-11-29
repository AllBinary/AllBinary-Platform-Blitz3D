; jpackage org.allbinary.time
; jclass TimeUtil extends Object
Global TimeUtil__sinit% = 0
Global TimeUtil__sv_instance% = 0
Function TimeUtil__sget_instance%()
    TimeUtil__clinit()
    Return TimeUtil__sv_instance
    Return 0
End Function
Function TimeUtil__sset_instance%(v%)
    TimeUtil__clinit()
    TimeUtil__sv_instance = v
    Return v
    Return 0
End Function
Global TimeUtil__sv_calendar% = 0
Function TimeUtil__sget_calendar%()
    TimeUtil__clinit()
    Return TimeUtil__sv_calendar
    Return 0
End Function
Function TimeUtil__sset_calendar%(v%)
    TimeUtil__clinit()
    TimeUtil__sv_calendar = v
    Return v
    Return 0
End Function
Function TimeUtil__clinit%()
    If (TimeUtil__sinit <> 0) Then
        Return 0
    EndIf
    TimeUtil__sinit = 1
    Object__clinit()
    TimeUtil__sv_instance = TimeUtil__new_0()
    TimeUtil__sv_calendar = Calendar__s_getInstance_0()
    Return 0
    Return 0
End Function
Function TimeUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TimeUtil__initFields(this)
    Return 0
End Function
Function TimeUtil__new_0%()
    Local this%
    TimeUtil__clinit()
    this = jnew(jcid_TimeUtil, jsize_TimeUtil)
    TimeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeUtil__s_getInstance_0%()
    TimeUtil__clinit()
    Return TimeUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TimeUtil__m_setCalendar_5__pOSSSS%(this%, p_calendar%, p_yearString%, p_monthString%, p_dayString%, p_hourString%)
    Local l_calendar%, l_yearString%, l_monthString%, l_dayString%, l_hourString%, l_year%, l_month%
    Local l_day%, l_hour%
    l_calendar = p_calendar
    l_yearString = p_yearString
    l_monthString = p_monthString
    l_dayString = p_dayString
    l_hourString = p_hourString
    l_year = jm_intValue_0(Integer__new_1(l_yearString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_month = jm_intValue_0(Integer__new_1(l_monthString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_day = jm_intValue_0(Integer__new_1(l_dayString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hour = jm_intValue_0(Integer__new_1(l_hourString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_5__hIIIII(l_calendar, l_year, l_month, l_day, l_hour, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeUtil__m_setCalendarWithTime_7__pOSSSSSS%(this%, p_calendar%, p_yearString%, p_monthString%, p_dayString%, p_hourString%, p_minuteString%, p_secondString%)
    Local l_calendar%, l_yearString%, l_monthString%, l_dayString%, l_hourString%, l_minuteString%
    Local l_secondString%, l_year%, l_month%, l_day%, l_hour%, l_minute%, l_second%
    l_calendar = p_calendar
    l_yearString = p_yearString
    l_monthString = p_monthString
    l_dayString = p_dayString
    l_hourString = p_hourString
    l_minuteString = p_minuteString
    l_secondString = p_secondString
    l_year = jm_intValue_0(Integer__new_1(l_yearString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_month = jm_intValue_0(Integer__new_1(l_monthString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_day = jm_intValue_0(Integer__new_1(l_dayString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hour = jm_intValue_0(Integer__new_1(l_hourString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_minute = jm_intValue_0(Integer__new_1(l_minuteString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_second = jm_intValue_0(Integer__new_1(l_secondString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_6__hIIIIII(l_calendar, l_year, l_month, l_day, l_hour, l_minute, l_second)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeUtil__m_setExpirationCalendar_7__pOSSSSSS%(this%, p_calendar%, p_yearsString%, p_monthsString%, p_daysString%, p_hoursString%, p_minutesString%, p_secondsString%)
    Local l_calendar%, l_yearsString%, l_monthsString%, l_daysString%, l_hoursString%, l_minutesString%
    Local l_secondsString%, l_year%, l_month%, l_day%, l_hour%, l_minute%, l_second%
    l_calendar = p_calendar
    l_yearsString = p_yearsString
    l_monthsString = p_monthsString
    l_daysString = p_daysString
    l_hoursString = p_hoursString
    l_minutesString = p_minutesString
    l_secondsString = p_secondsString
    l_year = (jm_get_1__hI(l_calendar, Calendar__sget_YEAR()) + jm_intValue_0(Integer__new_1(l_yearsString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_month = (jm_get_1__hI(l_calendar, Calendar__sget_MONTH()) + jm_intValue_0(Integer__new_1(l_monthsString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_day = (jm_get_1__hI(l_calendar, Calendar__sget_DAY_OF_MONTH()) + jm_intValue_0(Integer__new_1(l_daysString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hour = (jm_get_1__hI(l_calendar, Calendar__sget_HOUR()) + jm_intValue_0(Integer__new_1(l_hoursString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_minute = (jm_get_1__hI(l_calendar, Calendar__sget_MINUTE()) + jm_intValue_0(Integer__new_1(l_minutesString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_second = (jm_get_1__hI(l_calendar, Calendar__sget_SECOND()) + jm_intValue_0(Integer__new_1(l_secondsString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_6__hIIIIII(l_calendar, l_year, l_month, l_day, l_hour, l_minute, l_second)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeUtil__m_getTotalTime_6__pSSSSSS%(this%, p_yearString%, p_monthString%, p_dayString%, p_hourString%, p_minuteString%, p_secondString%)
    Local l_yearString%, l_monthString%, l_dayString%, l_hourString%, l_minuteString%, l_secondString%
    Local l_time%, l_timeDelta%
    l_yearString = p_yearString
    l_monthString = p_monthString
    l_dayString = p_dayString
    l_hourString = p_hourString
    l_minuteString = p_minuteString
    l_secondString = p_secondString
    l_time = jm_getTimeInMillis_0(TimeUtil__sget_calendar())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setExpirationCalendar_7__hOSSSSSS(this, TimeUtil__sget_calendar(), l_yearString, l_monthString, l_dayString, l_hourString, l_minuteString, l_secondString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeDelta = jm_getTimeInMillis_0(TimeUtil__sget_calendar())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (l_timeDelta - l_time)
    Return 0
    Return 0
End Function

