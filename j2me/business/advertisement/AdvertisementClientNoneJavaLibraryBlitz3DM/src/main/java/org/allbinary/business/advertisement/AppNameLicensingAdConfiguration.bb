; jpackage org.allbinary.business.advertisement
; jclass AppNameLicensingAdConfiguration extends AdConfiguration
Global AppNameLicensingAdConfiguration__sinit% = 0
Function AppNameLicensingAdConfiguration__clinit%()
    If (AppNameLicensingAdConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    AppNameLicensingAdConfiguration__sinit = 1
    AdConfiguration__clinit()
    Return 0
    Return 0
End Function
Function AppNameLicensingAdConfiguration__initFields%(this%)
    Return 0
    Return 0
End Function
Function AppNameLicensingAdConfiguration__init_0%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(3)
    jr_aput(jt_0, 0, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    jr_aput(jt_0, 1, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    jr_aput(jt_0, 2, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    AdConfiguration__init_1(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AppNameLicensingAdConfiguration__initFields(this)
    Return 0
    Return 0
End Function
Function AppNameLicensingAdConfiguration__new_0%()
    Local this%
    AppNameLicensingAdConfiguration__clinit()
    this = jnew(jcid_AppNameLicensingAdConfiguration, jsize_AppNameLicensingAdConfiguration)
    AppNameLicensingAdConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

