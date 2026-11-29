; jpackage org.allbinary.business.user.commerce.inventory.item.download
; jclass DownloadableItemView extends Object implements DomNodeInterface
; jfield DownloadableItemView logUtil commonStrings downloadableItem
Global DownloadableItemView__sinit% = 0
Function DownloadableItemView__clinit%()
    If (DownloadableItemView__sinit <> 0) Then
        Return 0
    EndIf
    DownloadableItemView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DownloadableItemView__initFields%(this%)
    DownloadableItemView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItemView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableItemView__init_1%(this%, p_downloadableItem%)
    Local l_downloadableItem%
    l_downloadableItem = p_downloadableItem
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItemView__initFields(this)
    DownloadableItemView__uset_downloadableItem(this, l_downloadableItem)
    Return 0
    Return 0
End Function
Function DownloadableItemView__new_1%(p_downloadableItem%)
    Local this%
    DownloadableItemView__clinit()
    this = jnew(jcid_DownloadableItemView, jsize_DownloadableItemView)
    DownloadableItemView__init_1(this, p_downloadableItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadableItemView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_totalTime%, l_calendar%, l_year%, l_month%, l_day%, l_hour%
    Local l_minute%, l_second%, l_yearDelta%, l_monthDelta%, l_dayDelta%, l_hourDelta%, l_minuteDelta%
    Local l_secondDelta%, l_keySet%, l_node%, l_stringUtil%, l_nameArray%, l_size%, l_index%
    Local jfirst_N72093%, l_name%, l_value%
    l_document = p_document
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(DownloadableItemView__uget_logUtil(this), jgetf_START(DownloadableItemView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_hashMap = jm_toHashMap_0(DownloadableItemView__uget_downloadableItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTime = jm_longValue_0(jm_getValidTime_0(DownloadableItemView__uget_downloadableItem(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_year = jm_get_1__hI(l_calendar, Calendar__sget_YEAR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_month = jm_get_1__hI(l_calendar, Calendar__sget_MONTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_day = jm_get_1__hI(l_calendar, Calendar__sget_DAY_OF_MONTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hour = jm_get_1__hI(l_calendar, Calendar__sget_HOUR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_minute = jm_get_1__hI(l_calendar, Calendar__sget_MINUTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_second = jm_get_1__hI(l_calendar, Calendar__sget_SECOND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTimeInMillis_1__hL(l_calendar, (jm_getTimeInMillis_0(l_calendar) + l_totalTime))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yearDelta = jm_get_1__hI(l_calendar, Calendar__sget_YEAR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_monthDelta = jm_get_1__hI(l_calendar, Calendar__sget_MONTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dayDelta = jm_get_1__hI(l_calendar, Calendar__sget_DAY_OF_MONTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hourDelta = jm_get_1__hI(l_calendar, Calendar__sget_HOUR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_minuteDelta = jm_get_1__hI(l_calendar, Calendar__sget_MINUTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_secondDelta = jm_get_1__hI(l_calendar, Calendar__sget_SECOND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, DownloadItemData__sget_VALID_TIME_YEARS(), Integer__s_valueOf_1__hI((l_yearDelta - l_year)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, DownloadItemData__sget_VALID_TIME_MONTHS(), Integer__s_valueOf_1__hI((l_monthDelta - l_month)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, DownloadItemData__sget_VALID_TIME_DAYS(), Integer__s_valueOf_1__hI((l_dayDelta - l_day)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, DownloadItemData__sget_VALID_TIME_HOURS(), Integer__s_valueOf_1__hI((l_hourDelta - l_hour)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, DownloadItemData__sget_VALID_TIME_MINUTES(), Integer__s_valueOf_1__hI((l_minuteDelta - l_minute)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, DownloadItemData__sget_VALID_TIME_SECONDS(), Integer__s_valueOf_1__hI((l_secondDelta - l_second)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_createElement_1__hS(l_document, DownloadItemData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_nameArray)
    l_index = 0
    jfirst_N72093 = 1
    Repeat
        If (Not jfirst_N72093) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72093 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_name = jr_aget(l_nameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(l_hashMap, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hS(l_stringUtil, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function DownloadableItemView__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DownloadableItemView__m_view_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_9bed7bde36131d90 "toXmlNode"

