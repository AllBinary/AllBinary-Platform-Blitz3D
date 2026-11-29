; jpackage org.allbinary.android
; jclass AndroidInfoFactory extends Object
; jfield AndroidInfoFactory version
Global AndroidInfoFactory__sinit% = 0
Global AndroidInfoFactory__sv_instance% = 0
Function AndroidInfoFactory__sget_instance%()
    AndroidInfoFactory__clinit()
    Return AndroidInfoFactory__sv_instance
    Return 0
End Function
Function AndroidInfoFactory__sset_instance%(v%)
    AndroidInfoFactory__clinit()
    AndroidInfoFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidInfoFactory__clinit%()
    If (AndroidInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    AndroidInfoFactory__sinit = 1
    Object__clinit()
    AndroidInfoFactory__sv_instance = AndroidInfoFactory__new_0()
    Return 0
    Return 0
End Function
Function AndroidInfoFactory__initFields%(this%)
    AndroidInfoFactory__uset_version(this, Integer__s_parseInt_1__hU(jgetf_SDK(Build__sget_VERSION())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidInfoFactory__initFields(this)
    Return 0
End Function
Function AndroidInfoFactory__new_0%()
    Local this%
    AndroidInfoFactory__clinit()
    this = jnew(jcid_AndroidInfoFactory, jsize_AndroidInfoFactory)
    AndroidInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidInfoFactory__s_getInstance_0%()
    AndroidInfoFactory__clinit()
    Return AndroidInfoFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AndroidInfoFactory__m_getVersion_0%(this%)
    Return AndroidInfoFactory__uget_version(this)
    Return 0
    Return 0
End Function

