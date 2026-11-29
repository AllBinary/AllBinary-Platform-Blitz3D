; jpackage org.allbinary.logic.util.cache
; jclass PoolTypeFactory extends Object
; jfield PoolTypeFactory VECTOR_POOL
Global PoolTypeFactory__sinit% = 0
Global PoolTypeFactory__sv_instance% = 0
Function PoolTypeFactory__sget_instance%()
    PoolTypeFactory__clinit()
    Return PoolTypeFactory__sv_instance
    Return 0
End Function
Function PoolTypeFactory__sset_instance%(v%)
    PoolTypeFactory__clinit()
    PoolTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PoolTypeFactory__clinit%()
    If (PoolTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    PoolTypeFactory__sinit = 1
    Object__clinit()
    PoolTypeFactory__sv_instance = PoolTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function PoolTypeFactory__initFields%(this%)
    PoolTypeFactory__uset_VECTOR_POOL(this, PoolType__new_1(jgetf_NO_CACHE(CacheTypeFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PoolTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PoolTypeFactory__initFields(this)
    Return 0
End Function
Function PoolTypeFactory__new_0%()
    Local this%
    PoolTypeFactory__clinit()
    this = jnew(jcid_PoolTypeFactory, jsize_PoolTypeFactory)
    PoolTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PoolTypeFactory__s_getInstance_0%()
    PoolTypeFactory__clinit()
    Return PoolTypeFactory__sget_instance()
    Return 0
    Return 0
End Function

