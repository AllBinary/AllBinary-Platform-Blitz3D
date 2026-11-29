; jpackage org.allbinary.logic.util.cache
; jclass PoolType extends Object
; jfield PoolType cacheType
Global PoolType__sinit% = 0
Function PoolType__clinit%()
    If (PoolType__sinit <> 0) Then
        Return 0
    EndIf
    PoolType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PoolType__initFields%(this%)
    Return 0
    Return 0
End Function
Function PoolType__init_1%(this%, p_cacheType%)
    Local l_cacheType%
    l_cacheType = p_cacheType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PoolType__initFields(this)
    PoolType__uset_cacheType(this, l_cacheType)
    Return 0
    Return 0
End Function
Function PoolType__new_1%(p_cacheType%)
    Local this%
    PoolType__clinit()
    this = jnew(jcid_PoolType, jsize_PoolType)
    PoolType__init_1(this, p_cacheType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PoolType__m_getCacheType_0%(this%)
    Return PoolType__uget_cacheType(this)
    Return 0
    Return 0
End Function
Function PoolType__m_toString_0%(this%)
    Local l_POOL_TYPE%
    l_POOL_TYPE = jr_str(jls_a31ef4858d152ac1)
    Return jr_concat(l_POOL_TYPE, jm_toString_0(jm_getCacheType_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_a31ef4858d152ac1 "PoolType: "

