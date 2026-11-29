; jpackage org.allbinary
; jclass AndroidUtil extends Object
Global AndroidUtil__sinit% = 0
Global AndroidUtil__sv_NULL_ACTIVITY% = 0
Function AndroidUtil__sget_NULL_ACTIVITY%()
    AndroidUtil__clinit()
    Return AndroidUtil__sv_NULL_ACTIVITY
    Return 0
End Function
Function AndroidUtil__sset_NULL_ACTIVITY%(v%)
    AndroidUtil__clinit()
    AndroidUtil__sv_NULL_ACTIVITY = v
    Return v
    Return 0
End Function
Global AndroidUtil__sv_version% = 0
Function AndroidUtil__sget_version%()
    AndroidUtil__clinit()
    Return AndroidUtil__sv_version
    Return 0
End Function
Function AndroidUtil__sset_version%(v%)
    AndroidUtil__clinit()
    AndroidUtil__sv_version = v
    Return v
    Return 0
End Function
Function AndroidUtil__clinit%()
    If (AndroidUtil__sinit <> 0) Then
        Return 0
    EndIf
    AndroidUtil__sinit = 1
    Object__clinit()
    AndroidUtil__sv_NULL_ACTIVITY = Activity__new_0()
    AndroidUtil__sv_version = Integer__s_parseInt_1__hU(jgetf_SDK(Build__sget_VERSION()))
    Return 0
    Return 0
End Function
Function AndroidUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidUtil__initFields(this)
    Return 0
End Function
Function AndroidUtil__new_0%()
    Local this%
    AndroidUtil__clinit()
    this = jnew(jcid_AndroidUtil, jsize_AndroidUtil)
    AndroidUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidUtil__s_isMemoryRestrictive_0%()
    AndroidUtil__clinit()
    If (AndroidUtil__sget_version() < 30) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AndroidUtil__s_isAndroid_0%()
    AndroidUtil__clinit()
    Return 1
    Return 0
    Return 0
End Function

