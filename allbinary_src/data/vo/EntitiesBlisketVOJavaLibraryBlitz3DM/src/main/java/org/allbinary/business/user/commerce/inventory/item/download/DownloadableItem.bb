; jpackage org.allbinary.business.user.commerce.inventory.item.download
; jclass DownloadableItem extends Object
; jfield DownloadableItem id basicItemId enabled system platform specialName version changes licenseFile file size validTime retries
Global DownloadableItem__sinit% = 0
Function DownloadableItem__clinit%()
    If (DownloadableItem__sinit <> 0) Then
        Return 0
    EndIf
    DownloadableItem__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DownloadableItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownloadableItem__init_1%(this%, p_id%)
    Local l_id%, l_EMPTY_STRING%
    l_id = p_id
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__initFields(this)
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_id(this, jm_getNext_0(ProductIdGenerator__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_basicItemId(this, l_id)
    DownloadableItem__uset_enabled(this, jgetf_YES(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_system(this, jr_str(jls_d52387880e1ea228))
    DownloadableItem__uset_platform(this, jr_str(jls_e84e30b9390cdb64))
    DownloadableItem__uset_specialName(this, l_EMPTY_STRING)
    DownloadableItem__uset_version(this, l_EMPTY_STRING)
    DownloadableItem__uset_changes(this, l_EMPTY_STRING)
    DownloadableItem__uset_licenseFile(this, l_EMPTY_STRING)
    DownloadableItem__uset_file(this, l_EMPTY_STRING)
    DownloadableItem__uset_size(this, Long__s_valueOf_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_validTime(this, Long__s_valueOf_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_retries(this, l_EMPTY_STRING)
    Return 0
    Return 0
End Function
Function DownloadableItem__new_1%(p_id%)
    Local this%
    DownloadableItem__clinit()
    this = jnew(jcid_DownloadableItem, jsize_DownloadableItem)
    DownloadableItem__init_1(this, p_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadableItem__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%, l_value%, l_validTime%, l_totalYears%, l_totalMonths%, l_totalDays%, l_totalHours%
    Local l_totalMinutes%, l_totalSeconds%, l_totalTime%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__initFields(this)
    DownloadableItem__uset_id(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_basicItemId(this, jm_get_1__hS(l_hashMap, jgetf_ID(BasicItemData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_enabled(this, jm_get_1__hS(l_hashMap, jgetf_ENABLE(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_system(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_SYSTEM()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_platform(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_PLATFORM()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_specialName(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_SPECIAL_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_version(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_VERSION()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_changes(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_CHANGES()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_licenseFile(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_LICENSE_FILE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItem__uset_file(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_FILE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = jm_get_1__hS(l_hashMap, DownloadItemData__sget_SIZE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_value) = 0) Then
        DownloadableItem__uset_size(this, Long__s_valueOf_1__hS(l_value))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        DownloadableItem__uset_size(this, Long__new_1(0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_validTime = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_validTime) = 0) Then
        DownloadableItem__uset_validTime(this, Long__s_valueOf_1__hS(l_validTime))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_totalYears = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME_YEARS())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalMonths = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME_MONTHS())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalDays = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME_DAYS())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalHours = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME_HOURS())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalMinutes = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME_MINUTES())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalSeconds = jm_get_1__hS(l_hashMap, DownloadItemData__sget_VALID_TIME_SECONDS())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalTime = jm_getTotalTime_6__hSSSSSS(TimeUtil__s_getInstance_0(), l_totalYears, l_totalMonths, l_totalDays, l_totalHours, l_totalMinutes, l_totalSeconds)
        If (jexc <> 0) Then
            Return 0
        EndIf
        DownloadableItem__uset_validTime(this, Long__new_1(l_totalTime))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    DownloadableItem__uset_retries(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_RETRIES()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableItem__new_b_1%(p_hashMap%)
    Local this%
    DownloadableItem__clinit()
    this = jnew(jcid_DownloadableItem, jsize_DownloadableItem)
    DownloadableItem__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadableItem__m_toVector_0%(this%)
    Local l_calendar%, l_time%, l_values%
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_values = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, DownloadableItem__u_getId_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, DownloadableItem__uget_basicItemId(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, DownloadableItem__uget_enabled(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getSpecialName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getVersion_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getChanges_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getSystem_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getPlatform_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getLicenseFile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getFile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, jm_toString_0(jm_getSize_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, jm_toString_0(jm_getValidTime_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_values, jm_getRetries_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function DownloadableItem__m_toHashMap_0%(this%)
    Local l_values%, l_calendar%, l_time%
    l_values = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_ID(), jm_getId_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_ID(BasicItemData__s_getInstance_0()), DownloadableItem__uget_basicItemId(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_ENABLE(EntryData__s_getInstance_0()), DownloadableItem__uget_enabled(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_SYSTEM(), jm_getSystem_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_PLATFORM(), jm_getPlatform_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_SPECIAL_NAME(), jm_getSpecialName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_VERSION(), jm_getVersion_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_CHANGES(), jm_getChanges_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_LICENSE_FILE(), jm_getLicenseFile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_FILE(), jm_getFile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, DownloadItemData__sget_SIZE(), jm_toString_0(jm_getSize_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, DownloadItemData__sget_VALID_TIME(), jm_toString_0(jm_getValidTime_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_values, DownloadItemData__sget_RETRIES(), jm_getRetries_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getId_0%(this%)
    Return DownloadableItem__uget_id(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getSystem_0%(this%)
    Return DownloadableItem__uget_system(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getPlatform_0%(this%)
    Return DownloadableItem__uget_platform(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getSpecialName_0%(this%)
    Return DownloadableItem__uget_specialName(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getVersion_0%(this%)
    Return DownloadableItem__uget_version(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getChanges_0%(this%)
    Return DownloadableItem__uget_changes(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getLicenseFile_0%(this%)
    Return DownloadableItem__uget_licenseFile(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getFile_0%(this%)
    Return DownloadableItem__uget_file(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getSize_0%(this%)
    Return DownloadableItem__uget_size(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getValidTime_0%(this%)
    Return DownloadableItem__uget_validTime(this)
    Return 0
    Return 0
End Function
Function DownloadableItem__m_getRetries_0%(this%)
    Return DownloadableItem__uget_retries(this)
    Return 0
    Return 0
End Function
; jstr jls_d52387880e1ea228 "Java"
; jstr jls_e84e30b9390cdb64 "Android"

