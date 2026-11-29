; jpackage org.allbinary.logic.util.cache
; jclass CacheTypeFactory extends Object
; jfield CacheTypeFactory NO_CACHE CACHE SET CACHE_VECTOR
Global CacheTypeFactory__sinit% = 0
Global CacheTypeFactory__sv_instance% = 0
Function CacheTypeFactory__sget_instance%()
    CacheTypeFactory__clinit()
    Return CacheTypeFactory__sv_instance
    Return 0
End Function
Function CacheTypeFactory__sset_instance%(v%)
    CacheTypeFactory__clinit()
    CacheTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CacheTypeFactory__clinit%()
    If (CacheTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    CacheTypeFactory__sinit = 1
    Object__clinit()
    CacheTypeFactory__sv_instance = CacheTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function CacheTypeFactory__initFields%(this%)
    CacheTypeFactory__uset_NO_CACHE(this, CacheType__new_2(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CacheTypeFactory__uset_CACHE(this, CacheType__new_2(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CacheTypeFactory__uset_SET(this, CacheType__new_2(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jr_str(jls_5d5b78699e57104f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CacheTypeFactory__uset_CACHE_VECTOR(this, CacheType__new_2(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CacheTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CacheTypeFactory__initFields(this)
    Return 0
End Function
Function CacheTypeFactory__new_0%()
    Local this%
    CacheTypeFactory__clinit()
    this = jnew(jcid_CacheTypeFactory, jsize_CacheTypeFactory)
    CacheTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CacheTypeFactory__s_getInstance_0%()
    CacheTypeFactory__clinit()
    Return CacheTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_5d5b78699e57104f "Set"

