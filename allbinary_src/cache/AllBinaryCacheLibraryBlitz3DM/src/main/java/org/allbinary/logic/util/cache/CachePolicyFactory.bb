; jpackage org.allbinary.logic.util.cache
; jclass CachePolicyFactory extends Object
; jfield CachePolicyFactory NAME MAX_TIME_THOUSAND_MAX THIRTY_MINUTES_TEN_THOUSAND_MAX THIRTY_MINUTES_FIFTY_THOUSAND_MAX ONE_MINUTE_FIVE_MAX ONE_MINUTE_TEN_MAX ONE_MINUTE_ONE_HUNDRED_MAX
Global CachePolicyFactory__sinit% = 0
Global CachePolicyFactory__sv_instance% = 0
Function CachePolicyFactory__sget_instance%()
    CachePolicyFactory__clinit()
    Return CachePolicyFactory__sv_instance
    Return 0
End Function
Function CachePolicyFactory__sset_instance%(v%)
    CachePolicyFactory__clinit()
    CachePolicyFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CachePolicyFactory__clinit%()
    If (CachePolicyFactory__sinit <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__sinit = 1
    Object__clinit()
    CachePolicyFactory__sv_instance = CachePolicyFactory__new_0()
    Return 0
    Return 0
End Function
Function CachePolicyFactory__initFields%(this%)
    CachePolicyFactory__uset_NAME(this, jr_str(jls_dba3799464b52d8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__uset_MAX_TIME_THOUSAND_MAX(this, CachePolicy__new_3(CachePolicyFactory__uget_NAME(this), Long__sget_MAX_VALUE(), 1000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__uset_THIRTY_MINUTES_TEN_THOUSAND_MAX(this, CachePolicy__new_3(CachePolicyFactory__uget_NAME(this), ((1000 * 60) * 30), 10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__uset_THIRTY_MINUTES_FIFTY_THOUSAND_MAX(this, CachePolicy__new_3(CachePolicyFactory__uget_NAME(this), ((1000 * 60) * 30), 100000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__uset_ONE_MINUTE_FIVE_MAX(this, CachePolicy__new_3(CachePolicyFactory__uget_NAME(this), ((1000 * 60) * 1), 5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__uset_ONE_MINUTE_TEN_MAX(this, CachePolicy__new_3(CachePolicyFactory__uget_NAME(this), ((1000 * 60) * 1), 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachePolicyFactory__uset_ONE_MINUTE_ONE_HUNDRED_MAX(this, CachePolicy__new_3(CachePolicyFactory__uget_NAME(this), ((1000 * 60) * 1), 100))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CachePolicyFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CachePolicyFactory__initFields(this)
    Return 0
End Function
Function CachePolicyFactory__new_0%()
    Local this%
    CachePolicyFactory__clinit()
    this = jnew(jcid_CachePolicyFactory, jsize_CachePolicyFactory)
    CachePolicyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CachePolicyFactory__s_getInstance_0%()
    CachePolicyFactory__clinit()
    Return CachePolicyFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_dba3799464b52d8c "lru"

